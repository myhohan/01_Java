package practice;
import java.util.Scanner;
public class OperatorPractice2 {

	public static void main(String[] args) {
		System.out.println("당신의 나이는? :");
		Scanner ic = new Scanner(System.in);
		int Age = ic.nextInt();
		String Adult = (Age > 20 ? "저는 성인입니다" : "저는 미성년입니다");
		System.out.println(Adult);
		
		System.out.println("청소년 입니까? ");
		String Juvenile = (19 >= Age && 13 <= Age ? "true" : "false");
		System.out.println(Juvenile);
		
		System.out.println("노인이거나 어린이입니까?");
		String ElderlyInfant = (Age <= 65 && Age >= 12 ? "false" : "true");
		System.out.println(ElderlyInfant);
		
		
		
		

	}

}
