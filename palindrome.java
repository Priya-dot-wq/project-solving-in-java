public class palindrome {
    public static void main(String[] args) {
           int  a=121;
           int org=a;
        int bcd=0;
       while(a!=0){
        int digit=a%10;
        bcd=bcd*10+digit;
        a=a/10;

       }
       if(org==bcd){
        System.out.println("palindrome");
       }
       else{
        System.out.println("not palindrome");
       }
       }
    
}
