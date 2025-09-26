package assignment3;

public class AddMatrix {

	public static void main(String[] args) {
			// TODO Auto-generated method stub

		int[][] matrix1 = {{10,20},{30,40}};
		int[][] matrix2 = {{50,60},{70,80}};
		 
        int[][] sum = new int[2][2];
        
        for (int i=0;i<2;i++) {
        	for(int j=0;j<2;j++) {
        		sum[i][j]= matrix1[i][j] +matrix2[i][j];
        		
        		
        	}
        }
        System.out.println("sum of the matrices:");
        for(int i=0;i<2;i++) {
        	for(int j=0;j<2;j++) {
        		System.out.print(sum[i][j] +" ");
        	}
        	System.out.println();
        }
	}

}
