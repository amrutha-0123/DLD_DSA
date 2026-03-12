package conversion;

import java.util.Scanner;
import history.ConversionHistory;

// CO2 — Stack + Linked List

public class NumberConversion {

    public static void numberConversion(Scanner sc,
                                        ConversionHistory history){

        System.out.print("Enter decimal number: ");

        int n = sc.nextInt();

        System.out.println("Binary : " + Integer.toBinaryString(n));
        System.out.println("Octal  : " + Integer.toOctalString(n));
        System.out.println("Hex    : " + Integer.toHexString(n));

        history.add("Decimal "+n+" -> Binary "+Integer.toBinaryString(n));
    }
}