package loops;

import java.util.Scanner;

public class ArmStrongNum {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int number = scanner.nextInt();

	        boolean isArmstrong = isArmstrongNumber(number);
	        System.out.println("Is " + number + " an Armstrong number? " + isArmstrong);

	        scanner.close();
	    }

	    
	    public static boolean isArmstrongNumber(int number) {
	        int originalNumber = number;
	        int result = 0;
	        int n = 0;
	        int temp = number;

	        while (temp != 0) {
	            temp /= 10;
	            n++;
	        }

	        temp = number;

	        while (temp != 0) {
	            int digit = temp % 10;
	            int power = 1;
	            for (int i = 0; i < n; i++) {
	                power *= digit;
	            }

	            result += power;
	            temp /= 10;
	        }

	        return result == originalNumber;
	    }


	}


