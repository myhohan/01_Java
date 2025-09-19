package practice;
import java.util.Scanner;
public class OperatorPractice {
		// ctrl + shift + o 자동 임포트
		public void practice1() {
		Scanner hc = new Scanner(System.in);
		System.out.println("인원 수:");
		int Pip = hc.nextInt();
		
		
		
		
		System.out.println("사탕 개수:");
		int Candy = hc.nextInt();
		
		
		
		
		int CandyPerCapita = Candy / Pip;
		
		System.out.printf("1인당 사탕 개수: %d", CandyPerCapita);
		
		int RemainingCandy = Candy % Pip;
		
		System.out.printf("남는 사탕 개수: %d", RemainingCandy);
		
		}
		
		public void practice2() {
			
			Scanner fc = new Scanner(System.in);
			System.out.println("이름 :");
			String PersonName = fc.next();
			System.out.println("학년 :");
			int ClassLevel = fc.nextInt();
			System.out.println("반 :");
			int ClassNumber = fc.nextInt(); 
			System.out.println("번호 :");
			int StudentNumber = fc.nextInt();
			System.out.println("성별 :");
			String Gender = fc.next();
			System.out.println("성적 :");
			String Grade = fc.next();
			
			System.out.printf("%d학년 %d반 %d번 %s %s 학생의 성적은 %s이다.", ClassLevel, ClassNumber, StudentNumber, PersonName, Gender, Grade);
			
			
		}
		
		public void practice3() {
			Scanner rc = new Scanner(System.in);
			System.out.println("국어 : ");
			int Korean = rc.nextInt();
			System.out.println("영어: ");
			int English = rc.nextInt();
			System.out.println("수학: ");
			int Math = rc.nextInt();
			
			int Sum = Korean + English + Math;
			double Average = Sum / 3.0;
			
			System.out.println("합계:" + Sum);
			System.out.println("평균:" + Average);
			// System.out.printf("평균 : %.f", Average);
			// 각 과목이 40점 이상이고,
			// 평균 60점 이상이어야 합격
			// 그 외 불합격 출력
			
			boolean result = (kor >= 40) && (eng >= 40) && (math >= 40) && (avg >= 60);
			
			// System.out.println( result ? "합격" : "불합격");
			
			
		}
	

		
}


	

