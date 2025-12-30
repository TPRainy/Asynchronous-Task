import java.time.Year;

public abstract class ContentItem {
    protected int id;
    protected static int idGen=1;
    protected String title;
    protected int year;
    protected int durationMinutes;
    int currentYear = Year.now().getValue();

    public ContentItem(String title, int year, int durationMinutes){
        this.id=idGen++;
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    public void setTitle(String title){
        if (title.isEmpty()){
            throw new IllegalArgumentException("Title can't be empty");
        } else {
            this.title=title;
        }
    }

    public void setYear(int year){
        if (year<1990||year>currentYear){
            throw new IllegalArgumentException("Year should be between 1990 and "+currentYear);
        } else {
            this.year=year;
        }
    }

    public void setDurationMinutes(int durationMinutes){
        if (durationMinutes<0){
            throw new IllegalArgumentException("Duration should be more than 0 minutes");
        } else {
            this.durationMinutes=durationMinutes;
        }
    }

    public int getAge(int currentYear){
        if (currentYear<this.year){
            throw new IllegalArgumentException("Wtite proper year");
        } else {
            return currentYear - this.year;
        }
    }

    public String getTitle(){
        return title;
    }

    public int getYear(){
        return year;
    }

    public int getDurationMinutes(){
        return durationMinutes;
    }

    public abstract double getLicenseCost(int currentYear);

    public String toString(){
        return "ID: "+id+
                ", Title: "+title+
                ", Year: "+year+
                ", Duration in minutes: "+durationMinutes;
    }
}