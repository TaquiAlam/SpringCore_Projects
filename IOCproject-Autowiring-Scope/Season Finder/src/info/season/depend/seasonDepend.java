package info.season.depend;
import java.time.LocalDate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="info.season.target")
public class seasonDepend {
	
	@Bean(name="MONTHS")
	public LocalDate createMonth(){
		
		return LocalDate.now();
		
		
	}
	

}
