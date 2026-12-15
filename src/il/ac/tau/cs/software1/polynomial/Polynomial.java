package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays
	// only.
	private double[] polCoefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.polCoefficients = new double[1];
	}

	private static double[] copyArray(double[] source, int newLength) {
		double[] result = new double[newLength];
		int limit = Math.min(source.length, newLength);
		for (int i = 0; i < limit; i++) {
			result[i] = source[i];
		}
		return result;
	}

	private static double[] trimZeros(double[] arr) {
		int lastNonZero = 0;
		for (int i = arr.length - 1; i > 0; i--) {
			if (arr[i] != 0) {
				lastNonZero = i;
				break;
			}
		}
		return copyArray(arr, lastNonZero + 1);
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.polCoefficients = trimZeros(coefficients);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.polCoefficients.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > getDegree()) {
			return 0.0;
		}
		return this.polCoefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > getDegree()) {
			if (c == 0) {
				return;
			}
			this.polCoefficients = copyArray(this.polCoefficients, n + 1);
		}
		this.polCoefficients[n] = c;
		if (n == getDegree() && c == 0) {
			this.polCoefficients = trimZeros(this.polCoefficients);
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDeg = Math.max(this.getDegree(), polynomial.getDegree());
		double[] sumCoeffs = new double[maxDeg + 1];
		for (int i = 0; i < sumCoeffs.length; i++) {
			sumCoeffs[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sumCoeffs);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0 || (this.getDegree() == 0 && this.getCoefficient(0) == 0)) {
			return new Polynomial();
		}
		double[] multCoeffs = new double[this.getDegree() + 1];
		for (int i = 0; i < multCoeffs.length; i++) {
			multCoeffs[i] = this.getCoefficient(i) * a;
		}
		return new Polynomial(multCoeffs);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double res = 0.0;
		for (int i = 0; i < this.getDegree() + 1; i++) {
			res += this.getCoefficient(i) * Math.pow(x, i);
		}
		return res;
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
		double[] derCoeffs = new double[this.getDegree()];
		for (int i = 0; i < derCoeffs.length; i++) {
			derCoeffs[i] = this.getCoefficient(i + 1) * (i + 1);
		}
		return new Polynomial(derCoeffs);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDer = this.getFirstDerivation();
		Polynomial secondDer = firstDer.getFirstDerivation();
		return firstDer.computePolynomial(x) == 0 && secondDer.computePolynomial(x) != 0;
	}

}
