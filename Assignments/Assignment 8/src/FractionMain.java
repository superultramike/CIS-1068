public class FractionMain {
	public static void main(String[] args) {
		Fraction a = new Fraction(4,6); 
        System.out.println("fraction a's num: " + a.getNum());
        System.out.println("fraction a: " +  a.toString());
        
        a.setDenom(8);
        System.out.println("\nset denom 8, fraction a: " +  a.toString());
        
        Fraction b = a.add(new Fraction(1,4));
        System.out.println("\nadd 1/4, output: " +  b.toString());
        
        System.out.println("a = 2/8? " + a.equals(new Fraction(2,8)));
	}
	
}