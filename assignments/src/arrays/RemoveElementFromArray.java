package arrays;

public class RemoveElementFromArray {

    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};
        int elementToRemove = 30;

        int[] result = removeElement(original, elementToRemove);

        System.out.print("Array after removing " + elementToRemove + ": ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }

    public static int[] removeElement(int[] array, int target) {
        
        int count = 0;
        for (int num : array) {
            if (num == target) {
                count++;
            }
        }

        
        int[] result = new int[array.length - count];
        int index = 0;

        for (int num : array) {
            if (num != target) {
                result[index++] = num;
            }
        }

        return result;
    }
}

