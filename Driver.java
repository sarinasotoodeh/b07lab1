import java.io.File;

public class Driver {
	public static void main(String [] args) {
		Polynomial p = new Polynomial();
		double [] c1 = {2, -1};
		int [] e1 = {2, 0};
		Polynomial p1 = new Polynomial(c1, e1);
		double [] c2 = {-1, -6};
		int [] e2 = {2, 0};
		Polynomial p2 = new Polynomial(c2, e2);
		Polynomial s = p1.multiply(p2);
		for (int i = 0; i < s.exponents.length; i++) {
			System.out.println("e1:" + s.exponents[i]);
			System.out.println("c1:" + s.coefficients[i] + "\n");
	    }
		System.out.println("s(0.1) = " + s.evaluate(0.1));
		if(s.hasRoot(1))
			System.out.println("1 is a root of s");
		else
			System.out.println("1 is not a root of s");
		

		File test = new File("test.txt");
		Polynomial p3 = new Polynomial(test);
		for (int i = 0; i < p3.exponents.length; i++) {
			System.out.println("e:" + p3.exponents[i]);
			System.out.println("c:" + p3.coefficients[i] + "\n");	
		}
		s.saveToFile("test.txt");
	}
}