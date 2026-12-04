package com.model;

import java.util.Scanner;
import java.io.IOException;
import com.fileoperation.FileOperation;

public class SBI implements RBI {

    Account ac = new Account();
    Scanner sc = new Scanner(System.in);

    @Override
    public void createAccount() throws IOException {

        // System.out.println("Enter Account Number:");
        // int accNo=sc.nextInt();
        // ac.setAccountNO(accNo);

        int accNo = (int)(Math.random() * 9000);
        ac.setAccountNO(accNo);
        System.out.println();
        System.out.println("Your Account Number is: " + accNo);

        sc.nextLine();

        String name = Validator.validName();
        ac.setAccountHolderName(name);
        System.out.println();

        String address = Validator.validAddress();
        ac.setAddress(address);
        System.out.println();

        // System.out.println("Enter Account Holder Name:");
        // ac.setAccountHolderName(sc.next());

        // System.out.println("Enter Address:");
        // ac.setAddress(sc.next());

        System.out.println("Enter Mobaile NO:");

        while (true) {

            String mobile = sc.next();

            if (mobile.matches("[6-9][0-9]{9}")) {

                ac.setMobaileNo(Long.parseLong(mobile));
                System.out.println("Valid Mobile Number");
                break;

            } else {

                System.out.println("Invalid Mobile Number");
                System.out.println("Enter Mobaile NO:");
            }
        }

        System.out.println();

        System.out.println("Enter Account Balance Amount:");

        while (true) {

            String balance = sc.next();

            if (balance.matches("[0-9]+(\\.[0-9]+)?")) {

                double amount = Double.parseDouble(balance);

                if (amount >= 0) {
                    ac.setBalance(amount);
                    break;
                }
            }

            System.out.println("Invalid Balance Amount");
            System.out.println("Please enter valid amount.");
        }

        System.out.println();

        ac.setPanCardNo(Validator.validPanCard());
        System.out.println();

        ac.setAddharId(Validator.validAdharCard());
        System.out.println();

        ac.setEmail(Validator.validEmail());

        System.out.println();
        System.out.println("Your Account Created Successfully...!");

        FileOperation.saveAccount(ac);
    }

    @Override
    public void displayAccountDetails() throws IOException {

        System.out.println("Enter your Account Number:");

        int accNo = sc.nextInt();

        if (accNo == ac.getAccountNO()) {

            System.out.println("Account Number : " + ac.getAccountNO());
            System.out.println("Account Holder : " + ac.getAccountHolderName());
            System.out.println("Mobile Number  : " + ac.getMobaileNo());
            System.out.println("Address        : " + ac.getAddress());
            System.out.println("Email          : " + ac.getEmail());

        } else {

            System.out.println("Invalid Account No....!");
        }
    }

    @Override
    public void displayAccountBalance() {

        System.out.println("Enter Your Account Number:");

        int accNo = sc.nextInt();

        if (accNo == ac.getAccountNO()) {

            System.out.println("Account Balance IS rs:" + ac.getBalance() + ".");

        } else {

            System.out.println("Invalid Account No");
        }
    }

    @Override
    public void withdrawAmount() {

        System.out.println("Enter Your Account Number:");

        int accNo = sc.nextInt();

        if (accNo == ac.getAccountNO()) {

            System.out.println("Enter Withdraw Amount:");

            double amount = sc.nextDouble();

            if (amount <= 0) {

                System.out.println("Invalid Withdraw Amount");
                System.out.println("Please enter positive amount.");

            } else if (amount <= ac.getBalance()) {

                ac.setBalance(ac.getBalance() - amount);

                System.out.println("Withdraw Successful");
                System.out.println("Remaining Balance:" + ac.getBalance());

            } else {

                System.out.println("Insufficient Balance");
            }

        } else {

            System.out.println("Invalid Account Number");
        }
    }

    @Override
    public void DepositAmount() {

        System.out.println("Enter Your Account Number:");

        int accNo = sc.nextInt();

        if (accNo == ac.getAccountNO()) {

            System.out.println("Enter Deposit Amount :");

            double amount = sc.nextDouble();

            if (amount <= 0) {

                System.out.println("Invalid Deposit Amount");
                System.out.println("Please enter positive amount.");

            } else if (amount > 100000) {

                System.out.println("Deposit amount exceeds the limit.");

            } else {

                ac.setBalance(ac.getBalance() + amount);

                System.out.println("Deposit Successful");

                System.out.println("Upadated Balance :" + ac.getBalance());
            }

        } else {

            System.out.println("Invalid Account Number");
        }
    }

    @Override
    public void UpdateAccountInfo() {

        System.out.println("Enter Your Account Number :");

        int accNo = sc.nextInt();

        if (accNo == ac.getAccountNO()) {

            System.out.println("1.Update Mobaile Number");
            System.out.println("2.Update Address");
            System.out.println("3.Update Email");

            System.out.println("Enter your choice");

            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("Enter New Mobile Number:");

                    long mobile = sc.nextLong();

                    if (mobile >= 1000000000L &&
                        mobile <= 9999999999L) {

                        ac.setMobaileNo(mobile);

                        System.out.println(
                            "Mobile Number Updated Successfully.........!!");

                    } else {

                        System.out.println("Invalid Mobile Number");
                    }

                    break;

                case 2:

                    System.out.println("Enter New Address:");

                    String address = sc.nextLine();

                    ac.setAddress(address);

                    System.out.println("Address Updated Successfully");

                    break;

                case 3:

                    System.out.println("Enter New Email:");

                    String email = sc.nextLine();

                    ac.setEmail(email);

                    System.out.println("Email Updated Successfully");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } else {

            System.out.println("Invalid Account Number");
        }
    }

    @Override
    public void backupFile() throws IOException {

        // TODO Auto-generated method stub

    }

    @Override
    public void deleteFile() throws IOException {

        // TODO Auto-generated method stub

    }

    @Override
    public void showFileInformation() throws IOException {

        // TODO Auto-generated method stub

    }
}