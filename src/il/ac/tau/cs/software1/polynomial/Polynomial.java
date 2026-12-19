package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficient;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficient = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficient = new double[coefficients.length];
		for (int i=0; i < coefficients.length; i++){
			this.coefficient[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int degree = 0;
		for (int i=0; i < this.coefficient.length; i++){
			if (this.coefficient[i] != 0.0){
				degree = i;
			}
		}
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.coefficient.length - 1){
			return 0;
		}
		return this.coefficient[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n < this.coefficient.length){
			this.coefficient[n] = c;
		}
		else {
			double[] bigger = new double[n + 1];
			for (int i=0; i < this.coefficient.length; i++){
				bigger[i] = this.coefficient[i];
			}
			bigger[n] = c;
			this.coefficient = bigger;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int n = Math.max(this.getDegree(), polynomial.getDegree());
		double[] result = new double[n + 1];
		for (int i = 0; i <= n; i++){
			result[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(result);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] result = new double[this.getDegree() + 1];
		for (int i = 0; i <= this.getDegree(); i++){
			result[i] = a * this.getCoefficient(i);
		}
		return new Polynomial(result);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0;
		for (int i = 0; i <= this.getDegree(); i++){
			result = result + this.getCoefficient(i) * Math.pow(x, i);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.getDegree() == 0) {
    		return new Polynomial();
		}
		double[] result = new double[this.getDegree()];
		for (int i = 0; i < this.getDegree(); i++){
			result[i] = this.getCoefficient(i + 1) * (i + 1);
		}
		return new Polynomial(result);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first_der = this.getFirstDerivation();
		Polynomial second_der = first_der.getFirstDerivation();
		return first_der.computePolynomial(x) == 0 && second_der.computePolynomial(x) != 0;
	}
}
