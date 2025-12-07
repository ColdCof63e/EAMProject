package marketService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/market")
public class MarketController {
	
	@Autowired
	MarketRepository marketRepo;
	
	@PostMapping("/addStock")
	public String addStock(@RequestBody Market stock) {
		marketRepo.save(stock);
		return "Market Listing saved for: "+stock.getTicker_symbol();
	}
	
    @GetMapping("/all")
    public List<Market> getAllStocks() {
        return marketRepo.findAll();
    }
	
	

}
