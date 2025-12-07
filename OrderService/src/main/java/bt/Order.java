package bt;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document
public class Order {

	@Id
	private String orderId;
	private String tickerSymbol;
	private String stockName;
	private double quotePrice, openPrice, closePrice;
	private int volume;
	private double bid, ask;

	public String getOrderId() {
		return orderId;
	}

	public String getTickerSymbol() {
		return tickerSymbol;
	}

	public String getStockName() {
		return stockName;
	}

	public double getQuotePrice() {
		return quotePrice;
	}

	public double getOpenPrice() {
		return openPrice;
	}

	public double getClosePrice() {
		return closePrice;
	}

	public int getVolume() {
		return volume;
	}

	public double getBid() {
		return bid;
	}

	public double getAsk() {
		return ask;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public void setTickerSymbol(String tickerSymbol) {
		this.tickerSymbol = tickerSymbol;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public void setQuotePrice(double quotePrice) {
		this.quotePrice = quotePrice;
	}

	public void setOpenPrice(double openPrice) {
		this.openPrice = openPrice;
	}

	public void setClosePrice(double closePrice) {
		this.closePrice = closePrice;
	}

	public void setVolume(int volume) {
		this.volume = volume;
	}

	public void setBid(double bid) {
		this.bid = bid;
	}

	public void setAsk(double ask) {
		this.ask = ask;
	}

	public Order(String orderId, String tickerSymbol, String stockName, double quotePrice, double openPrice,
			double closePrice, int volume, double bid, double ask) {
		super();
		this.orderId = orderId;
		this.tickerSymbol = tickerSymbol;
		this.stockName = stockName;
		this.quotePrice = quotePrice;
		this.openPrice = openPrice;
		this.closePrice = closePrice;
		this.volume = volume;
		this.bid = bid;
		this.ask = ask;
	}

	public Order() {
		super();
	}

}
