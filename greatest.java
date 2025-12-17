import java.util.Scanner;
public class greatest {
    public static void main(String[] args) {
        Scanner ab=new Scanner(System.in);
        int a=ab.nextInt();
        int b=ab.nextInt();
        int c=ab.nextInt();
        if(a>=b && a>=c){
            System.out.println("the largest num is"+a);
        }
        else if(b>=a && b>=c){
            System.out.println("the largest num is"+b);
        }
        else{
            System.out.println("the largest num is"+c);
        }
    }
}
