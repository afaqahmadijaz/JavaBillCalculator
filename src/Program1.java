//********************************************************************
//
//  Author:       Afaq Ahmad
//
//  Program #:    1
//
//  File Name:    ProgramTemplate.java
//
//  Course:       ITSE 2321 Object-Oriented Programming
//
//  Due Date:     <09-07-2025>
//
//  Instructor:   Prof. Fred Kumi
//
//  Chapter:      Chapter 1:  Introduction to Java Programming
//
//  Description:  This program calculates and displays the tax, tip, and total bill for a $44.50 meal. It applies an 8.25% tax, then computes a 15% tip on the subtotal (meal + tax), and prints the meal cost, tax, subtotal, tip, and final total.
//
//********************************************************************

public class Program1
{
    //***************************************************************
    //
    //  Method:       main
    //
    //  Description:  The main method of the program
    //
    //  Parameters:   String array
    //
    //  Returns:      N/A
    //
    //**************************************************************
    public static void main(String[] args)
    {
        double amount = 44.50;
        double taxPercent = 0.0825;
        double tipPercent = 0.15;

        developerInfo();

        double taxAmount = amount * taxPercent;
        double subTotal = amount + taxAmount;
        double tipAmount = tipPercent * subTotal;
        double totalAmount = subTotal + tipAmount;

        System.out.printf("Meal Cost:          %6.2f%n", amount);
        System.out.printf("Tax Amount(8.25%%):  %6.2f%n", taxAmount);
        System.out.printf("Sub Total:          %6.2f%n", subTotal);
        System.out.printf("Tip Amount(15%%):    %6.2f%n", tipAmount);
        System.out.printf("Total Amount:       %6.2f%n", totalAmount);

    } // End of the main method

    //***************************************************************
    //
    //  Method:       developerInfo
    //
    //  Description:  The developer information method of the program
    //
    //  Parameters:   None
    //
    //  Returns:      N/A
    //
    //**************************************************************
    public static void developerInfo()
    {
        System.out.println("Name:     Afaq Ahmad");
        System.out.println("Course:   ITSE 2321 Object-Oriented Programming");
        System.out.println("Program:  One");
        System.out.println("Due Date: <09-07-2025>\n");
    } // End of the developerInfo method
}
