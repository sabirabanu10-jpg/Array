 class Matrixlar
 {
public static void main(String[] args)
 {
 int[][] A = { {1,8,3},{4,2,6}};
 int large = A[0][0];

for (int i = 0; i < A.length; i++)
	{
for (int j = 0; j < A[i].length; j++)
	{
		if(A[i][j]>large)
		{
			large=A[i][j];
   System.out.println(large);
		}

    }
	}
 }
 }