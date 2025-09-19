package OperatorPractice;
import java.util.Scanner;
public class OperatorPractice3 {
				// int num = 10; (전역변수 -> 아래 클래스에서 활용가능함)
				// Scanner sales = new Scanner(System.in); (전역에 만들어 놓기)
	
	
	public void practice1 (){
		System.out.println("가격을 입력 하세요:");
		int Price = sales.nextInt();
		System.out.println("멤버십 있으세요? (있으면 true / 없으면 false)");
		String isMember = sales.nextBoolean();
		// true "true" / "false" (불리언 데이터가 아님)
		
		double discount = isMember ? price * 0.10 : price * 0.05;
		// 자바에서는 문자열끼리 비교 == 사용 X
		// -> equals() 비교
		double totalPrice = price - discount;
		
		
		System.out.println("할인율:" + discount);
		System.out.println("할인을 포함한 최종 금액 :" + totalPrice + "원");
		
		
		
		
		
		
		
	}
	
	public void practice2() {
		
		 System.out.print("출금할 금액 입력 :");
		 int amount = sc.nextInt();
		 
		 int fiftyTh= amount / 50000; // 5만원짜리 지폐 개수
		 
		 amount %= 50000; // 복합대입연산자
		 // amount = amount % 50000; 
		 // 5만원짜리 지폐를 거르고 난 뒤 나머지 금액
		 // 나머지값을 amount변수에 재대입해야 아래 다음 지폐에서 재사용 할 수 있음.
		 
		 int tenTh = amount / 10000; // 1만짜리 지폐 개수
		 amount %= 10000;
		 
		 int fiveTh= amount / 5000; // 5천원짜리 지폐 갯수
		 amount %= 5000;
		 
		 int oneTh = amount / 1000; // 1천원짜리 지폐 갯수
		 System.out.println("50000원 :" + fiftyTh);
		 System.out.println("10000원 :" + tenTh);
		 System.out.println("5000원 :" + fiveTh);
		 System.out.println("1000원" + oneTh);
		 
		 
		 
		 
		 
		 
	}
	
	
	public static void main (String[] args) {
		System.out.println("첫 번째 수 :");
		int num1 = sc.nextInt();
		
		System.out.print("두 번째 수 :");
		int num2 = sc.nextInt();
		
		// 첫번째 수가 두번째 수의 배수인지
		// == 첫번째 수가 두번째 수로 나누어 떨어진다
		// == 첫번째를 두번째로 나누었을때 나머지가 0이다
		String result = num1 % num2 == 0 ? "배수입니다" : "배수가 아닙니다";
		
		System.out.println(result);
		
		
	}
}