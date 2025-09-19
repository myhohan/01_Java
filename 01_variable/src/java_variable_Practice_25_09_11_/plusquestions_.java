package java_variable_Practice_25_09_11_;

public class plusquestions_ {

	public static void main(String[] args) {
		//문제 1
		
		String name = "영숙";
		int age = 28;
		double height = 165.7;
		//문제 2 
		System.out.println("출연자 이름: " + name);
		System.out.println("나이:" + age + "세");
		System.out.println("키:" + height + "cm");
		//System.out.printf("출연자 이름: %s\n", name);
		//System.out.printf("나이: %d세\n", age2);
		//System.out.printf("키: %.1fcm\n", height);
		// 한 문장 통합해서 써도 됨
		// printf println
		
		//문제 3
		double age12 = age;
				
		System.out.printf("자동 형변환된 나이(double): %s", age12);
		//문제 4
		int height12 = 165;
		
		System.out.printf("강제 형변환된 키(int): %s", height12);
		//문제 5
		int score1=87;
		int score2=92;
		double average = (score1 + score2)/2 ;
		// double avgScore = (score1 + score2) / 2.0;
		System.out.println("영숙님의 매칭 점수 평균은 " + average + "점입니다!");
		//System.out.printf("영숙님의 매칭 점수 평균은 %.1f점입니다!"
		//					name, avgScore);
		
		
	}

}
