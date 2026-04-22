import java.util.Scanner;
class Arrayhw
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER THE ARRAY SIZE :");
		int size= sc.nextInt();
		int arr []=new int[size];
		boolean result=true;
		do{
			System.out.println("ENTER THE CHOICE :");
			System.out.println("1.INSERT THE ELEMENTS :");
			System.out.println("2.DISPLAY THE ELEMENT :");
			System.out.println("3.COUNT THE EVEN NUMBERS:");
			System.out.println("4.COUNT THE ODD NUMBERS");
			int choice=sc.nextInt();
		if(choice==1)
		{
			for(int i=0;i<arr.length;i++)
			{
				System.out.println("Enter the" +i+ "the value");
				arr[i]=sc.nextInt();
			}
		}
		else if(choice==2)
		{
			for(int i=0;i<arr.length;i++)
			{
				System.out.println(arr[i]);
			}
		}
		else if(choice==3)
		{
			int count=0;
					for(int i=0;i<arr.length;i++)	
					{ 
				if(arr[i]%2==0)
				{ 
			       count=count+1;
				  
					
				}
					}
			System.out.println(count);
		}
		else if(choice==4)
		

		{
			int count=0;
					for(int i=0;i<arr.length;i++)	
					{ 
				if(arr[i]%2!=0)
				{ 
			       count=count+1;
				   
					
				}
					}
			System.out.println(count);
		}
		else 
		{
			System.out.println("exit");
			result=false;
		}
			
						
		}while(result);
	}
		
}
		
	
