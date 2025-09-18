package arrays;

public class CopyArrayToAnother {

	public static void main(String[] args) {
		int a[]= {1,3,4,5,6};
		int arr[] = new int[a.length];
		for(int i=0;i<a.length;i++) {
			 arr[i]=a[i];
		}
		for(int b:a) {
			System.out.print(b);
		}
		System.out.println();
		for(int b:arr) {
			System.out.print(b);
		}

	}

}
