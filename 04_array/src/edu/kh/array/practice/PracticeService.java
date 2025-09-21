package edu.kh.array.practice;
import java.util.Scanner;
import java.util.Arrays;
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
			int[] arr = new int[5];
			
			for (int i = 0; i < 5; i++) {
				
				System.out.print("입력" + i + ":");
				arr[i] = InputArray.nextInt();
				
				
			}
			
					
						Scanner Search = new Scanner(System.in);
						System.out.print("검색할 값: ");
						int SearchNum = Search.nextInt();
						boolean flag = false;
						for (int i = 0; i < arr.length; i++) {
							if (arr[i] == SearchNum) {
							
							System.out.print("인덱스: " + i);
							flag = true;
			}
			
					
		}
			}
		
			
				
				
			
					
		
		

		
		
		
		public void practice5()  {
			Scanner doubleCheck = new Scanner(System.in);
			System.out.print("문자열: ");
			String CheckNum = doubleCheck.next();
			System.out.print("문자 :");
			char ch = doubleCheck.next().charAt(0);
			
			int count = 0;
			
			char[] arr = new char[CheckNum.length()];
			char[] index = new char[CheckNum.length()];
			 // 1-2) 입력한 문자열을 한글자씩 잘라내어
			 // 모든 요소에 순서대로 대입하기
			
			System.out.println("application에 i가 존재하는 위치(인덱스) :");
			for(int i = 0; i < CheckNum.length(); i++) {
				index[i] = CheckNum.charAt(i);
				
				if (index[i] == ch) {
					System.out.print(i);
				count++;
				
					
					
				}
				else {
					continue;
				}
			
			
				
			
				
					
			}
				if(count > 0) {
					System.out.printf("i 개수: %d", count);
				
			}
			
			
			
			
			
			// application에 i가 존재하는 위치(인덱스) : 4 8 출력 필요
			
		}
		
		
		public void practice6() {
			
			int[] IntegerReceptor = new int[5];
			int sum = 0;
			Scanner IntegerCount = new Scanner(System.in);
			System.out.print("정수 : ");
			int Integer = IntegerCount.nextInt();
			
			for(int i = 0; i < Integer; i++) {
				System.out.print("배열 0번째 인덱스에 넣을 값 : ");
				IntegerReceptor[i] = IntegerCount.nextInt();
				sum = +IntegerReceptor[i];
			}
			
			System.out.print(Arrays.toString(IntegerReceptor));
			System.out.print(sum);
			
		}
		
		
		public void practice7() {
			
			
			Scanner SSN = new Scanner(System.in);
			String SSNseries = SSN.next();
			
			char[] SSNlength = new char[SSNseries.length()];
			
			for (int i=0; i < 15 ; i++) {
				//
			
			
			System.out.print(Arrays.toString(SSNlength));
			
			
		}
			
			
			
		}
		
		public void practice8() {
			//
		}
		
		public void practice9() {
		int[] IntArray= new int[10];
		
		for (int i=0; i < 10; i++) {
			IntArray[i] = (int)(Math.random() * 10);
			System.out.print(IntArray[i]);
		}
		
		}
		
		public void practice10() {
			int[] IntArray= new int[10];
			
			int max = 0;
			int min = 0;
			for (int i=0; i < 10; i++) {
				IntArray[i] = (int)(Math.random() * 10 + 1);
				System.out.print(IntArray[i]);
				for ( int x = 0; x < i; x++) {
					if (IntArray[x] > IntArray[x+1]) {
						break;
					}
					else if (IntArray[x] < IntArray[x+1]) {
						max = IntArray[x+1];
					}
					else if (IntArray[x] > IntArray[x+1]) {
						min = IntArray[x];
					}
				}
				
				// 완료했지만 보완 필요함 0이 포함되고 0이 포함되었을때 최대값이 0표시됨
				
				
				
				
				
			
			
			}
			
			System.out.print("최대값 :" + max);
			System.out.print("최소값 :" + min);
			
			
		}	
			public void practice11() {
				
				int[] Array = new int[10];
				
				
				for (int i = 0; i < 10; i++) {
					int random = (int)(Math.random() * 10 + 1);
					Array[i] = random;
					
					
					for (int x = 0; x < i; x++) {
						if (random == Array[x]) {
							x--;
							break;
						}
					
						
						
				}
					System.out.print(Array[i]);	
				}
				
			}
			
			public void practice12() {
				// 로또 번호 생성기
				// 배열을 이용한 중복데이터 제거 +  정렬
				// 1. 1 ~ 45 사이 중복되지 않은 난수 6개 생성
				// 2. 생성된 난수를 오름차순 정렬
				// [5, 11, 13, 18, 24, 25]
				
				// 1) 정수 6개를 저장할 배열 선언 및 할당
				int[] lotto = new int[6];
				
				// 2) 생성된 배열(lotto)을 처음부터 끝까지
				// 순차접근하는 for문 작성
				for(int i = 0; i < lotto.length; i++) {
					// 3) 1 ~ 45 사이 난수 생성
					int random = (int)(Math.random() * 45 + 1);
					
					// 4) 생성된 난수를 순서대로 배열 요소에 대입
					lotto[i] = random;
					// lotto[0] = 8; // [8, 0, 0, 0, 0, 0]
					// lotto[1] = 10; // [9, 10, 0, 0, 0]
					// lotto[2] = 15 ; [8, 10, 15 ,0, 0, 0]
					// 5) 중복 검사를 위한 for문 작성
					for(int x = 0; x < i; x++) {
						// 6) 현재 생성된 난수와 같은 수가
						// 이전 요소에 있는지 검사
						if(random == lotto[x]) {
							i--; 
							// i가 1씩 증가할 때마다 난수 생성
							// -> 중복 값이 있으면 난수 하나 더 생성
							// -> i값을 인위적으로1 감소시켜서
							// 기회를 한 번 더 주는 것
							break;
							// 앞쪽에서 중복데이터를 발견하면
							// 남은 값은 비교할 필요 없다!
							// -> 효율 향상을 위해서 중목검사용 for문 종료
							
							
							
						}
					}
					
				}// for 문 끝
				
				// --> 자바가 정렬 방법을 미리 만들어서 제공
				// Arrays.sort(배열명) : 
				Arrays.sort(lotto);
				System.out.println(Arrays.toString(lotto));
			} 
			
			public void practice13 () {
						Scanner Array = new Scanner(System.in);
						String ArrayGather = Array.next();
						
						String[] arr = new String[12];
						
						for (int i = 0; i < ArrayGather.length() ; i++) {
							
						
						char ch = Array.next().charAt(i);
						for (int x = 0; x < i; x++ ) {
						arr[x] += ch;
						
						System.out.print(arr[x]);
						}
						}
						
						
						
				
			}
		
			public void practice14 () {
				Scanner hpc = new Scanner(System.in);
				System.out.print("배열의 크기를 입력하세요 : ");
				int HPCenter = hpc.nextInt();
				
				String[] hpccontain = new String[6];
				for (int K = 0; K < 6; K++) {
				for (int i = 0; i < HPCenter; i++) {
					System.out.print((i+1) + "번째 문자열 : ");
					
					hpccontain[K] += hpc.next();
				}
				System.out.print("더 값을 입력하시겠습니까?(Y/N) :");
				String YesorNo = hpc.next();
				if (YesorNo.equals("Y")) {
					System.out.print("더 입력하고 싶은 개수:");
				int HPCenter2 = hpc.nextInt();
					for (int x = 0; x < HPCenter2; x++) {
						System.out.print((HPCenter + x + 1) + "번째 문자열:");
						
						hpccontain[K] += hpc.next();
				}
				System.out.print("더 값을 입력하시겠습니까?(Y/N) :");
				String YesorNo2 = hpc.next();
					if (YesorNo.equals("Y")) {
						System.out.print("더 입력하고 싶은 개수:");
						int HPCenter3 = hpc.nextInt();
							for (int y = 0; y < HPCenter3; y++) {
								System.out.print((HPCenter + HPCenter2 + y + 1) + "번째 문자열: ");
								
								hpccontain[K] += hpc.next();
					
					
				}
				System.out.print("더 값을 입력하시겠습니까?(Y/N) :");
				String YesorNo3 = hpc.next();
				if (YesorNo3.equals("N")) {
					
					System.out.print(hpccontain[K]);
					break;
				}
					
				}
				}
				
				}
				
				
				
				}

}


			


			


				






		
			


			
				
			
			
			


