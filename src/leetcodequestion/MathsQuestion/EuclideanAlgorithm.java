package leetcodequestion.MathsQuestion;

// it is used to find GCD(GREATEST COMMON DIVISOR) of two number
// GCD(a,b) = GCD(b, a % b)
// continue until b=0
// ANSWER = a
public class EuclideanAlgorithm {
    public int findGCD(int a, int b){
        a = Math.abs(a);
        b = Math.abs(b);
        //This is the case for when user enter the B is greater than A to handle this b=18, a=12
        if(b>a){
            return findGCD(b,a);
        }
        while(b>0){
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;

    }
    // formula to find lcm is a*b/gcd(a,b)
    public int findLCM(int a, int b){
        return (a * b)/findGCD(a,b);

    }
    public static void main(String[] args) {
        EuclideanAlgorithm gd = new EuclideanAlgorithm();
        int a= 18;
        int b= 12;
        System.out.println("GCD OF " + a + " and " + b + " is " + gd.findGCD(a,b));
        System.out.println("LCM OF " +  a + " and " + b + " is " + gd.findLCM(12,18));
    }
}
