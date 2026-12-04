package com.model;

import java.util.Scanner;
import java.io.IOException;
import com.fileoperation.FileOperation;

public class AdminController {

	
	public static void main(String[] args)throws IOException {
		
		Scanner sc=new Scanner(System.in);
		
		RBI rbi=new SBI();
		
		boolean flag=true;
		
		System.out.println();
		System.out.println("========================================");
		
		System.out.println("*********** WELCOME TO SBI **********");
		System.out.println("*********** BANK APPLICATION ********");
		System.out.println("========================================");
		System.out.println();
		
		while (flag) {
			
		System.out.println();
		System.out.println("----------------------------------------");
		System.out.println("                   MAIN MENU");
		System.out.println("----------------------------------------");
		System.out.println("            1.Create Account            ");
		System.out.println("            2.Display Account Details   ");
		System.out.println("            3.Display Account Balance   ");
		System.out.println("            4.Withdraw Amount           ");
		System.out.println("            5.Deposit Amount           ");
		System.out.println("            6.Update Account Information");
		System.out.println("            7.Show File Information     ");
		System.out.println("            8.Backup file Creation      ");
		System.out.println("            9.Delete file               ");
		System.out.println("            10.Exit                     ");

		System.out.println("-----------------------------------------");
		
		System.out.println("               Enter your Choice 1 to 10:");
		
		
		int ch=sc.nextInt();
		sc.nextLine();
          		
		switch(ch) {
		
		case 1:{
			
			System.out.println();
            System.out.println("==============================================");
            System.out.println("              CREATE ACCOUNT");
            System.out.println("==============================================");

			
			rbi.createAccount();
			
			 System.out.println("==============================================");
			break;
			
		}
		case 2:{
			
			System.out.println();
            System.out.println("==============================================");
            System.out.println("          ACCOUNT DETAILS");
            System.out.println("==============================================");
			
            
			rbi.displayAccountDetails();
			
			System.out.println("==============================================");
			
			break;
		}
		case 3:{
			System.out.println();
            System.out.println("==============================================");
            System.out.println("          ACCOUNT BALANCE");
            System.out.println("==============================================");

			
			rbi.displayAccountBalance();
			
			System.out.println("==============================================");
			break;
		}
		case 4:{
			
			System.out.println();
            System.out.println("==============================================");
            System.out.println("          WITHDRAW AMOUNT");
            System.out.println("==============================================");

			
			rbi.withdrawAmount();
			
			System.out.println("==============================================");
			break;
		}
		case 5:{
			
			System.out.println();
            System.out.println("==============================================");
            System.out.println("          DEPOSIT AMOUNT");
            System.out.println("==============================================");

			rbi.DepositAmount();
			
			 System.out.println("==============================================");
			break;
		}
		case  6:{
			
			System.out.println();
            System.out.println("==============================================");
            System.out.println("       UPDATE ACCOUNT INFORMATION");
            System.out.println("==============================================");

			
			rbi.UpdateAccountInfo();
			
			 System.out.println("==============================================");
			break;
		}
		
		
		case 7: {
		    
		    System.out.println();
		    System.out.println("==============================================");
		    System.out.println("             SHOW FILE INFORMATION");
		    System.out.println("==============================================");

		    FileOperation.showFileInformation();

		    System.out.println("==============================================");
		    break;
		}

		case 8: {
		    
		    System.out.println();
		    System.out.println("==============================================");
		    System.out.println("             BACKUP FILE CREATION");
		    System.out.println("==============================================");

		    FileOperation.backupFile();

		    System.out.println("==============================================");
		    break;
		}

		case 9: {
		    
		    System.out.println();
		    System.out.println("==============================================");
		    System.out.println("                DELETE FILE");
		    System.out.println("==============================================");

		    FileOperation.deleteFile();

		    System.out.println("==============================================");
		    break;
		}
		case 10:{
			
			 System.out.println();
            System.out.println("==============================================");
            System.out.println("       Thank You For Visiting SBI Bank");
            System.out.println("==============================================");

			System.out.println("Thanks for visiting");
			flag=false;
			break;
			
		}
		
		default:
			
			 System.out.println();
             System.out.println("----------------------------------------------");
             System.out.println("       Invalid Choice! Please Try Again.");
             System.out.println("----------------------------------------------");
			System.out.println("Invalid Choice  try again.....!!");
		}
		
		}
	}
}
