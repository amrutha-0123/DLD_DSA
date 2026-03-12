package history;

// CO2 — Singly Linked List (Conversion History)

public class ConversionHistory {

    HistoryNode head;
    int size;

    public void add(String entry){

        HistoryNode node = new HistoryNode(entry);

        if(head == null)
            head = node;

        else{

            HistoryNode curr = head;

            while(curr.next != null)
                curr = curr.next;

            curr.next = node;
        }

        size++;
    }

    public void display(){

        if(head == null){

            System.out.println("No history yet");
            return;
        }

        HistoryNode curr = head;
        int i = 1;

        while(curr != null){

            System.out.println(i++ + ". " + curr.entry);
            curr = curr.next;
        }
    }

    public void clear(){

        head = null;
        size = 0;

        System.out.println("History cleared");
    }
}