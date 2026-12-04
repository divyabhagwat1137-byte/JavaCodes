package com.model;

import java.io.IOException;

public interface RBI  {
	
public 	void createAccount() throws IOException;
	
public 	void displayAccountDetails() throws IOException;
	
public 	void  displayAccountBalance();
	
public 	void  withdrawAmount() ;
	
public 	void DepositAmount();
	
public 	void UpdateAccountInfo();
	
public 	void showFileInformation() throws IOException;

public 	void backupFile() throws IOException;
	
public 	void deleteFile() throws IOException;
}
