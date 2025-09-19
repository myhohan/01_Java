package practice;
import java.util.Scanner;
public class ConditionPractice {
	
	// 필드
	
	// ctrl + shift + f : 코드 자동 정렬
	Scanner Number = new Scanner(System.in);
	public void practice1 () {
		// 키보드로 입력 받은 정수가 양수이면서 짝수일 때만 
		//"짝수입니다."를 출력하고 짝수가 아니면 "홀수입니다."를
		//출력하세요. 양수가 아니면 "양수만 입력해주세요.를 출력하세요.
		
		System.out.println("숫자를 한 개 입력하세요 :");
		
		int Receptor = Number.nextInt();
		
		if (Receptor % 2 == 0) {
			System.out.println("짝수입니다.");
			
		}
		else if (Receptor % 2 == 1) {
			System.out.println("홀수입니다.");
			
		}
		else {
			System.out.println("양수만 입력해주세요.");
		}
		
	}
	
	public void practice2() {
	// 국어, 영어 수학 세 과목의 점수를 키보드로 입력
	// 합계와 평균
	// 합계와 평균을 이용하여 합격/ 불합격 처리
	// 합격 조건: 세 과목의 점수가 각각 40점 이상 평균이 60점 이상일 경우
	// 합격 : 과목 별 점수, 합계, 평균, "축하합니다, 합격입니다!" 출력
	// 불합격: "불합격입니다." 출력
	System.out.println("국어, 영어, 수학 점수를 입력하세요 :");
	
	int KoreanGrade = Number.nextInt();
	int EnglishGrade = Number.nextInt();
	int MathGrade = Number.nextInt();
	
	int Sum = KoreanGrade + EnglishGrade + MathGrade;
	int Average = (Sum / 3);
	// double Average = (Sum / 3.0);
	
	if (KoreanGrade >= 40 && EnglishGrade >= 40 && MathGrade >= 40) {
		if (Average >= 60) {
			System.out.printf("국어 : %d, 영어: %d, 수학: %d, 합계: %d, 평균: %d,  "
					+ "축하합니다, 합격입니다.", KoreanGrade, EnglishGrade, MathGrade, Sum, Average);
		}
		else {
			System.out.print("불합격입니다.");
		}
	}
	}
	
	// System.out.printf("평균 : %.1f\n", Average);
	
	
	public void practice3() {
	// 1~12사이의 수를 입력받아 해당 달의 일수를 출력하세요(2월 윤달제외)
	int MonthCount = Number.nextInt();
	
	
	switch (MonthCount) {
	case 1, 3, 5, 7, 8, 10, 12 :
		System.out.printf("%d월은 31일까지 있습니다.", MonthCount);
		break;
		
	case 4, 6, 9, 11 :
		System.out.printf("%d월은 30일까지 있습니다.", MonthCount);
		break;
		
	case 2 : System.out.printf("%d월은 28일까지 있습니다.", MonthCount);
		break;
		
	default:
		System.out.printf("%d월은 잘못 입력된 달입니다.", MonthCount);
	}	
	}
	
	public void practice4() {
		// 키, 몸무게를 double로 입력 받고 BMI 지수를 계산하여
		// 계산 결과에 따라 저체중/정상체중/과체중/비만을 출력하세요
		// BMI = 몸무게 / (키(m) * 키(m))
		// BMI가 18.5미만일 경우 저체중 / 18.5이상 23미만일 경우 정상체중
		// BMI가 23이상 25미만일 경우 과체중 / 25이상 30미만일 경우 비만
		// BMI가 30이상일 경우 고도 비만 
		
		double Height = Number.nextDouble();
		double Weight = Number.nextDouble();
		double BMI = Weight / (Height * Height);
		
		
		if (BMI < 18.5)  {
			System.out.print("저체중");
		}
		else if  (BMI > 18.5 && BMI <23)  {
			System.out.print("정상체중");
			
		}
		else if (BMI > 23 && BMI < 25) {
			System.out.print("과체중");
		}
		else if (BMI > 25 && BMI < 30)  {
			System.out.print("비만");
		}
		else if (BMI > 30 )  {
			System.out.print("고도 비만"); 
		}
		
		// ctrl + 			방향키 		(복사)
		// alt + 		방향키 				(이동)
		}

	public void practice5() {
		// 중간고사, 기말고사, 과제점수, 출석횟수 입력
		// Pass 또는 Fail을 출력
		// 평가 비율은 중간고사 20% 기말고사 30% 과제 30% 출석 20%
		// 출석 횟수는 총 강의 횟수 20회 중에서 출석한 날만 따진 값
		// 70점 이상일 경우 Pass, 70점 미만이거나 전체 강의에 30% 이상 결석 시 Fail 출력
		
		int MidTerm = Number.nextInt();
		int Final = Number.nextInt();
		int HWgrade = Number.nextInt();
		int RealAttendance = Number.nextInt();
		
		int Attendance = RealAttendance * 5;
		double Score = MidTerm * 0.2 + Final * 0.3 + HWgrade * 0.3 + Attendance * 0.2;
	
		
		if (Score >= 70) {
			System.out.print("Pass");
		}
		else if (Score < 70 || RealAttendance <= 14) {
			System.out.print("Fail");
			}
			
			
		
		
		
	

	}
	

}
