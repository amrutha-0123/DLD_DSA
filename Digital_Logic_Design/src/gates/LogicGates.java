package gates;

import java.util.HashMap;

// CO4 — HashMap (Truth tables)
// CO5 — Linear Search (Gate lookup)

public class LogicGates {

    static HashMap<String,int[][]> gateTruthTables = new HashMap<>();
    static HashMap<String,String> gateExpressions = new HashMap<>();
    static HashMap<String,String> gateDescriptions = new HashMap<>();

    static String[] gateNames = {
            "AND","OR","NOT","NAND","NOR","XOR","XNOR","BUFFER"
    };

    public static void initGates(){

        gateTruthTables.put("AND", new int[][]{{0,0,0},{0,1,0},{1,0,0},{1,1,1}});
        gateTruthTables.put("OR", new int[][]{{0,0,0},{0,1,1},{1,0,1},{1,1,1}});
        gateTruthTables.put("NOT", new int[][]{{0,1},{1,0}});

        gateExpressions.put("AND","Y = A . B");
        gateExpressions.put("OR","Y = A + B");
        gateExpressions.put("NOT","Y = A'");

        gateDescriptions.put("AND","Output is 1 when both inputs are 1");
        gateDescriptions.put("OR","Output is 1 when at least one input is 1");
        gateDescriptions.put("NOT","Output is inverse of input");

    }

    // CO5 — Linear Search

    public static String linearSearchGate(String query){

        for(String gate : gateNames){

            if(gate.equalsIgnoreCase(query))
                return gate;

        }

        return null;
    }

    public static void showGate(String name){

        String gate = linearSearchGate(name);

        if(gate == null){

            System.out.println("Gate not found");
            return;
        }

        System.out.println("\nGate : " + gate);
        System.out.println("Expression : " + gateExpressions.get(gate));
        System.out.println("Description : " + gateDescriptions.get(gate));

    }
}