package bankApplication;
import java.util.Scanner;


public class Main
{
    public static  Scanner sc=new Scanner(System.in);
    public static void getValidatePin(CustomerAccount customer,int pin) throws InvalidPinException
    {
           if(pin!=customer.pin)
           {
              throw new InvalidPinException("Your PIN is invalid. Try again!");
              
           }
           else{
              System.out.println("pin verified successfully");
           }
    }
    public static void validateWithdrawAmount(CustomerAccount customer)throws InsufficientBalanceException
    {
             if(customer.wid_amt <= 0)
             {
                throw new InsufficientBalanceException("Withdrawal amount must be positive");
             }
             if(customer.wid_amt>customer.cur_bal)
             {
                throw new InsufficientBalanceException("Insufficient balance in the account");
             }
             else{
                System.out.println("Please collect the withdrawn amount");
                customer.cur_bal-=customer.wid_amt;
                System.out.println("Remaining balance: " + customer.cur_bal);
             }
    }
    public static void main(String[] args) {
        try{
           
            System.out.println("Enter your withdrawal amount:");
            int am=sc.nextInt();
            CustomerAccount customer=new CustomerAccount(10002334,"rahul",87000,1104,am);
            System.out.println("Enter your PIN:");
            int pin=sc.nextInt();
            getValidatePin(customer,pin);
            validateWithdrawAmount(customer);
        }
        catch(InsufficientBalanceException ae)
        {
            System.out.println(ae.getMessage());
        }
        catch(InvalidPinException e)
        {
            System.out.println(e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}