import java.util.Scanner;


class ProjectBank {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        
        double balance = 0;
        boolean isRunning = true;
        int choice;
 
        while(isRunning){
            System.out.println("*************************");
            System.out.println("Bank System");
            System.out.println("*************************");
            System.out.println("1. Balance");
            System.out.println("2. deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("*************************");
            
            System.out.println("Enter your Choice on 1 - 4  :");

            choice = scanner.nextInt();

            switch(choice)
            {
                case 1 -> showBalance(balance);

                case 2 -> balance += Deposit();

                case 3 -> balance -= WithDraw(balance);

                case 4 -> isRunning = false;

                default -> System.out.println("Invalid Choice");
            }
        }



       
        scanner.close();
    }

    static void showBalance(double balance){

        System.out.println("*************************");
        System.out.printf("$%.2f%n", balance);
    }

    static double Deposit() {

        double amount;

        System.out.println("Enter an amount to be Deposited :  ");

        amount = scanner.nextDouble();

        if(amount < 0)
        {
            System.out.println("Amount cannot be deposited !");
            return 0;
        }
        else
        {
            return amount;
        }

        
    }

    static double WithDraw(double balance)
    {
        double amount;

        System.out.print("Enter an amount to WithDraw :  ");

        amount = scanner.nextDouble();

        if(amount > balance)
        {
            System.out.println("The amount you selected cannot be withdrawed !");
            return 0;
        }
        else if(amount < 0)
        {
            System.out.println("The amount cannot be negative :  ");
            return 0;
        }
        else 
        {
            return amount;
        }
    }
}