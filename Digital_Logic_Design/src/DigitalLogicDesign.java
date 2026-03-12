import java.util.*;

import gates.LogicGates;
import conversion.NumberConversion;
import binarymath.BinaryMath;
import codes.BinaryCodes;
import codes.ReferenceTable;
import history.ConversionHistory;

// CO6 — Main Menu Driven Application

public class DigitalLogicDesign {

    static ConversionHistory history = new ConversionHistory();

    static void printHeader() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println(" Digital Logic Design Console App");
        System.out.println(" DSA Powered Interactive Tool");
        System.out.println("═══════════════════════════════════════");
    }

    

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LogicGates.initGates();      // CO4
        BinaryCodes.initASCII();     // CO4

        printHeader();
        

        while(true){

            System.out.println("\nMAIN MENU");

            System.out.println("1. Logic Gates");
            System.out.println("2. Number Conversion");
            System.out.println("3. Binary Math");
            System.out.println("4. Binary Code Conversion");
            System.out.println("5. Reference Table");
            System.out.println("6. Search in Table");
            System.out.println("7. Conversion History");
            System.out.println("8. Clear History");
            System.out.println("9. Exit");

            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    System.out.print("Enter gate name: ");
                    LogicGates.showGate(sc.next());
                    break;

                case 2:
                    NumberConversion.numberConversion(sc,history);
                    break;

                case 3:
                    BinaryMath.binaryMath(sc);
                    break;

                case 4:
                    BinaryCodes.binaryCodes(sc);
                    break;

                case 5:
                    ReferenceTable.showRefTable();
                    break;

                case 6:
                    System.out.print("Enter decimal (0-15): ");
                    ReferenceTable.searchInTable(sc.nextInt());
                    break;

                case 7:
                    history.display();
                    break;

                case 8:
                    history.clear();
                    break;


                case 0:
                    System.out.println("Goodbye!");
                    System.exit(0);
            }
        }
    }
}