import java util.ArrayList ;
import java.util.Scanner;
 
class Coustomer {
    int accNO;
    String name;
    double balence ;
    
    Coustomer (int a, String n, double b) {
        accNO = a;
        name = n;
        balance = b;
    }
}

public class BankingSystem {
    static ArrayList<Coustomer> list = new ArrayList<>();
    static Scanner sc = new Scanner (System.in);
    static int accNO = 1001;

    public static void main(String[] args) {
        int ch ;
        do{
           System.out.println("\n1.Add 2.Change Name 3.Check Balance");
           System.out.println("4.Update Balance 5.Summary 6.Quit");
           System.out.print("Choice: ");
           ch = sc.nextInt();

           if (ch==1) add();
           else if (ch==2) changeName();
           else if (ch==3) check();
           else if (ch==4) update();
           else if (ch==5) summary();
           else if (ch==6) System.out.println("Goodbye!");
           else System.out.println("Wrong choice");
        }while (ch !=6);
    }

    static void add() {
    sc.nextLine();
    System.out.print("Name: ");
    String n = sc.nextLine();
    System.out.print("Balance : ");
    double b = sc.nextDouble();

    list.add(new Customer(AccNo, n, b));
    System.out.println("Account created: " + accNO);
    accNo++;
    }
    
    static void changeName(){
        Customer c = find();
        if (c !=null) {
            sc.nextLine();
            System.out.print("New Name: ");
            c.name = sc.nextLine();
            System.out.println("Name changed ");
        }
    }

     static void check() {
        Customer c = find();
        if (c != null)
            System.out.println("Balance:" + c.balance);
    } 

     static void check() {
        Customer c = find();
        if (c != null){
            System.out.print("Amount (+/-): ");
            c.balance += sc.nextDouble();
            System.out.println("Updated Balance: " + c.balance);
        }
           
    }
    static void summary(){
        for (Customer c : list)
            System.out.println(c.accNo + " " + c.name + " " + c.balance);
    }  

    static Customer find() {
        System.out.print("Account No: ");
        int a = sc.nextInt();
        for (Customer c : list)
            if (c.accNo == a) return c;

        System.out.println("Not found");
        return null;
    }
}
