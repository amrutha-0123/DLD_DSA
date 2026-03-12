package codes;

import java.util.HashMap;
import java.util.Scanner;

// ─────────────────────────────────────────────────────────
// CO4 — HashMap (ASCII mapping) + Binary Code Conversions
// Supports BCD, Gray Code, Excess-3 and ASCII conversion
// ─────────────────────────────────────────────────────────

public class BinaryCodes {

    // CO4 — HashMap for ASCII lookup
    static HashMap<Character,Integer> asciiMap = new HashMap<>();

    // Initialize ASCII table
    public static void initASCII(){

        for(int i = 32; i < 127; i++){
            asciiMap.put((char)i, i);
        }

    }

    // ─────────────────────────────────────────────────────────
    // BCD Conversion
    // ─────────────────────────────────────────────────────────
    public static String toBCD(int n){

        StringBuilder sb = new StringBuilder();

        for(char d : Integer.toString(n).toCharArray()){

            sb.append(
                String.format("%4s",
                Integer.toBinaryString(d - '0'))
                .replace(' ','0')
            ).append(" ");

        }

        return sb.toString().trim();
    }

    // ─────────────────────────────────────────────────────────
    // Gray Code Conversion
    // ─────────────────────────────────────────────────────────
    public static String toGray(int n){

        return String.format("%8s",
                Integer.toBinaryString(n ^ (n >> 1)))
                .replace(' ','0');
    }

    // ─────────────────────────────────────────────────────────
    // Excess-3 Conversion
    // ─────────────────────────────────────────────────────────
    public static String toExcess3(int n){

        StringBuilder sb = new StringBuilder();

        for(char d : Integer.toString(n).toCharArray()){

            sb.append(
                String.format("%4s",
                Integer.toBinaryString((d - '0') + 3))
                .replace(' ','0')
            ).append(" ");

        }

        return sb.toString().trim();
    }

    // ─────────────────────────────────────────────────────────
    // CO4 — Binary Code Conversion Module
    // Uses HashMap for ASCII lookup
    // ─────────────────────────────────────────────────────────
    public static void binaryCodes(Scanner sc){

        System.out.println("\n1. BCD / Gray / Excess-3 Converter");
        System.out.println("2. ASCII Converter");

        int ch = sc.nextInt();

        // Binary code conversions
        if(ch == 1){

            System.out.print("Enter decimal (0-255): ");

            int n = sc.nextInt();

            System.out.println("\nDecimal  : " + n);
            System.out.println("Binary   : " + Integer.toBinaryString(n));
            System.out.println("BCD      : " + toBCD(n));
            System.out.println("Gray     : " + toGray(n));
            System.out.println("Excess-3 : " + toExcess3(n));
        }

        // ASCII conversion using HashMap
        else{

            sc.nextLine();

            System.out.print("Enter text: ");

            String text = sc.nextLine();

            System.out.println("\nChar   Decimal   Binary");

            for(char c : text.toCharArray()){

                int code = asciiMap.get(c);

                System.out.println(
                        c + "      " +
                        code + "       " +
                        Integer.toBinaryString(code)
                );
            }
        }
    }
}