package operators;

public class IncreamentAndDecrement {
	int a = 5;
    int b = 10;
    public void showOperators() {
    System.out.println("Initial value of a: " + a);
    System.out.println("Initial value of b: " + b);

    // Post-increment and Pre-increment
    System.out.println("Post-increment (a++): " + (a++));  
    System.out.println("After post-increment, a = " + a);
    System.out.println("Pre-increment (++a): " + (++a));   

    // Post-decrement and Pre-decrement
    System.out.println("Post-decrement (b--): " + (b--));  
    System.out.println("After post-decrement, b = " + b);
    System.out.println("Pre-decrement (--b): " + (--b));   
}

	public static void main(String[] args) {
		IncreamentAndDecrement i=new IncreamentAndDecrement();
		i.showOperators();

	}

}
