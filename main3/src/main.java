import java.util.Scanner;
public class main {
    public static double balance;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;
        char continueOption;

        System.out.println("Enter balance: $");
        balance = input.nextDouble();
        do{
            System.out.println("Deposit......Type1");
            System.out.println("Withdraw.....Type2");
            System.out.println("Loan.........Type3");
            option = input.nextInt();


            switch (option) {
                case 1:
                    System.out.println("How much money would you like to deposit? ");
                    double deposit = input.nextDouble();
                    depositamount(deposit);
                    break;
                case 2:
                    System.out.println("How much money would you like to withdraw?");
                    double withdraw = input.nextDouble();
                    withdrawamount(withdraw);
                    break;
                case 3:
                    System.out.println("How much money would you like for a loan?");
                    double loan = input.nextDouble();
                    System.out.println("Months?:");
                    int months = input.nextInt();
                    System.out.println("Interest Rate?:");
                    int interest = input.nextInt();
                    loanamount(loan,months, interest);
                    break;
            } System.out.println("Do you want to continue? (y/n)");
            continueOption = input.next().charAt(0);

        } while (continueOption == 'y');

        }

    public static void depositamount(double deposit){
        System.out.println("Successful Transaction");
        balance += deposit;
        System.out.println("New balance: " + (balance));
    }
    public static void withdrawamount(double withdraw){
        System.out.println("Successful Transaction");
        if (balance <= 0){
            System.out.println("Your Account is empty " + balance);
        }
        else if(balance < withdraw){
            System.out.println("Not Enough Funds");
        }
        else {
            balance -= withdraw;
            System.out.println("New balance: " + (balance));
        }
    }
    public static void loanamount(double loan, int months, double interest){
            double monthlyInterestRate = (interest / 100) / 12;
            double payment = (loan * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -months));

            System.out.println("Loan amount: " + loan);
            System.out.println("Months: " + months);
            System.out.println("Interest Rate: " + interest + "%");
            System.out.println("Successful Loan");
            System.out.printf("Monthly Payment: $%.2f\n", payment);
        }
    }

