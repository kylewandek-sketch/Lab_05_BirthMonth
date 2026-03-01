import java.util.Scanner;

public class BirthMonth {
    static void main() {
        Scanner in = new Scanner(System.in);

        int birthMonth = 0;
        String trash = "";

        System.out.print("Enter your birth month (1-12): ");

        if (in.hasNextInt()) {
            birthMonth = in.nextInt();
            in.nextLine();
            if (birthMonth >= 1 && birthMonth <= 12) {
                System.out.println("Your birth month is: " + birthMonth);
            }
            else {
                System.out.println("You entered an incorrect month value: "
                        + birthMonth);
            }
        }
        else {
            trash = in.nextLine();
            System.out.println("You entered an incorrect month value: " +
                    trash);
            System.out.println("Run the program again and enter a valid month!");
        }

        in.close();
    }
}