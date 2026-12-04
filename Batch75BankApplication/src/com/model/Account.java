package com.model;

public class Account {
	
	private int accountNO;
	private String accountHolderName;
	private String address;
	private long mobaileNo;
	private double balance;
	private String addharId;
	private String email;
	private String panCardNo;

	@Override
	public String toString() {
		return "Account [accountNO=" + accountNO + ", accountHolderName=" + accountHolderName + ", address=" + address
				+ ", mobaileNo=" + mobaileNo + ", balance=" + balance + ", addharId=" + addharId + ", email=" + email
				+ ", panCardNo=" + panCardNo + "]";
	}
	public int getAccountNO() {
		return accountNO;
	}
	public void setAccountNO(int accountNO) {
		this.accountNO = accountNO;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getMobaileNo() {
		return mobaileNo;
	}
	public void setMobaileNo(long mobaileNo) {
		this.mobaileNo = mobaileNo;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAddharId() {
		return addharId;
	}
	public void setAddharId(String addharId) {
		this.addharId = addharId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPanCardNo() {
		return panCardNo;
	}
	public void setPanCardNo(String panCardNo) {
		this.panCardNo = panCardNo;
	}
	
}
