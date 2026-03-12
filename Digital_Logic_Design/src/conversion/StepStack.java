package conversion;

import java.util.LinkedList;

// CO2 — Stack (Conversion steps)

public class StepStack {

    LinkedList<String> stack = new LinkedList<>();

    public void push(String step){

        stack.push(step);

    }

    public void displayAll(){

        for(String s : stack)
            System.out.println(s);

    }
}