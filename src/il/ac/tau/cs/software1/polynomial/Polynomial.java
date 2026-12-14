package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;


	public Polynomial() {
		coefficients = new double[1];
		
	}

	
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	
	public int getDegree() {
		for(int i=coefficients.length -1; i>=0; i--){
			if (coefficients[i] != 0){
				return i;
			}
		}
		return 0;
	}

	public double getCoefficient(int n) {
		if (n>=coefficients.length){
			return 0.0;

		}
		
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= coefficients.length) {
			double[] bigger = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				bigger[i] = coefficients[i];
			}
			coefficients = bigger;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		Polynomial smaller;
		Polynomial bigger;
		if (this.getDegree()>=polynomial.getDegree()){
			smaller = polynomial;
			bigger = this;
		}
		else{
			smaller = this;
			bigger = polynomial;
		}
		double[] sump = new double[bigger.getDegree() + 1];
		for(int i=0; i<=smaller.getDegree();i++){
			sump[i] = smaller.getCoefficient(i) + bigger.getCoefficient(i);
		}
		for(int i=smaller.getDegree()+1; i<=bigger.getDegree(); i++){
			sump[i] = bigger.getCoefficient(i);
		}
		return new Polynomial(sump);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		Polynomial result = new Polynomial(new double[this.getDegree() + 1]);
		for (int i=0; i<=this.getDegree(); i++){
			result.coefficients[i] = a*this.getCoefficient(i);

		}
		return result;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result =0;
		for (int i=0; i<=this.getDegree(); i++){
			result+=this.getCoefficient(i)*Math.pow(x, i);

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
		double[] derivative = new double[this.getDegree()];
		for (int i = 1; i <= this.getDegree(); i++) {
			derivative[i - 1] = this.getCoefficient(i) * i;
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = this.getFirstDerivation();
		if (first.computePolynomial(x) != 0) {
			return false;
		}
		Polynomial second = first.getFirstDerivation();
		return second.computePolynomial(x) != 0;
	}
}
