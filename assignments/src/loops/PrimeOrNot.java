package loops;

public class PrimeOrNot {

	public static void main(String[] args) {
		int number=56;
		boolean isPrime=true;
		 if (number <= 1) {
	             isPrime=false;
	        }

	        for (int i = 2; i * i <= number; i++) { 
	            if (number % i == 0) {
	            	 isPrime=false; 
	            }
	        }

	        if (isPrime) {
	            System.out.println(number + " is a Prime Number.");
	        } else {
	            System.out.println(number + " is NOT a Prime Number.");
	        }

	    }


	}


