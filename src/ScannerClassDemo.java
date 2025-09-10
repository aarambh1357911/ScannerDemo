import java.util.Scanner;

public class ScannerClassDemo {

    public static void main(String[] args) {
        System.out.println("Enter your name");
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        System.out.println("Enter your age");
        int age = sc.nextInt();
        if(age>=21){
            System.out.println(name+  " is a  major ");
        }else{
            System.out.println(name +" is a minor");
        }

    }

}
