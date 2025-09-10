
package prog61123_practicalassignment;
import java.util.ArrayList;
import java.util.Scanner;


public class PROG61123_PracticalAssignment { //SEXTION A
   
    public static void main(String[] args) {
        Scanner input1 = new Scanner(System.in);
        
        while(true){
        
        System.out.println("LATEST SERIES - 2025"
                + "\n********************************"
                + "\nEnter (1) to launch menu or any other key to exit");
        String EnterMenu = input1.nextLine();
        
        if(EnterMenu.equals("1")){
            Menu1();
        }
        else{
            System.out.println("You have exited the application");
            break;
        }
      }
    }
    
    public static void Menu1 (){
        Scanner input2 = new Scanner(System.in);
        
        while(true){
        
        System.out.println("Please select one of the following menu items:"
                + "\n(1) Capture a new series."
                + "\n(2) Search for a series."
                + "\n(3) Update series age restriction"
                + "\n(4) Delete a series."
                + "\n(5) Print series report - 2025"
                + "\n(6) Exit Application");
        
        int MenuChoice = input2.nextInt();
        
        if(MenuChoice == 1){
            SeriesModel.CaptureSeries();
        }
        else if(MenuChoice == 2){
            SeriesModel.SearchSeries();
        }
        else if(MenuChoice == 3){
            SeriesModel.UpdateSeries();
        }
        else if(MenuChoice == 4){
            SeriesModel.DeleteSeries();
        }
        else if(MenuChoice == 5){
            SeriesModel.SeriesReport();
        }
        else{
            System.out.println("You have exited the application");
            break;
        }
    }
    
}
}