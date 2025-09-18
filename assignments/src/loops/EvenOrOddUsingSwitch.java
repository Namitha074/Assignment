package loops;

public class EvenOrOddUsingSwitch {

	public static void main(String[] args) {
		int num=5;
		switch (num % 2) {
        case 0:
            System.out.println(num + " is an EVEN number.");
            break;
        case 1:
            System.out.println(num + " is an ODD number.");
            break;
        default:
            System.out.println("Invalid input.");
    }


	}

}
