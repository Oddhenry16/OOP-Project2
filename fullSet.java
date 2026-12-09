
/**
 * Write a description of class data_organizers here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class fullSet
{
    // instance variables - replace the example below with your own
    private int noise;
    private int sleep;
    private double homework;
    private double  screenTime;
    private double mineTime;
    private boolean food;
    private boolean preMine;
    private String where;
    
    
    
    

    /**
     * Constructor for objects of class data_organizers
     */
    public fullSet(int noise, int sleep, double homework, double  screenTime,
                            double mineTime, boolean food, boolean preMine, String where)
    {
        // initialise instance variables
        setFullData(noise, sleep, homework, screenTime,mineTime,food,preMine,where);
    }
    public int getNoise() { return noise; }
    public int getSleep() { return sleep; }
    public double getHomework() { return homework; }
    public double getScreenTime() { return screenTime; }
    public double getMineTime() { return mineTime; }
    public boolean getFood() { return food; }
    public boolean getPreMine() { return preMine; }
    public String getWhere() { return where; }
    private void setFullData( int noise, int sleep, double homework, double  screenTime,
                            double mineTime, boolean food, boolean preMine, String where)
    {
        this.noise = noise;
        this.sleep = sleep;
        this.homework = homework;
        this.screenTime = screenTime;
        this.mineTime = mineTime;
        this.food = food;
        this.preMine = preMine;
        this.where = where;
    }
}