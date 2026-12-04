package com.fileoperation;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.model.Account;

public class FileOperation {

	public static void saveAccount(Account account)throws IOException{
	
		//FileWriter fileWriter = new FileWriter("src/com/fileoperation/accounts.txt", true);
		
		FileWriter fileWriter=new FileWriter("accounts.txt",true);
		BufferedWriter bufferedWriter=new BufferedWriter(fileWriter);
		bufferedWriter.write(account.getAccountNO()+
				","+ account.getAccountHolderName()+
				","+account.getAddharId()+
				"," +account.getBalance()+
				","+account.getPanCardNo()+
				","+account.getAddress()+
				","+account.getEmail()+
				","+account.getMobaileNo());
		
		bufferedWriter.newLine();
		bufferedWriter.close();
		System.out.println("Account Saved Successfully");
	}
	
	public static void showAllAccount() throws IOException{
		FileReader fileReader=new FileReader("accounts.txt");
		BufferedReader bufferedReader=new BufferedReader(fileReader);
		String data;
		System.out.println("=========================================" );
		System.out.println("              ALL ACCOUNT DATA            ");
		System.out.println("==========================================");
		while((data = bufferedReader.readLine() )!=null){
			System.out.println(data);
		}
		bufferedReader.close();	
	}
	
	public static void showFileInformation() throws IOException{
		File file=new File("accounts.txt");
		if(file.exists()) {
			System.out.println("--------------------------------");
			System.out.println(" FILE INFORMATION");
			System.out.println("---------------------------------");
			System.out.println("File Name :"+ file.getName());
			System.out.println("File Path :"+ file.getAbsolutePath());
			System.out.println("Can Read :"+ file.canRead());
			System.out.println("Can Write:"+ file.canWrite());
		}else {
			System.out.println("accounts.txt does not exist.");
		}
	}
	public static void backupFile() throws IOException{
		FileInputStream fis=new FileInputStream("accounts.txt");
		FileOutputStream fos=new FileOutputStream("accounts_backup.txt");
		int data;
		while((data = fis.read())!=-1) {
			fos.write(data);
		}
		fis.close();
		fos.close();
		System.out.println("Backup Created Successfully.");
	}
	
	public static void deleteFile()throws IOException{
		File file=new File("accounts_backup.txt");
		if(file.exists()) {
			if(file.delete()) {
			System.out.println("File deleted successfully");
		}else {
			System.out.println("Unable to delete the file");
		}
	}else {
		System.out.println("File Does not exist");
	}
	}

	public static void createBackup() {
		// TODO Auto-generated method stub
		
	}
}
