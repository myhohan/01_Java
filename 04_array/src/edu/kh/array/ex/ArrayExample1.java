package edu.kh.array.ex;
import java.util.Scanner;
public class ArrayExample1 {

		/* 
		 * 배열(Array)
		 * 
		 * - 같은 자료형의 변수를 하나의 묶음으로 다루는 것
		 * - 묶여진 변수들은 하나의 배열명
		 * 	 구분은 index를 이용함 (index는 0부터 시작하는 정수)
		 * 
		 */
	
	public void ex1() {
		// 변수 vs 배열
		
		// 변수 선언
		
		// stack 영역에 int 자료형을 저장할 수 있는
		// 공간 4byte를 할당하고 그 공간에 num이라는 이름을 부여
		
		// 변수 대입
		
		// 생성된 num이라는 변수공간에 10이라는 정수값 대입
		
		// 변수 사용
		
		
		
		int[] arr;
		// int arr[];
		// stack 영역에 int[] 자료형 공간을 4byte 할당하고
		// 그 공간에 arr 이라는 이름을 부여
		// ** 해당 변수는 참조형으로 주소값만을 저장할 수 있다
		
		// 배열 할당
		arr = new int[3];
		// new : "new 연산자" 라고하며
		// 		 Heap 메모리 영역에 새로운 공간(배열, 객체)을 할당
		
		//int[3] : int 자료형 변수 3개를 하나의 묶음으로 나타내는 배열
		
		// new int[3] : Heap 영역에 int 형 변수 3칸짜리 int[]을 생성(할당)
		System.out.println("arr :" + arr); // 주소값 출력
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		// -> Heap 영역에 생성된 공간은 절대 비어있을 수 없다
		// -> JVM 기본값이 들어가져 있다
		// boolean : false
		// 나머지 : 0
		// 참조형 : null
		
		// 배열 요소 값 대입
		arr[0] = 10;
		arr[1] = 50;
		arr[2] = 100; // 실행 전 컴파일 에러 // 런타임 에러
		// arr[3] = 500; // 런타임 에러 발생!
		// 배열 범위 벗어나 예외 발생
		
		// -------------------------
		
		// 배열 선언
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		// [10, 50, 100] 출력하고 싶을 때
		// 실제로 배열이 가진 모든 요소의 값을 알고 싶을 때
		// Arrays.toString(배열명); -> String 형
		// Arrays.toString(arr); // "[10, 50, 100]"
		System.out.println( Arrays.toString());
		
		
		
	}
	
	public void ex2() {
		// 배열 선언 및 할당
		int[] arr = new int[4];
		// arr[0~3] 전부 JVM 에 의해 0으로 초기화 되어있는 상태
		
		arr[0] = 100;
		arr[1] = 200;
		arr[2] = 300;
		arr[3] = 400;
		// arr[4] = 500;
		// java.lang.ArrayIndexOutOfBoundsException
		// Index 4 out of bounds for length 4
		// 배열의 인덱스 범위를 벗어남 :
		// 길이를 4칸짜리로 만든 배열인데, 없는 인덱스번호인 4에 접근
		
		// 배열과 for문
		// 배열의 길이 (몇 칸 인가) : 배열명.length
		System.out.println("배열의 길이 : " + arr.length);
		
		for(int i = 0; i < arr.length ; i++) {
		 // i -> 0 1 2 3
			System.out.printf("arr[%d]에 저장된 값 : %d\n", i, arr[i]);
			
			// arr[0]에 저장된값 : 100
			// arr[1]에 저장된값 : 200
			// .. 
			arr[i] = i * 100; //for 을 이용한 초기화 방법
			
			// for을 이용한 배열 요소 출력
			System.out.printf("arr[%d]에 저장된 값: %d\n",
							i, arr[i]);
			
			
		}
		
	}
	
