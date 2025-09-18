package arrays;

public class MinMaxInArray {

    public static void main(String[] args) {
        int[] array = {12, 45, 7, 89, 23, 5, 77};

        int min = findMin(array);
        int max = findMax(array);

        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
    }

    public static int findMin(int[] array) {
        int min = array[0]; 

        for (int value : array) {
            if (value < min) {
                min = value;
            }
        }

        return min;
    }

    public static int findMax(int[] array) {
        int max = array[0]; 

        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }

        return max;
    }
}
