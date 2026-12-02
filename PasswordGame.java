import java.util.Scanner;
public class PasswordGame{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("Welcome to Your Password Encrypter!");
        System.out.print("Please Enter your email in this format (firstname.lastname@gmail.com)");
        String email= scanner.nextLine();
        int period= email.indexOf(".");
        int at= email.indexOf("@");
        //Password 1
        String firstname= email.substring(0,period);
        String lastname= email.substring(period + 1, at);
        String Password1 = lastname + "_" + firstname;
        
        //Password 2 
        String firstintial= firstname.substring(0,1);
        String Password2= firstintial + lastname; 
        
        //Password3 
        int randomfirst= (int) (Math.random() * firstname.length());
        int randomlast= (int) (Math.random() * (lastname.length() - 2));
        String Password3= firstname.substring(randomfirst, randomfirst + 1) + "_" + lastname.substring(randomlast, randomlast + 3);
        

        //Display 3 Passwords 
        System.out.println("Basic Password:" + Password1);
        System.out.println("Medium Password:" + Password2);
        System.out.print("Complex Password:" + Password3);
        
        
     



    
        



    
    }
}