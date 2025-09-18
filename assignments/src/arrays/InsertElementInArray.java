package arrays;

public class InsertElementInArray {

    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};
        int elementToInsert = 25;
        int position = 2; 

        int[] updatedArray = insertElement(original, elementToInsert, position);

        System.out.print("Array after insertion: ");
        for (int num : updatedArray) {
            System.out.print(num + " ");
        }
    }

    public static int[] insertElement(int[] array, int element, int position) {
        if (position < 0 || position > array.length) {
            System.out.println("Invalid position!");
            return array;
        }

        int[] newArray = new int[array.length + 1];

        for (int i = 0, j = 0; i < newArray.length; i++) {
            if (i == position) {
                newArray[i] = element;
            } else {
                newArray[i] = array[j++];
            }
        }

        return newArray;
    }
}

