public class Fraction {

    //instance variable
    private int numerator;
    private int denominator;

    //constructor(s)
    public Fraction (){
        this.numerator = (int)(Math.random()*10) + 1;
        this.denominator = (int)(Math.random()*10) + 1;
       
    }

    public Fraction (int n, int d) {
        this.numerator =  n;
        this.setDenom(d);
    }

    public Fraction (String s){
        int n= Integer.parseInt(s.substring(0, s.indexOf("/")));
        int d = Integer.parseInt(s.substring(s.indexOf("/")+1));
        this.numerator = n;
        if (d != 0) {
            this.denominator = d;
        }
        else {
            this.denominator = 1;
            System.out.println("Error: Denominator can't be zero");
        }
    }

    public Fraction (Fraction f) {
        this.numerator = f.numerator;
        this.denominator = f.denominator;
    }
   
    //behavior method(s)
   
    //accessor method(s)
    public String toString() {
        return numerator + "/" + denominator;
    }
   
    public int getNum() {
        return numerator;
    }
   
    public int getDenom() {
        return denominator;
    }
   
    public double toDecimal() {
        return (double) numerator / denominator;
    }
   
    public boolean equals(Fraction f){
        return this.numerator == f.numerator && this.denominator == f.denominator;
    }
    //Mutator method(s)
    public void setNum(int n) {
        numerator = n;
    }
   
    public void setDenom(int d) {
        if (d != 0) {
            this.denominator = d;
        }
        else {
            this.denominator = 1;
            System.out.println("Error: Denominator can't be zero");
        }
    }
   
    //Class Methods
    public static Fraction multiply (Fraction a, Fraction b) {
        int newNum = a.numerator * b.numerator;
        int newDen = a.denominator * b.denominator;
        Fraction c = new Fraction(newNum, newDen);
        //c.reduce();
        return c;
    }
   
    public static Fraction divide (Fraction c, Fraction d) {
        if (d.numerator == 0) {
            System.out.println("Shame on u for dividing by zero");
            return null;
        }
       
        int newNum = c.numerator * d.denominator;
        int newDen = c.denominator * d.numerator;
        Fraction e = new Fraction(newNum, newDen);
        //c.reduce();
        return e;
    }
   
    public static Fraction add(Fraction a, Fraction b) {
        int newDen = a.denominator * b.denominator;
        int newNum = a.numerator * b.denominator + b.numerator * a.denominator;
        Fraction c = new Fraction (newNum, newDen);
        return c;
    }
   
    public static Fraction subtract(Fraction a, Fraction b) {
        int newDen = a.denominator * b.denominator;
        int newNum = a.numerator * b.denominator + b.numerator * a.denominator;
        Fraction c = new Fraction (newNum, newDen);
        return c;
    }
   
    public void reduce() {
        int gcf = GCF (numerator, denominator);
        numerator = numerator / gcf;
        denominator = denominator / gcf;
    }
   
    private int GCF (int a, int b) {
        while (a!=b) {
            if (a>b) {
                a=a-b;
            }
            else {
                b=b-a;
            }
        }
        return a;
    }
}
