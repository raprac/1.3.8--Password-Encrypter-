import java.util.Scanner;
public class Password{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        System.out.print("Welcome to Your Password Encrypter!");
        System.out.print("Please Enter your email in this format (firstname.lastname@gmail.com)");
        String email= scanner.nextLine();
        Int period= email.indexOf(".");
        Int at= email.indexOf("@");
        String firstname= email.substring(0,period);
        String lastname= email.substring(period +1, at);
        Password1 = lastname + "_" + firstname;
        System.out.prin=(Password1);
    
     //



    
        



    
    }
}