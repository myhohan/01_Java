package edu.kh.variable;

public class test {

	public static void main(String[] args) {
		int iNum1 = 10;
		int iNum2 = 5;
		System.out.println(iNum1 + "+" + iNum2 + "=" + iNum1 + iNum2);
		
		System.out.printf("%d + %d = %d\n", iNum1, iNum2, iNum1 + iNum2);
		System.out.println("gdgd");
		
		// System.out.printf("패턴", 패턴자리에 각각 들어갈 값/변수 나열 
		/*
		 * %d : 정수형
		 * %f : 실수형
		 * %c : 문자, %s : 문자열
		 * %b : 논리형
		 * 
		 * 
		 * 
		 * */
		
		// 이스케이프 문자 (escape character) 
		// : 특별한 의미를 갖도록 하는 용도로 사용.
		// \n : 줄바꿈
		
		// 10 + 10 * 5 / 2 = 35
		// 위에 만든 iNum1 과 iNum2 변수 사용하여 출력
		
		
				
		System.out.printf("%d + %d * %d / 2 = %d\n", iNum1, iNum1, iNum2, iNum1 + iNum1 * iNum2 / 2));
		// 있다가 다시 해보기
		
		// 공간확보 패턴연습
		int iNum3 = 3;
		System.out.printf("%d\n", iNum3);
		System.out.printf("%5d\n", iNum3); // 5칸 공간 확보 후 오른쪽 정렬
		System.out.printf("%-5d\n", iNum3); // 5칸 공간 확보 후 왼쪽 정렬);
		
		// 소수점 자리 제어 (반올림 처리)
		System.out.printf("%f\n", 10 / 4.0); // 2.500000
		System.out.printf("%.2f\n", 10 / 4.0); // 2.5 (소수점 둘째자리까지)
		
		
		//   \
		System.out.println("\\");
		
		//    \o/
		System.out.println();
		
		// \t : tab (한공간씩 표현 X, 한번에 공간차지)
		System.out.println("a\tb\tc\td");
		
		
		// 유니코드 이스케이프
		System.out.println("\u0041");
		
		
		
		
		
		
		
		
		
	}

}
