package accountService;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
@RequestMapping("/account")
public class AccountController {
	
	@Autowired
	AccountTransRepo accountRepo;
	
	@PostMapping("/transaction")
	@ResponseBody
	public String transaction() throws IOException {
		ObjectMapper om = new ObjectMapper();
		
		File file = new File("E:\\Classes\\Sem-4\\Thursday\\EAM\\ProjectWorkSpace\\OrderService\\target\\order.json");
		System.out.println("File read successfully!");
		
		try {
			JsonNode orderNode = om.readTree(file);
			
			String ticker = orderNode.get("tickerSymbol").asText();
			Double price = orderNode.get("quotePrice").asDouble();
			int quantity = orderNode.get("volume").asInt();
			
			Account trans = new Account();
			trans.setPrice(price);
			trans.setTickerSymbol(ticker);
			trans.setQuatity(quantity);
			trans.setAccountNo("ABC124");
			
			accountRepo.save(trans);
			
			return "Transaction added for: " + ticker;
			
		} catch (Exception e) {
			e.printStackTrace();
			
			return "Failed to return file! "+ e.getMessage();
		}
	}
}
