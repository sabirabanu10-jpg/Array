import java.util.Scanner;
class Shopping
{
		public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER THE NUMBER OF ITEMS :");
		int items= sc.nextInt();
		double arr[]=new double[items];
		double sum=0;
		boolean result=true;
		do
			{
				/*create the array */
					for(int i=0;i<arr.length;i++)
					{
						System.out.println("Enter the no"+i+ "the items :");
					arr[i]=sc.nextDouble();
				
					}
				 /*insert the value */
					for(int i=0;i<arr.length;i++)
					{
						System.out.println(" Display the items :"+arr[i]);
					}
				
						
				/*total the items */
				  {   
				    
					for(int i=0;i<arr.length;i++)
					{
						sum+=arr[i];
					
		            }
					System.out.println(" Total AMOUNT  " +sum);
	
					}
			/*check the discount*/
				
		
				  
			double discountRate=0;
			       if(sum>5000)
				   {
					    discountRate=0.2;
					  
				
					
				   }
				   else if(sum>2000)
				   {
					   discountRate=0.1;
					  
					   
				   }
				   else
				   {
					  discountRate=0.0;
					  
				   }
				
				
				
			
		double discountAmount =sum * discountRate;
        double FinalAmount =sum- discountAmount;
		{    
		          System.out.println(" The DISCOUNT AMOUNT is :" +discountAmount);
			
					System.out.println(" The final amount is :" +FinalAmount);
				
			
			       
			}
						
	  }	while(result=false);	
	  
	}				

}