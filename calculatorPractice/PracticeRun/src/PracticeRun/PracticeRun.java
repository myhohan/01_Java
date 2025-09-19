package PracticeRun;
import java.util.Scanner;
public class PracticeRun {
	

		public void practice1 (){
			System.out.println("가격을 입력 하세요:");
			Scanner sales = new Scanner(System.in);
			int Price = sales.nextInt();
			System.out.println("멤버십 있으세요?");
			String Member = sales.next();
			
			int PriceA = Price - 1000;
			int PriceB = Price - 500;
			int member = true ? PriceA : PriceB; 
			

			
			
			System.out.printf("할인을 포함은 최종금액:", PriceA);
			System.out.printf("할인을 포함한 최종금액:", PriceB);
			
			
			
			
			
			
		}

	}
}
