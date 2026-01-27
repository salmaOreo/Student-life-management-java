import java.util.*;
import java.io.*;
public class Main {
    public static void main(String [] args) throws IOException {
        ArrayList<String> assignments = new ArrayList<>();
        Scanner kb = new Scanner (System.in);
        File file = new File("assignments.txt");
        
        // Create file if it doesn't exist
        if (!file.exists()) {
            file.createNewFile();
        }
        
        // Read existing assignments from file
        Scanner sc = new Scanner(file);
        while (sc.hasNextLine()) {
            assignments.add(sc.nextLine());
        }
        sc.close();
        
        System.out.println("Welcome to the Assignment Tracker!");
        int choice = 0;
        while(choice != 3) {
            System.out.println("pick from the following options:\n(1) Add Assignment \n(2) View Assignments \n(3) Exit");
            choice = kb.nextInt();
            kb.nextLine();
            
            if(choice == 1) {
                System.out.println("Enter Assignment Title:");
                String title = kb.nextLine();
                System.out.println("Enter Course Name:");
                String courseName = kb.nextLine();
                System.out.println("Enter Due Date (MM/DD/YYYY):");
                String dueDate = kb.nextLine();
                Assignment newAssignment = new Assignment(title, courseName, dueDate);
                assignments.add(newAssignment.toString());
                BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                for (String a : assignments) {
                    writer.write(a);
                    writer.newLine();
                }
                writer.close();
            } else if(choice == 2) {
                if (assignments.isEmpty()) {
                    System.out.println("No assignments yet.");
                } else {
                    System.out.println("\n--- Current Assignments ---");
                    int num = 1;
                    for (String a : assignments) {
                        System.out.println(num + ". " + a);
                        num++;
                    }
                }
            } else {
                System.out.println("exiting goodbye.");
            }
        }
        
        kb.close();
    }
}