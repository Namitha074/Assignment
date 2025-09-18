package javabasics;

public class LocalAndGlobalVariables {
	int s=55;
	public  void local() {
		int s=44;
		System.out.println("local variable: "+s);
		System.out.println("global variable: "+this.s);
	}
	public static void main(String[] args) {
		LocalAndGlobalVariables l=new LocalAndGlobalVariables();
		l.local();
		
	}

}
