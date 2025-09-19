package OperatorPractice;
import java.util.Scanner;
public class OperatorPractice3 {

	public void practice1 (){
		System.out.println("가격을 입력 하세요:");
		Scanner sales = new Scanner(System.in);
		int Price = sales.nextInt();
		System.out.println("멤버십 있으세요?");
		String Member = sales.next();
		String member = Member;
		int PriceA = Price - 1000;
		int PriceB = Price - 500;
		 Member = (member ? PriceA : PriceB); 
		

		
		
		System.out.println("할인을 포함은 최종금액:", PriceA);
		System.out.println("할인을 포함한 최종금액:", PriceB);
