
public class Palindrome1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 333;
		int originalNumber = num;
		int reverseNumber = 0;
		int remainder = 0;
		
		while(num!=0)
		{
			remainder = num%10;
			reverseNumber = reverseNumber * 10 + remainder;
			num = num/10;
			
		}
		
		
		if (originalNumber==reverseNumber )
		{
			System.out.println("Palindrome Number");
		}
		else
			
		{
			System.out.println("Not a Palindrome Number");
			
		}
		
		
		
				

	}

}
