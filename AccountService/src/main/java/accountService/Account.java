package accountService;

import java.sql.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Account {

	@Id
	private String transactionId;
	private String accountNo;
	private int quatity;
	private double price;
	private String tickerSymbol;
	
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public int getQuatity() {
		return quatity;
	}
	public void setQuatity(int quatity) {
		this.quatity = quatity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getTickerSymbol() {
		return tickerSymbol;
	}
	public void setTickerSymbol(String tickerSymbol) {
		this.tickerSymbol = tickerSymbol;
	}
	public Account(String transactionId, String accountNo, int quatity, double price, String tickerSymbol) {
		super();
		this.transactionId = transactionId;
		this.accountNo = accountNo;
		this.quatity = quatity;
		this.price = price;
		this.tickerSymbol = tickerSymbol;
	}
	public Account() {
		super();
	}
	
	
}
