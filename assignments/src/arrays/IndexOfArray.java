package arrays;

public class IndexOfArray {

	public static void main(String[] args) {
		int arr[]= {4,5,7,8,1,3};
		int key=5;
		int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                index = i;
                break;
            }
        }

        
        if (index != -1) {
            System.out.println("Element " + key + " found at index: " + index);
        } else {
            System.out.println("Element " + key + " not found in the array.");
        }

	}

}
