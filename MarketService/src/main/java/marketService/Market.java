package marketService;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Market {
	
	@Id
	private String ticker_symbol;
	private String stock_name;	
	private Double quote_price, open_price, close_price;
	private int volume;
	private Double	bid, ask,exchange;
	
	public String getTicker_symbol() {
		return ticker_symbol;
	}
	public void setTicker_symbol(String ticker_symbol) {
		this.ticker_symbol = ticker_symbol;
	}
	public String getStock_name() {
		return stock_name;
	}
	public void setStock_name(String stock_name) {
		this.stock_name = stock_name;
	}
	public Double getQuote_price() {
		return quote_price;
	}
	public void setQuote_price(Double quote_price) {
		this.quote_price = quote_price;
	}
	public Double getOpen_price() {
		return open_price;
	}
	public void setOpen_price(Double open_price) {
		this.open_price = open_price;
	}
	public Double getClose_price() {
		return close_price;
	}
	public void setClose_price(Double close_price) {
		this.close_price = close_price;
	}
	public int getVolume() {
		return volume;
	}
	public void setVolume(int volume) {
		this.volume = volume;
	}
	public Double getBid() {
		return bid;
	}
	public void setBid(Double bid) {
		this.bid = bid;
	}
	public Double getAsk() {
		return ask;
	}
	public void setAsk(Double ask) {
		this.ask = ask;
	}
	public Double getExchange() {
		return exchange;
	}
	public void setExchange(Double exchange) {
		this.exchange = exchange;
	}
	public Market(String ticker_symbol, String stock_name, Double quote_price, Double open_price,
			Double close_price, int volume, Double bid, Double ask, Double exchange) {
		super();
		this.ticker_symbol = ticker_symbol;
		this.stock_name = stock_name;
		this.quote_price = quote_price;
		this.open_price = open_price;
		this.close_price = close_price;
		this.volume = volume;
		this.bid = bid;
		this.ask = ask;
		this.exchange = exchange;
	}
	
	public Market() {
		super();
	}
}
