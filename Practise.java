import java.util.Scanner;
class Practise
{
	public static void main (String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the employee strength :");
		int strength=sc.nextInt();
		int age[]=new int[strength];
		boolean result=true;
		do
		{
			System.out.println("Choose the choice:");
			System.out.println("1.Insert the employee age:");
			System.out.println("2.Display the employee age:");
			System.out.println("3.sum of the all age:");
			System.out.println("4.print the even age:");
			System.out.println("5.print the maximum age:");
			System.out.println("6.print the minimum age:");
			System.out.println("7.count the employee:");
			
	        byte choice = sc.nextByte();
			switch(choice)
			{
				case 1:
				{
					for(int i=0;i<age.length;i++)
					{
						System.out.println("Enter the employee"+i+ "the age :");
					age[i]=sc.nextInt();
				
					}
					break;
				}
				case 2:
				{
					for(int i=0;i<age.length;i++)
					{
						System.out.println(" Display the employee :"+age[i]);
					}
					break;
						
				}
				case 3:
				{   int sum=0;
					for(int i=0;i<age.length;i++)
					{
						sum+=age[i];
					
		            
						
					}System.out.println(" The sum of employee " +sum);
					break;
						
				}
				case 4:
				{
					
				for(int i=0;i<age.length;i++)
				{ 
			       if(age[i]%2==0)
				   {
					   System.out.println(" The even age is :" +age[i]);
						
				   }
				}
				break;
				}
				case 5:
				{ 
				int large=0;
					for(int i=0;i<age.length;i++)
					{
						if(age[i]>large)
						{
							large=age[i];
						
						}
						
					}
					System.out.println(" The largest no of age "+large);
					break;
				}
				
				case 6:
				{
					int small=age[0];
					for(int i=0;i<age.length;i++)
					{
						if(age[i]<=small)
						{
							small=age[i];
							
						}
					}
					System.out.println(" The largest no of age "+small);
							
					break;
					}
					

				
				case 7:
				{ 
				for(int i=0;i<age.length;i++)
				{
					
				}System.out.println( "The no of count is" +age.length);
				break;	
				}
              case 8:
			  {
				  System.out.println("Exit ");
				  
				  result=false;
						}
				}
				
		}
		while(result);
	}

}