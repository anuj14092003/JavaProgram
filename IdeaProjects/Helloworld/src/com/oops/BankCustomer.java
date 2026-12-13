package com.oops;

import java.util.Scanner;

class Bank{
    public void ROI(){
        System.out.println("roi 0%");
    }
}
class SBI extends Bank{
    @Override
    public void ROI(){
        System.out.println("roi of sbi bank is 6%");
    }
    public void GoldLoan(){
        System.out.println("sbi will provide gold loan to the customer");

    }
}
class HDFC extends Bank{
    @Override
    public void ROI(){
        System.out.println("roi of hdfc bank is 10%");
    }
    public void FreeCreditCard(){
        System.out.println("hdfc bank will provide free creditcard for customers");
    }

}
class HelpDesk{
    public void helptoCustomer(Bank b){
        System.out.println("here you can get roi of your choosen bank");
        b.ROI();
        if (b instanceof SBI){
            SBI s = (SBI)b;
            s.GoldLoan();
        }
        if (b instanceof HDFC){
            HDFC h = (HDFC)b;
            h.FreeCreditCard();
        }
    }


}
public class BankCustomer {
    public static void main(String[] args) {
        HelpDesk help = new HelpDesk();
        boolean flag  = true;
        while(flag){
            System.out.println("1.Details of SBI bank\n 2.Details of HDFC bank\n 3.exit");
            Scanner sc = new Scanner(System.in);
            int input =sc.nextInt();
            if(input ==1){
                help.helptoCustomer(new SBI());
            }
             else if(input==2){
                 help.helptoCustomer(new HDFC());
            }
             else if(input==3){
                System.out.println("Thanku for choosing us.......");
                flag= false;
            }

        }

    }
}
