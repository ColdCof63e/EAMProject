package bt;

import java.io.File;
import org.springframework.ui.Model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import tools.jackson.databind.ObjectMapper;

@Controller
public class OrderController {
	
	@Autowired
	OrderRepository orderRepo;
	
	@RequestMapping("/order")
	public String home(Model model) {
		model.addAttribute("order", new Order());
		return "index";
	}
	
	@PostMapping("/stock")
	public @ResponseBody String placeOrder(
//			@RequestParam("orderId") String orderId,
			@RequestParam("tickerSymbol") String tickerSymbol,
			@RequestParam("stockName") String stockName,
			@RequestParam("quotePrice") String quotePrice,
			@RequestParam("openPrice") String openPrice,
			@RequestParam("closePrice") String closePrice,
			@RequestParam("volume") String volume,
			@RequestParam("bid") String bid,
			@RequestParam("ask") String ask) {
		
		ObjectMapper om = new ObjectMapper();
		Order order = new Order(null, tickerSymbol, stockName,
				Double.parseDouble(quotePrice),
				Double.parseDouble(openPrice),
				Double.parseDouble(closePrice),
				Integer.parseInt(volume),
				Double.parseDouble(bid),
				Double.parseDouble(ask));
		Order savedOrder = orderRepo.save(order);
		
		File f = new File("target/order.json");
		
		try {
			om.writeValue(f, savedOrder);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return "Order Placed!";
	}
}
