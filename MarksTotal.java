import java.util.*;

public class MarksTotal {
    public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks (comma separated): ");
        String marks = sc.nextLine();  
        String[] arr = marks.split(",");

        int total = 0; 
        for (int i = 0; i < arr.length; i++) {
            int num = Integer.parseInt(arr[i]);
            total += num;
        }

        System.out.println("Total Marks = " + total);
    }
}