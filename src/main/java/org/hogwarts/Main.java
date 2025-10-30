package org.hogwarts;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Transaction> transactions = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean IDK = true;
        while (IDK){

            System.out.println("If you want to add transaction(write 'add)'\n" +
                    "if you want to show balance(write 'balance')\n" +
                    "if you want to show all transactions(write 'transactions')\n" +
                    "if ypu want to exit(write 'exit')\n)");

            String CommandConsole = scanner.nextLine();
            String[] remakeCommandConsole = CommandConsole.split(" ");

            if(remakeCommandConsole[0].equals("add")){

                System.out.println("Write amount: ");
                String TransAmount = scanner.nextLine();

                System.out.println("Write it's income or expenses");
                String TransInfo = scanner.nextLine();


            }

        }



    }

    public static void showAllTrans(){

    }

    public static void addTrans(String addTransAmount, boolean addTransInfo){

    }

    public static void calculateBalance(){

    }
}