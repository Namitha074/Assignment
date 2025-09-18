package arrays;

public class AddInteger {
	public static void addElemnts(int arr[]) {
		int sum=0;
		for(int i=0;i<=arr.length-1;i++) {
			sum+=arr[i];
		}
		System.out.println(sum);
	}

	public static void main(String[] args) {
		int []arr= {15,4,8,6,55};
		AddInteger.addElemnts(arr);

	}

}
