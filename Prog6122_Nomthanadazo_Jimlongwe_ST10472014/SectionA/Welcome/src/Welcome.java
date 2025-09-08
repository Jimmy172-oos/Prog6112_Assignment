import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Welcome {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       int option;
       System.out.println("Lastest Series - 2025");
       System.out.println("~~~~~~~~~~~~~~~~~~~~~");
       System.out.println("Enter (1) to launch menu or any other key to exit:");
       String startChoice = input.nextLine();
       
       if (!startChoice.equals("1")){
           System.out.println("Application exited.");
           return;
       }
       
       //
       while (true) {
           System.out.println("Series Menu");
           System.out.println("Please select any option from (1-6) on the Menu:");
           System.out.println("1. Capture a new series.");
           System.out.println("2. Search for a series.");
           System.out.println("3. Update series age restriction");
           System.out.println("4. Delete a series.");
           System.out.println("5. Print series report - 2025.");
           System.out.println("6. Exit Application.");
           
           
           try { 
               //
               option = Integer.parseInt(input.nextLine().trim());
               
               //
               switch (option){
                   case 1:
                       Series.CaptureSeries(); 
                       break;
                   case 2:
                       Series.SearchSeries();
                       break;
                   case 3:
                       Series.Updated();
                       break;
                   case 4:
                       Series.DeleteSeries();
                       break;
                   case 5:
                       Series.SeriesReport();
                       break;
                   case 6:
                       Series.ExitSeriesApplication();
                       break;
                   default:
                       System.out.println("Invalid option. Please choose again.");
               }
           } catch (NumberFormatException e) {
               
               System.out.println("Please enter a valid number.");
               
           }
               }
           }
       }
    
