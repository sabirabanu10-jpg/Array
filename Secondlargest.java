import java.util.Scanner;
class Secondlargest
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size :");
		int size =sc.nextInt();
		int arr[]=new int[size];
		System.out.print("FIND THE SECOND LARGEST NUMBER:");
		for(int i=0;i<arr.length;i++)
		{
				System.out.println("Enter the" +i+ "the value");
				arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++)
			{
				System.out.println(arr[i]);
			}
			int large=0;
            int secondlarge=0;			

			for(int i=0;i<arr.length;i++)
			{
				if(arr[i]>large)
				{
				   secondlarge=large;
				   large=arr[i];
				}
				else if(arr[i]>secondlarge&&arr[i]>large)
				{
					secondlarge=arr[i];
				}
								
			}
			System.out.println("THE SECOND LARGEST NO IS :" +secondlarge);
	}
}