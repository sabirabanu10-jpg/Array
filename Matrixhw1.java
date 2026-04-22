import java.util.Scanner;
class Matrixhw1
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println(" MATRIX 2X2 ADDITION :");
		System.out.println("ENTER THE  ROW SIZE :" );
		System.out.println("ENTER THE  COlumn SIZE :" );
		int row=sc.nextInt();
		int col=sc.nextInt();ln
        int A[][]=new int[row][col];
		int B[][]=new int[row][col];
		int sum[][]=new int[row][col];
		boolean result=true;
		
do   
     {
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.println("ENTER THE MATRIX  value of A "+ i+ " " +j+ " " );
				A[i][j]=sc.nextInt();
				
			}
		}
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.println("ENTER THE  MATRIX value of B "+ i+ " " +j+ " " );
				B[i][j]=sc.nextInt();
				
			}
		}
	
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				sum[i][j]=A[i][j]+B[i][j];
				System.out.println("THe SUM OF TWO MATRIX IS :" +sum[i][j] );
				
				
			}
			System.out.println();
		}
	}while(false);
	
    }
		
	
	
}