package edu.kh.variable2;

public class PrintExample {
public static void main(String[] args) {
	// System.out.println(); : 한 줄 출력용 메서드(출력 후 줄바꿈)
	System.out.println("테스트1");
	System.out.println("테스트2");
	
	// System.out.print() : 단순 출력용 메서드( 출력 후 줄바꿈 X)
	System.out.print("테스트3");
	System.out.println(); // 내용 없는 println() : 단순 줄바꿈
	System.out.print("테스트4");
	
	System.out.println();
	
	// 10 + 5 = 15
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
	
	
	iNum1 + iNum1 * iNum2 / (iNum1/iNum2) = 35
			
	System.out.println("%d + %d * %d / (%d = 35", iNum1, iNum1, iNum2, iNum1, iNum2));
	
	
	
	}
}