	// 선언과 동시에 초기화
	//int[] arr2 = {1, 2, 3, 4, 5};
	// stack 영역에 int[] 자료형 공간을 4byte 할당하고
	// 그 공간에 arr2 라는 이름 부여
	// Heap 메모리 영역에 int 5칸짜리 배열을 생성하고
	// 0번 인덱스부터 각 요소에 1~5까지 정수값을 대입함
	// int[] 주소값을 arr2 참조변수가 참조함
	
	//System.out.println( Arrays.toString(arr2));
	
	
	public void ex3() {
		// 5명의 키(cm)를 입력받고 평균 구하기
		
		// 1번 키 입력 : 170.5
		// 2번 키 입력 : 163.7
		// ...
		// 5번 키 입력 : 167.2
		// 평균 : 177.02cm
		
		
		Scanner sc = new Scanner(System.in);
		
		double[] height = new double[5];
		double sum = 0; // 합계 누적할 용도
		// 배열의 각 요소에 값 대입하는 용도의 반복문
		for(int i = 0; i < height.length; i++) {
			// 0 1 2 3 4
			System.out.print((i+1) + "번 키 입력: ");
			height[i] = sc.nextDouble();
			// height[0] = 170.2;
			// height[1] = 163.2;
			// height[2] = 158.3;
			// height[3] = 180.2;
			// height[4] = 140.8;
			sum += height[i];
			// sum = sum + height[i]
			//				170.2;
			//				163.2
			// ...
		}
		
		System.out.printf("\n평균 : %2f cm",
							sum / height.length);
	}



		
		
		public void ex4() {
			// 입력 받은 인원 수 만큼의 점수를 입력받아 배열에 저장
			// 입력이 완료되면 점수의 합계와 평균을 출력해보기
			
			// ex)
			// 입력받을 인원 수 :
			// 1번 점수 입력 : 100
			// 2번 점수 입력 : 80
			// 3번 점수 입력 : 50
			// 4번 점수 입력 : 60
			
			// 합계 : 290
			// 평균 :72.5
			
			
			Scanner local = new Scanner(System.in);
			
			System.out.println("인원 수를 입력하세요");
			int PersonCount = local.nextInt();
			
			int[] arr = new int[PersonCount];
			
			int sum = 0;
			int average = 0;
			
			
			
			for (int i = 0; i < PersonCount ; i++) {
				System.out.println((i+1) +"번 점수 입력 : ");
				arr[i] = local.nextInt();
				sum += arr[i];
				 
			}
			average = sum / PersonCount;
			System.out.print(sum);
			System.out.print(average);
		
		
	}
	
		
	
	
	public void ex5() {
		// 점심 메뉴 뽑기 프로그램
		String[] arr = {"김밥", "서브웨이", "햄버거",
						"백반", "국밥", "짜장면"};
			System.out.println("오늘 점심 메뉴 : " + 
						arr[ (int)(Math.random() * 6)]);
	// Math.random() : 0.0 ~ 1.0
			// 0.0 <= x < 1.0
			// 0.0 <= x < 6.0
			// 0 <= x < 6
			// 0 1 2 3 4 5
		
		
		
		
		
	}
	
	public void ex6() {
		// 배열을 이용한 검색
		
		// 입력받은 정수가 배열에 있는지 확인
		// 만약 있다면 몇번 인덱스에 존재하는지 출력
		
		// ex)
		// 정수 입력 : 200
		// 1번째 인덱스에 존재
		
		// 정수 입력 : 5
		// 존재하지 않음
		int[] arr = {100, 200, 300, 400, 500, 
				600, 700, 800, 900, 1000};
		
		int CheckVariable = 0;
		
		Scanner ArrayScanner = new Scanner(System.in);
		
		System.out.println("정수 입력 : ");
		int IndexInArray = ArrayScanner.nextInt();
		
		for (int i = 0 ; i < arr.length ; i++) {
			CheckVariable = (i+1) * 100;
			if (CheckVariable == IndexInArray) {
				System.out.print((i+1) + "번째 인덱스에 존재");
				
			}
			else {
				System.out.print("존재하지 않음");
			}
		}
		
		
	}
		
	}

	
	

