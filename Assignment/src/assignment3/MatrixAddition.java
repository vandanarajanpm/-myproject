package assignment3;

public class MatrixAddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int[][] arr1= {{1,2,4},{5,6,7},{3,5,7}};
     int[][] arr2= {{1,2,3},{3,5,2},{3,6,5}};
     int i,j;
     for(i=0;i<arr1.length;i++)
     {
    	 for(j=0;j<arr2[i].length;j++)
    	 {
    		 System.out.print(arr1[i][j]+arr2[i][j]+" ");
    	 }
    	 System.out.println();
    	 }
	}
	

}
