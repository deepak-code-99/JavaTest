import java.util.*;
public class calculatorsi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double p,r,t;
        System.out.print("Enter principle  : ");
        p = input.nextDouble();
        System.out.print("Enter rate  : ");
        r = input.nextDouble();
        System.out.print("Enter time  : ");
        t = input.nextDouble();

        double  limit=5;

        if (t >limit || t<limit) {
              limit=t;
        }
            for (int i = 1; i<=limit; i++ ) {
                double si= p*r*t/100;
                p+=si;
                System.out.println("YEAR"+i+"amount="+p);

        }
    }
}