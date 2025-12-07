package accountService;

import java.sql.Date;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface AccountTransRepo extends MongoRepository<Account, String> {

}
