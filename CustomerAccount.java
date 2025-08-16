package bankApplication;
public class CustomerAccount{
        long accno;
        String name;
        int cur_bal;
        int pin;
        int wid_amt;
        public CustomerAccount(long accno,String name,int cur_bal,int pin, int wid_amt)
        {
            this.accno=accno;
            this.name=name;
            this.cur_bal=cur_bal;
            this.pin=pin;
            this.wid_amt=wid_amt;
        }
}