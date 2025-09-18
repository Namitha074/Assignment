package arrays;

public class ArrayContainsSpecificValue {

	public static void main(String[] args) {
		int arr[]= {8,4,56,94,84};
		int key=56;
		 for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == key) {
	                System.out.println("array contains "+key);
	            }
	        }

	}

}
