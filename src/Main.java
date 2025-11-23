public class Main {

    static void main(String[] args) {

        // LINEAR SEARCH : to iterate through an array one element at a time.
        //                  runtime complexity 0(n) (linear)
        //
        //                   Disadvantages :
        //                   slow for large datasets

        //                   Advantages :
        //                   fast for small to medium datasets
        //                   does not need to be sorted
        //                   useful for structures tat do not have random access (Linked lists)

        int [] array = {4,2,9,6,1,0,3,7,5,8};

        int index = linearSearch(array, 1); // the element being searched is '9'

        if (index != -1){
            System.out.println("Element found at index: " + index);
        }   else {
            System.out.println("Element not found.");
        }
    }
    private static int linearSearch(int[] array, int value) {

        for(int i = 0; i < array.length; i++){
            if (array [i] == value){
                return i;
            }
        }
        return -1;
    }
}



