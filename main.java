import java.util.Scanner;

class Main {
    public static void main (String args[]) {
        Scanner sc = new Scanner(System.in);
        double amt;
        System.out.print("Enter amt: ");
        amt = sc.nextDouble();
        System.out.println("Amount : " + (int)amt);
        float dec = (float) (amt-(int)amt);
        System.out.println("Amount : " + dec);
    }

}