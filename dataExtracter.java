import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.HashMap;
import java.util.TreeMap;
import javax.swing.*;
import java.awt.*;


/**
 * Write a description of class dataExtracter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class dataExtracter
{
    // instance variables - replace the example below with your own
    private int x;
    private HashMap<String, fullSet> finder;
    private TreeMap<String, ArrayList<fullSet>> sortedByDate;
    public void findByDate()
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the date: ");
        String searchDate = input.next();
        if (sortedByDate.containsKey(searchDate)) {
            ArrayList<fullSet> runs = sortedByDate.get(searchDate);
            System.out.println("\nFound " + runs.size() + " run(s) on " + searchDate + ":");
            for (int i = 0; i < runs.size(); i++) {
                fullSet result = runs.get(i);
                System.out.println("\n--- Run " + (i + 1) + " ---");
                System.out.println("Homework: " + result.getHomework());
                System.out.println("Screen Time: " + result.getScreenTime());
                System.out.println("Food: " + result.getFood());
                System.out.println("Where: " + result.getWhere());
                System.out.println("Noise: " + result.getNoise());
                System.out.println("PreMine: " + result.getPreMine());
                System.out.println("Sleep: " + result.getSleep());
                System.out.println("Mine Time: " + result.getMineTime());
        }
        } else {
        System.out.println("not found");
        }
    }
        

    public void populateTreeMap()
    {
        this.sortedByDate = new TreeMap<>();
         try {
              Scanner file = new Scanner(new File("oop data.txt"));
            for (int i = 0; i < 10; i++) {
            file.next();
            }
            while (file.hasNext()) {
            String timeString = file.next();
            int timeTested = Integer.parseInt(timeString.replace(":", ""));
            double homework = file.nextDouble();
            double screenTime = file.nextDouble();
            boolean food = file.nextBoolean();
            String where = file.next();
            String date = file.next();
            int noise = file.nextInt();
            boolean preMine = file.nextBoolean();
            int sleep = file.nextInt();
            double mineTime = file.nextDouble();
            fullSet allDataButDateTime = new fullSet(noise, sleep, homework, screenTime, 
                                            mineTime, food, preMine, where); 
             if (!sortedByDate.containsKey(date)) {
                sortedByDate.put(date, new ArrayList<>());
            }
            sortedByDate.get(date).add(allDataButDateTime);
                                
        }
    
        file.close();
        } catch (FileNotFoundException e) {
        System.out.println("File not found!");
        }
    }
    public TreeMap<String, ArrayList<fullSet>> sortedByDate(){
        return sortedByDate;
    }
    
        
    
    /**
     * Constructor for objects of class dataExtracter
     */
    public dataExtracter()
    {
        // initialise instance variables
        this.finder = new HashMap<>();

        populateHashMap();
        populateTreeMap();
    }
    public void find()
    {
        Scanner input =  new Scanner(System.in);
        System.out.println("enter the date: ");
        String searchDate = input.next();
        System.out.println("");
        System.out.println("enter the time: ");
        String searchTime = input.next().replace(":", "");
        String findKey = searchDate +" " + searchTime;
        if(finder.containsKey(findKey)){
            fullSet result = finder.get(findKey);
             System.out.println("Homework: " + result.getHomework());
            System.out.println("Screen Time: " + result.getScreenTime());
            System.out.println("Food: " + result.getFood());
            System.out.println("Where: " + result.getWhere());
            System.out.println("Noise: " + result.getNoise());
            System.out.println("PreMine: " + result.getPreMine());
            System.out.println("Sleep: " + result.getSleep());
            System.out.println("Mine Time: " + result.getMineTime());
        } else {
            System.out.println("not found");
        }
        
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
     public void  populateHashMap()
    {   
        /**
         * not a 100% sure how this works but this is how its soposed to work
         * but this is how it said to do it online.
         */ 
        try
        {
            Scanner file = new Scanner(new File("oop data.txt")); 
            for(int i =0; i<10; i++){
                file.next();
            }

            while (file.hasNext())
            {
                String timeString = file.next();
                
                // 2. Removes the colon ("930") and converts it to an int (930)
                int timeTested = Integer.parseInt(timeString.replace(":", ""));
                double homework = file.nextDouble();
                double  screenTime = file.nextDouble();
                boolean food = file.nextBoolean();
                String where = file.next();
                String date = file.next();
                int noise = file.nextInt();
                boolean preMine = file.nextBoolean();
                int sleep = file.nextInt();
                double mineTime = file.nextDouble();    
                fullSet allDataButDateTime = new fullSet(noise,  sleep,  homework,   screenTime,
                             mineTime,  food,  preMine,  where);
                String key = date + " " + timeTested;
                finder.put(key, allDataButDateTime);
                

            }

            file.close();
            }
            catch (FileNotFoundException e)
            {
            System.out.println("File not found!");
            }
        }

}