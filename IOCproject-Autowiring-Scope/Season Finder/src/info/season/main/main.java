package info.season.main;
import info.season.target.*;
import info.season.depend.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//making connection
          AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(seasonDepend.class);
          //Getting target Spring Bean Class...
          season mahool=ctx.getBean("Sn",season.class);
          //invoke business method
          mahool.generatemessage();
          
          ctx.close();
	}

}
