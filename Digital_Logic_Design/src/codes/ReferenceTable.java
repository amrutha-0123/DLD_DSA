package codes;

// CO1 — Bubble Sort + Binary Search

public class ReferenceTable {

    static int[] ref = {
            7,3,15,0,9,1,14,5,
            11,2,8,4,13,6,12,10
    };

    // CO1 — Bubble Sort

    public static void bubbleSort(){

        for(int i=0;i<ref.length-1;i++){

            for(int j=0;j<ref.length-i-1;j++){

                if(ref[j] > ref[j+1]){

                    int temp = ref[j];
                    ref[j] = ref[j+1];
                    ref[j+1] = temp;

                }
            }
        }
    }

    public static void showRefTable(){

        bubbleSort();

        System.out.println("Decimal | Binary");

        for(int n : ref){

            System.out.println(
                    n + " -> " +
                            Integer.toBinaryString(n)
            );

        }
    }

    // CO1 — Binary Search

    public static void searchInTable(int target){

        bubbleSort();

        int low = 0;
        int high = ref.length-1;

        while(low <= high){

            int mid = (low+high)/2;

            if(ref[mid] == target){

                System.out.println("Found at index "
                        + mid);
                return;

            }

            if(ref[mid] < target)
                low = mid+1;

            else
                high = mid-1;

        }

        System.out.println("Not found");
    }
}