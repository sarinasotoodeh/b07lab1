public class Polynomial {
	double [] coefficients;
	public Polynomial() {
		coefficients = new double[1];
		coefficients[0] = 0;
	}
	
	public Polynomial(double [] c) {
		coefficients = new double[c.length];
	    for (int i = 0; i < c.length; i++) {
	        coefficients[i] = c[i];
	    }
	}
	
	public Polynomial add(Polynomial p2) {
		int length = coefficients.length;
		int max_length = coefficients.length;
		if (length > p2.coefficients.length) {
			length = p2.coefficients.length;
		}
		else {
			max_length = p2.coefficients.length;
		}
		double [] result = new double [max_length];
		
		for (int i=0; i<length; i++) {
			 result[i] = coefficients[i] + p2.coefficients[i];
		}
		
		if (length < p2.coefficients.length) {
			for (int i=length; i<p2.coefficients.length; i++) {
				 result[i] = p2.coefficients[i];
			}
		}
		else if (length < coefficients.length) {
			for (int i=length; i<coefficients.length; i++) {
				 result[i] = coefficients[i];
			}
		}
//		Polynomial result_poly = 
		return new Polynomial(result);
	}
	
	public double evaluate (double x) {
		double result = 0;
		for (int i=0; i<coefficients.length; i++) {
			result += coefficients[i] * (Math.pow(x, i));
		}
		return result;
	}
	
	public boolean hasRoot(double x) {
		return evaluate(x) == 0;
	}
}
