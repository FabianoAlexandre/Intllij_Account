package dev.com.farlausystem.application;

import dev.com.farlausystem.entities.Account;

import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Account account;

        System.out.print("Enter account number: ");
        int number = sc.nextInt();
        System.out.print("Enter account holder: ");
        sc.nextLine();
        String holder = sc.nextLine();
        System.out.print("Is there an initial deposit y/n ?");
        char opc = sc.next().charAt(0);
        if (opc == 'y'){
            System.out.print("Enter account initial deposit: ");
            double deposit = sc.nextDouble();
            account = new Account(number, holder, deposit);
        }else{
            account = new Account(number, holder);
        }
        System.out.println();
        System.out.println("Account data :");
        System.out.println(account);

        System.out.println();
        System.out.print("Enter deposit value : ");

        double depositValue = sc.nextDouble();
        account.deposit(depositValue);
        System.out.println("Update account data :");
        System.out.println(account);

        System.out.println();
        System.out.print("Enter withdraw value :");
        double withdraw = sc.nextDouble();
        account.withdraw(withdraw);
        System.out.println("Update account value :");
        System.out.println(account);

        sc.close();




    }
}