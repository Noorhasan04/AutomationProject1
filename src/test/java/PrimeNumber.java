
public class PrimeNumber {

	
		public static void main(String[] args) {
			
		
			int num =10;
			
			int total_divided_count =0;
		
			for(int i=1; i<=num; i++)
			{
					if(num%i==0)
					{
						total_divided_count++;
					}
					
			}
			
			
			if(total_divided_count==2){
				System.out.println("Prime Number");
			}
			else{
				System.out.println("Not a Prime Number");
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
		}

	}
