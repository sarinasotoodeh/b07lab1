import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException; 
import java.io.FileWriter;   
import java.io.IOException;

public class Polynomial {
	double [] coefficients;
	int [] exponents;
	
	public Polynomial() {
		coefficients = new double[0];
		exponents = new int[0];
	}
	
	public Polynomial(double [] coefficients, int [] exponents) {
		this.coefficients = new double[coefficients.length];
	    for (int i = 0; i < coefficients.length; i++) {
	        this.coefficients[i] = coefficients[i];
	    }
	    this.exponents = new int[exponents.length];
	    for (int i = 0; i < exponents.length; i++) {
	        this.exponents[i] = exponents[i];
	    }
	}
	
	public Polynomial(File file) {
		String data = "";
		try (Scanner myReader = new Scanner(file)) {
			while (myReader.hasNextLine()) {
				data += myReader.nextLine();
			}
    	} catch (FileNotFoundException e) {
			System.out.println("Error!");
			e.printStackTrace();
			return;
		}

		String [] expressions = data.split("[+\\-]");
		int length = expressions.length;

		this.coefficients = new double[length];
		this.exponents = new int[length];
		
		int i,j;
		i=0;
		String curr = "";
		for (j=0; j < data.length(); j++) {
			char c = data.charAt(j);
			if (c == '+' || c == '-') {
				String []parsed = curr.split("x");
				if (parsed.length == 0) {
					this.coefficients[i] = Double.parseDouble(curr); 
					this.exponents[i] = 0;
				}
				else if (parsed.length == 1){
					this.coefficients[i] = Double.parseDouble(parsed[0]); 
					this.exponents[i] = 1;
				}
				else{
					this.coefficients[i] = Double.parseDouble(parsed[0]); 
					this.exponents[i] = Integer.parseInt(parsed[1]);
				}
				i++;
				curr = "" + c;
			}
			else {
				curr += c;
			}
		}
		String []parsed = curr.split("x");
		if (parsed.length == 0) {
			this.coefficients[i] = Double.parseDouble(curr); 
			this.exponents[i] = 0;
		}
		else if (parsed.length == 1){
			this.coefficients[i] = Double.parseDouble(parsed[0]); 
			this.exponents[i] = 1;
		}
		else{
			this.coefficients[i] = Double.parseDouble(parsed[0]); 
			this.exponents[i] = Integer.parseInt(parsed[1]);
		}
		
		
	}
		
	
	private int findIndex(int[] arr, int target) {
	    if (arr == null) return -1;
	    for (int i = 0; i < arr.length; i++) {
	        if (arr[i] == target) {
	            return i;
	        }
	    }
	    return -1; 
	}
	
	public Polynomial add(Polynomial p2) {
		int length = this.exponents.length;
		for (int i=0; i<p2.exponents.length; i++) {
			if (findIndex(this.exponents, p2.exponents[i]) == -1) {
				length += 1;
			}
		}
		double c[] = new double[length];
		int e[] = new int[length];
		int i;
		for (i=0; i<this.exponents.length; i++) {
			e[i] = this.exponents[i];
			c[i] = this.coefficients[i];
		}
		
		for (int j=0; j<p2.exponents.length; j++) {
			int index = findIndex(e, p2.exponents[j]);
			if (index == -1) {
				e[i] = p2.exponents[j];
				c[i] = p2.coefficients[j];
				i++;
			}
			else {				
				c[index] += p2.coefficients[j];
			}
		}
		
		// delete the ones that become 0
		int final_length = length;
		for (i=0; i<length; i++) {
			if (c[i] == 0) {
				final_length -= 1;
			}
		}
		
		double [] final_c = new double [final_length];
		int [] final_e = new int [final_length];
		int j = 0;
		for (i=0; i<length; i++) {
			if (c[i] != 0) {
				final_c[j] = c[i];
				final_e[j] = e[i];
				j++;
			}
		}
		return new Polynomial(final_c, final_e);
	}

	public double evaluate (double x) {
		double result = 0;
		for (int i=0; i<coefficients.length; i++) {
			result += coefficients[i] * (Math.pow(x, exponents[i]));
		}
		return result;
	}	

	public boolean hasRoot(double x) {
		return evaluate(x) == 0;
	}

	private Polynomial scalar_multiply(double c, int e) {
		double [] new_c = new double [coefficients.length];
		int [] new_e = new int [coefficients.length];
		
		for (int i=0; i<coefficients.length; i++) {
			new_c[i] = coefficients[i] * c;
			new_e[i] = exponents[i] + e;
		}
		
		return new Polynomial(new_c, new_e);
	}
	
	public Polynomial multiply(Polynomial p2) {
		if (p2.coefficients.length == 0) return new Polynomial(); 
		Polynomial p = scalar_multiply(p2.coefficients[0], p2.exponents[0]);
		for (int i=1; i<p2.coefficients.length; i++) {
			p = p.add(scalar_multiply(p2.coefficients[i], p2.exponents[i]));
		}
		
		return p;
	}

	public void saveToFile(String filename) {
		try {
			FileWriter myWriter = new FileWriter(filename);
			String result = "";
			for (int i=0; i<exponents.length; i++) {
				if (exponents[i] == 0) {
					if (coefficients[i] >= 0) {
						result += "+";
					}
					result += coefficients[i];
				}
				else if (exponents[i] == 1) {
					if (coefficients[i] >= 0) {
						result += "+";
					}
					result += coefficients[i] + "x";
				}
				else {
					if (coefficients[i] >= 0) {
						result += "+";
					}
					result += coefficients[i] + "x" + exponents[i];
				}
			}	
			myWriter.write(result);
			myWriter.close();  
		} catch (IOException e) {
			System.out.println("Error!");
			e.printStackTrace();
		}
	}
}
