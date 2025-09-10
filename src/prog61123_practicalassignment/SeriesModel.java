
package prog61123_practicalassignment;
/*
--------------------------REFERENCE LIST--------------------------
DigitalOcean, 2025. How To Use remove() Methods for Java List and ArrayList. [online] 2 May
Avaliable at: <https://www.digitalocean.com/community/tutorials/java-list-remove-methods-arraylist-remove>
[Accessed 4 September 2025].
*/


import java.util.ArrayList;
import static java.util.Collections.list;
import java.util.Iterator;
import java.util.Scanner;

public class SeriesModel {
    public static String SeriesID;
    public static String SeriesName;
    public static int SeriesAge;
    public static int SeriesNumberOfEpisodes;
    public static ArrayList<String> SeriesList = new ArrayList<>();

    
    public static void CaptureSeries(){
        Scanner capture = new Scanner(System.in);
        System.out.println("CAPTURE A NEW SERIES"
                + "\n********************************"
                + "\nEnter the series id: ");
        SeriesID = capture.next();
        
        System.out.println("\nEnter the series name: ");
        SeriesName = capture.next();
        
        while(true){
        System.out.println("\nEnter the series age rescriction: ");
        SeriesAge = capture.nextInt();
        
        if(SeriesAge > 18 || SeriesAge < 2 || !capture.hasNextInt()){
            System.out.println("You have entered an incorrect series age!!"
                    + "\nPlease re-enter the series age >> ");
        }
        else{
            SeriesAge = capture.nextInt();
            break;
        }
        }
        
        System.out.println("Enter the number of episodes for " + SeriesName + ": ");
        SeriesNumberOfEpisodes = capture.nextInt();
        
        SeriesList.add(SeriesID + " " + SeriesName + " " + SeriesAge + " " + SeriesNumberOfEpisodes);
        
        System.out.println("Your series has been successfully saved!");
      
    }
    
    public static void SearchSeries(){
        Scanner search = new Scanner(System.in);
        System.out.println("Enter the series id to search: " + "\n-------------------------------------");
        String Seriesid = search.next();
        
        /*Splits the array list. This is because in the array list all the values are stroed together
        but the user is only using the SeriesID to search. So I have to split apart the 
        */
        for (String seriesid : SeriesList){
            String[] parts = seriesid.split(" ");
            String ID = parts[0];
            String Name = parts[1];
            String Age = parts[2];
            String NumberOfEpisodes = parts[3];
            
            if(Seriesid.equals(SeriesID)){
                System.out.println("SERIES ID: " + SeriesID + "\nSERIES NAME: "
                + SeriesName + "\nSERIES AGE RESTRICTION: " + SeriesAge + 
                        "\nSERIES NUMBER OF EPISODES: " + SeriesNumberOfEpisodes);
            }
            else{
                System.out.println("Series with Series Id: " + Seriesid + " was not found!");
            }
            
        }
     
    
    }
    
    public static void UpdateSeries(){
        Scanner update = new Scanner(System.in);
        System.out.println("Enter the series id to update: " + "\n-------------------------------------");
        String Seriesid = update.next();
        
        /*Splits the array list. This is because in the array list all the values are stroed together
        but the user is only using the SeriesID to search. So I have to split apart the 
        */
        for (String seriesid : SeriesList){
            String[] parts = seriesid.split(" ");
            String ID = parts[0];
            String Name = parts[1];
            String Age = parts[2];
            String NumberOfEpisodes = parts[3];
            
            if(Seriesid.equals(SeriesID)){
                System.out.println("Enter the series name: ");
                SeriesName = update.next();
                
                while(true){
        System.out.println("\nEnter the series age rescriction: ");
        SeriesAge = update.nextInt();
        
        if(SeriesAge < 18 || SeriesAge > 2 || !update.hasNextInt()){
            System.out.println("You have entered an incorrect series age!!"
                    + "\nPlease re-enter the series age >> ");
        }
        else{
            SeriesAge = update.nextInt();
            break;
        }
        }
        System.out.println("Enter the number of episodes for " + SeriesName + ": ");
        SeriesNumberOfEpisodes = update.nextInt();
        
        SeriesList.add(SeriesID + " " + SeriesName + " " + SeriesAge + " " + SeriesNumberOfEpisodes);
            }
            else{
                System.out.println("Series with Series Id: " + Seriesid + " was not found!");
            }
            
        }
    }
    
    public static void DeleteSeries(){
        Scanner delete = new Scanner(System.in);
        System.out.println("Enter the series id to delete: " + "\n-------------------------------------");
        String Seriesid = delete.next();
        
        /*Splits the array list. This is because in the array list all the values are stroed together
        but the user is only using the SeriesID to search. So I have to split apart the using an
        itarater, otherwise I get an error called "CurrentModificationException". (See the first source in my reference list)
        */
        Iterator<String> iterator = SeriesList.iterator();
        while(iterator.hasNext()){
            String element = iterator.next();
            String[] parts = element.split(" ");
            String ID = parts[0];
            String Name = parts[1];
            String Age = parts[2];
            String NumberOfEpisodes = parts[3];
            
            if(Seriesid.equals(SeriesID)){
                System.out.println("Are you sure you want to delete series " + SeriesID + 
                        "from the system? Yes (y) to delete.");
                String confirmDelete = delete.next();
                
                    if(confirmDelete.equals("y")){
                        iterator.remove();
                        
                        System.out.println("\n------------------------------------"
                                + "\nSeries with Series Id " + SeriesID + " WAS deleted!");
                    }
                    else{
                System.out.println("Series with Series Id: " + Seriesid + " was not found!");
            }
            }
            else{
                System.out.println("Series with Series Id: " + Seriesid + " was not found!");
            }
            
        }
    }
    
    public static void SeriesReport(){
        /*
        Splits the array list into it's different parts so that I can display all the individual variables one after each other.
        */

        for (String seriesid : SeriesList){
            String[] parts = seriesid.split(" ");
            String ID = parts[0];
            String Name = parts[1];
            String Age = parts[2];
            String NumberOfEpisodes = parts[3];
            
            System.out.println("\nSERIES ID: " + ID);
            System.out.println("SERIES NAME: " + Name);
            System.out.println("SERIES AGE RESTRICTION: " + Age);
            System.out.println("NUMBER OF EPISODES: " + NumberOfEpisodes);
        }
    }
}