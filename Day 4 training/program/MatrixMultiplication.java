public class MatrixMultiplication {
    public static void main(String[] args) {
        int[][] a={{1,2,3},{4,5,6}};
        int[][] b={{7,8},{9,10},{11,12}};
        int m=a.length;
        int n=a[0].length;
        int p=b[0].length;
        if(n!=b.length){
            System.out.println ("not possible");
        }
        else{
            int[][] result=new int[m][p];
            for(int i=0;i<m;i++)
            {
                for(int j=0;j<p;j++)
                {
                    for(int k=0;k<n;k++)
                    {
                        result[i][j]+=a[i][k]*b[k][j];
                    }
                }
            }
            for(int[] row : result)
            {
                for(int value : row)
                {
                    System.out.print(value+" ");
                }
                System.out.println();
            }
        }
    }
}
