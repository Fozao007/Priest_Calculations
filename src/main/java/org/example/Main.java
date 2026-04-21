//Priestly
// 03/05/2026
// For Loops and Do-While with Exception Handling
// step 1
import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        //step 2
        Scanner input = new Scanner(System.in);
        int totalValues;
        int currentNumber;
        String userName, passWord;

        // --- PART A: Even or Odd with Try-Catch & For Loop ---
        System.out.println("--- Part A: Even or Odd Check ---");

        try
        {// begine try
            System.out.print("How many numbers would you like to enter? ");
            totalValues = input.nextInt();

            // step 3: The For Loop
            for (int i = 1; i <= totalValues; i++)
            {// begine for
                System.out.print("Enter value #" + i + ": ");
                currentNumber = input.nextInt();

                // step 4: Determine even or odd
                if (currentNumber % 2 == 0)
                {
                    System.out.println(currentNumber + " is an EVEN number.");
                }
                else
                {
                    System.out.println(currentNumber + " is an ODD number.");
                }
            }// end for
        }// end try
        catch (InputMismatchException Priest)
        {// begine catch
            System.out.println("Error: Invalid input! You must enter whole numbers only.");
            // Clearing the scanner buffer
            input.nextLine();
        }// end catch

        // Clean up buffer before string inputs
        if (input.hasNextLine()) {
            input.nextLine();
        }

        System.out.println("\n-------------------------------------------");

        // --- PART B Password App with Do-While Loop ---
        System.out.println("--- Part B: Secure Account Setup ---");

        // step 5: Do-While Loop for validation
        do
        {// begine do
            System.out.print("Create Username: ");
            userName = input.nextLine();

            System.out.print("Create Password (Must be > 12 chars & not match username): ");
            passWord = input.nextLine();

            // step 6: Check for errors to show feedback
            if (passWord.equals(userName))
            {
                System.out.println("Error: Password cannot be the same as username!");
            }

            if (passWord.length() <= 12)
            {
                System.out.println("Error: Password must be more than 12 characters!");
            }

        } // step 7: Loop condition (keeps looping if either is true)
        while (passWord.length() <= 12 || passWord.equals(userName));
        // end do while

        System.out.println("\nSuccess! Your account has been secured.");
        System.out.println("Goodbye!!");

        input.close();
    }
}