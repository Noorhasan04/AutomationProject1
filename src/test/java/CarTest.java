import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CarTest {
	 @BeforeClass
	    public void beforeClass() {
	        System.out.println("Open Cart Page");
	    }

	    @Test
	    public void addToCart() {
	        System.out.println("Cart Test");
	    }
	}

