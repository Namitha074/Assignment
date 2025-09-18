package loops;

public class PalindromeOrNot {

	public static void main(String[] args) {
		int num=151;
		int on=num;
		int temp=num;
		int reversedNumber=0;
		while (temp != 0) {
		        int digit = temp % 10;
		        reversedNumber = reversedNumber * 10 + digit;
		        temp /= 10;
		    }

		   if (on==reversedNumber) {
			System.out.println("palindrome");
		}else {
			System.out.println("not a palindrome");
		}


	}

}
