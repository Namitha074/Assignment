package loops;

public class Gender {

	public static void main(String[] args) {
		char gender='m';
		switch (Character.toUpperCase(gender)) {
        case 'M':
            System.out.println("Gender: Male");
            break;
        case 'F':
            System.out.println("Gender: Female");
            break;
        default:
            System.out.println("Invalid input! Please enter M or F.");
    }

	}

}
