package edu.kh.array.practice;
import java.util.Scanner;
public class PracticeService {

	
		public void practice1() {
			
			int EvenSum = 0;
			int[] LengthNine = new int[9];
			for (int i=1 ; i <= LengthNine.length; i++) {
				System.out.print(i + " ");
				
				if((i-1) % 2 == 0) {
					EvenSum += i;
					
					
				}
				
				
			}
			
			System.out.printf("짝수 번째 인덱스 합 : %s", EvenSum);
		}
		
		public void practice2() {
			int EvenSum = 0;
			int[] LengthNine = new int[9];
			for (int i=9 ; i > 0; i--) {
				System.out.print(i + " ");
				
				if((i) % 2 == 0) {
					EvenSum += i;
					
					
				}
				
				
			}
			
			System.out.printf("짝수 번째 인덱스 합 : %s", EvenSum);
		}

		public void practice3() {
			
			Scanner Input = new Scanner(System.in);
			System.out.print("양의 정수 : ");
			
			int actualInput = Input.nextInt();
			int[] eNum = new int[actualInput];
			for (int i = 1 ; i <= actualInput; i++) {
				System.out.print(i);
				
				
			}
			
		}

		public void practice4() {
			Scanner InputArray = new Scanner(System.in);
			int flag = 1;
			
			for (int i = 0; i < 5; i++) {
				int[] arr = new int[i];
				System.out.print("입력" + i + ":");
				int InputArrayText = InputArray.nextInt();
			
				if (i == 4) {
					
						Scanner Search = new Scanner(System.in);
						System.out.print("검색할 값: ");
						int SearchNum = Search.nextInt();
						if (arr[i] == SearchNum) {
							System.out.print("인덱스: " + i);
			}
					
					
				
			}
				
				
			}
					
		
		

		}
}
				
				
		
			


			
				
			
			
			


