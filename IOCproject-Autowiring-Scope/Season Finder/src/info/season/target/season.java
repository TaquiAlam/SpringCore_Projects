package info.season.target;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("Sn")
public class season {
    
	@Autowired
	public LocalDate Mn;
	
	public void generatemessage() {
		int Months= Mn.getMonthValue();
		if(Months<=4) {
			System.out.println("Winter Season");
		}else if(Months>4 && Months<=9) {
			System.out.println("Summer Season");
		}else {
			System.out.println("Rainy season");
		}
		
	}
	
	
}
