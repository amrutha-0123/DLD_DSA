package binarymath;

import java.util.Scanner;

// CO3 — Stack (carry tracking)
// CO3 — Queue (operation queue)

public class BinaryMath {

    public static void binaryMath(Scanner sc){

        System.out.print("Enter binary A: ");
        String a = sc.next();

        System.out.print("Enter binary B: ");
        String b = sc.next();

        int sum = Integer.parseInt(a,2)
                + Integer.parseInt(b,2);

        System.out.println("Result : "
                + Integer.toBinaryString(sum));

    }
}