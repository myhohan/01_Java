package edu.kh.array2.ex;
import java.util.Arrays;
public class practice1 {
	public void practice () {
		
			int[][] arr = {{1,2,3}, 
					{4,5,6}, 
					{7,8,9} };
		// 행 별로 합출력
		// 0행의 합 : 6
		// 1행의 합 : 15
		// 2행의 합 : 24
			for(int col = 0; col < arr[col].length; col++) {
				int sum = 0; 
		for(int row = 0; row < arr.length; row++) { // 행 반복(0, 1, 2)



		 // 열 반복
			
			sum += arr[row][col];
			//         0 	 0			-> 1
			//		   0     1			-> 2
			//		   0	 2  		-> 3
			//	----------------------------0행의 합은 : 6
			// 		   1	 0			-> 4
			//		   1 	 1			-> 5
			// 		   1	 2			-> 6
			// -----------------------------1행의 합은 : 15
			// 		   2     0			-> 7
			// 		   2 	 1			-> 8
			//		   2 	 3 			-> 9
			
		} // 안쪽 for문 중괄호 끝
		System.out.printf("%d열의 합 : %d\n", col, sum);
			}
		}
	
}
	

