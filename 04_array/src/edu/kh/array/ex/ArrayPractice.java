package edu.kh.array.ex;

import java.util.Scanner;
import java.util.Arrays;

public class ArrayPractice {
	
	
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
		
		
		
		Scanner ArrayScanner = new Scanner(System.in);
		
		System.out.println("정수 입력 : ");
		int IndexInArray = ArrayScanner.nextInt();
		// 찾음 여부를 표시하기 위한 (신호를 나타내기 위한)
		boolean flag = false; // 검사전에는 못찾았다고 가정
		for (int i = 0 ; i < arr.length ; i++) {
		
			
			 if (IndexInArray == arr[i]) {
				 System.out.print((i+1) + "번째 인덱스에 존재");
				 flag = true; // 일치하는 값을 찾았으므로 true로 변경
		}	
	
			
			}
		
		if(!flag) {
			System.out.println("존재하지 않음");
			
		}
		
		
	}
	
	public void ex7() {
		// 입력받은 값과 일치하는 값이 있으면 index 출력
		// 없으면 "존재하지 않음" 출력
		
		String[] arr = { "사과", "딸기", "바나나",
						"키위", "멜론", "아보카도"};
		// 과일 입력 : 아보카도
		// 5번 인덱스에 존재
		
		// 과일 입력 : 수박
		// 존재하지 않음
		
		
		Scanner Fruit = new Scanner(System.in);
		System.out.print("과일 입력:");
		String FruitName = Fruit.next();
		boolean flag = true;
		for (int i = 0 ; i < arr.length; i++) {
			
			if (FruitName.equals(arr[i])) {
				System.out.print(i +"번 인덱스에 존재");
				flag = false;
				
			}
		}
			if (flag) {
				System.out.print("존재하지 않음");
			}
			
			
		}
	
	public void PersonalPractice() {
		
		int[] Array = {1, 2, 3, 4, 5};
		
		System.out.println(Arrays.toString(Array));
		
		
	}
		
	
	public void ex8() {
		
		// ex)
		// 문자열 입력 : hello
		// [h,e,l,l,o]
		// 검색할 문자 입력 : l
		// 2개 있음 / 존재하지 않음
		
		// 1. 문자열을 입력받아 한 글자씩 잘라내어
		// 	  char 배열에 순서대로 저장
		// 2. 문자 하나를 입력받아 일치하는 문자가
		// 	  몇개 존재하는지 확인
		// 3. 단, 일치하는 문자가 없을 경우 "존재하지 않습니다"
		
		// 사용해야하는 기술, 기능
		// 1) 배열 검색
		// 2) 문자열의 길이 구하기 : String.length()
		// ex) "hello".length() -> 5
		// 3) String.charAt(index) : 문자열에서 특정 인덱스에
		// 위치한 문자 하나를 꺼내옴 
		// ex) "hello".charAt(1)
		// 		01234
		// 4) count (숫자세기)
		Scanner Sc = new Scanner(System.in);
		
		System.out.println("문자열 입력");
		String input = Sc.nextLine();
		// hello world -> [h,e,l,l,o, ,w,o,r,l,d]
		
		// 1. 입력받은 문자열을 한글자씩 잘라내어
		// char 배열에 순서대로 저장
		// 1-1) 입력받은 문자열 길이만큼의
		// char 배열 선언 및 할당하기
		char[] arr = new char[input.length()];
		
		 // 1-2) 입력한 문자열을 한글자씩 잘라내어
		 // 모든 요소에 순서대로 대입하기
		for(int i = 0; i < arr.length; i++) {
			arr[i]  = input.charAt(i);
			// arr[0] = 'h';
			// arr[1] = 'e';
			// arr[2] = 'l';
			// arr[3] = 'l';
			// arr[4] = 'o';
		}
		
		System.out.println( Arrays.toString(arr) );
			
		
		// 2. 문자 하나를 입력받아 일치하는
		// 문자가 char 배열에 몇 개 존재하는지 확인
		System.out.println("검색할 문자 입력 : ");
		char ch = Sc.next().charAt(0);
		// String.charAt(index) -> 문자형 ''
		// "e".charAt(0); -> 'e'
		// -> Scanner에는 char 형태를 입력받을 수 있는 메서드가 없다
		// 메서드가 없다
		// -> String으로 우선 입력받고, 입력받은 String에서
		// charAt(index) 메서드를 이용하여 해당 index번째 존재하는
		// 문자 하나를 떼어 char 자료형 형태로 반환함
		
		
		// arr이라는 배열에 입력한 문자가 몇 개 존재하는지 
		// 0번 index부터 마지막 index까지 순회하며 검색하기 위함
		int count = 0; // 같은 글자 개수를 세기 위한 변수
		
		for(int i = 0; i < arr.length; i++) {
			if(ch == arr[i]) {
				// char는 equals 아님 String만 equals
				count++;
				// arr[i] 값과 검색할 문자 ch가 같은경우
				// 카운트를 늘려라!
			}
				
			
		}
		
		// 결과 출력
		if(count > 0) { // 일치하는 값 있을때
			System.out.println(count + "개 있음");
		} else { // 일치하는 문자가 없는 경우
			// 3. 단, 일치하는 문자 없을 경우
			System.out.println("존재하지 않음");
		}
		
		//23일 시험
		
		
		
		
		
		
	}
}



