public class Fraction {

	private int numerator, denominator;
	
	//Constructor that creates a Fraction with numerator and denominator d.
	// If d is 0, throw an ArithmeticException. 
	public Fraction(int n, int d) {
	    //Fraction(2,4)
		
		if (d == 0)
			throw new ArithmeticException("Denominator d can NOT be zero");
			
	//	int gcd = GCD(n, d); // Get GCD using Euclidian Algorithm
		
		//gcd = 2 
		numerator = n;  // 2/2 =1 
	    denominator = d;// 4/2 =2 
        reduce();
	
	}   
	
    // Returns numerator
	public int getNum() { 
		return numerator;
	}


    // Returns denominator
	public int getDenom() {
		return denominator;
	}
	
	
	
    //Sets the numerator field to the value given in n
	public void setNum(int n) { 
		numerator = n;
		reduce();

	}

   //Sets the denominator field to the value given in d.
   //If d is 0, throw an ArithmeticException.
	public void setDenom(int d) { 
		if (d == 0)
			throw new ArithmeticException("Denominator d can NOT be zero");

		denominator = d;
        reduce();

	}

   //Returns the fraction that is the sum of the subject of the method and a. 
   //For example (new Fraction(3,4)).add(new Fraction(1,4)) is 16/16 i.e 1/1 
   //We sum the fractions a/b and c/d as (a*d+b*c)/b*d then reduce.
	public Fraction add(Fraction a) {
	    //(a*d+b*c)
		int new_Num = (numerator * a.denominator) + (denominator * a.numerator); 
		// b*d
		int new_Denom = denominator * a.denominator; 
		
		
		return new Fraction(new_Num, new_Denom); // Returns a new Fraction reference
	}

    //Returns true if subject of method and argument of call are equal. 
    //Fractions a/b and c/d are equal if a*d and b*c are equal 
    //or since the fractions are normalized, if a==c and b==d.
	public boolean equals(Fraction a) {
	    if (numerator*a.denominator == denominator*a.numerator){
		    return true;
		}
		return false; 
	}

	
	public String toString() {
		StringBuilder fraction = new StringBuilder();
		
		int gcd = GCD(numerator,denominator);

		fraction.append(numerator)
				.append("/")
				.append(denominator);

		return fraction.toString();
	}
	
	public int GCD(int a, int b) {
		int additionThing;

		for ( int multiplier = -1 ;; ) { // infinite loop until (amounttoMultiply * b) == 0
			for (int i = 0; (i * b) <= a; i++) // Loops until we find the proper integer to multiply with b
				multiplier = i; // Store this integer for later use

			additionThing = a - (multiplier * b);

			if (additionThing == 0) // We've simplified fully!  Break out of the loop
				break;

			a = b; // Sets our main compa
			b = additionThing;
		}

		return b;
	}
	
	public void reduce(){
	    int gcd = GCD(numerator,denominator);
	    numerator /= gcd;
	    denominator /= gcd;
	} 


} 