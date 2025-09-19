package java_variable_Practice_25_09_11_;

public class question7 {

	public static void main(String[] args) {
		int Korean= 95; // int kor= 95, eng= 87, math= 90;
		int English= 87;
		int Math= 90;
		int sum = Korean + English + Math;
		float average = (sum / 3);
		// double avg = sum / 3.0 (int로 나누면 몫만 출력 됨);
		
		System.out.printf("국어: %d, 영어: %d, 수학: %d", Korean, English, Math);
		System.out.printf("총점: %d, 평균: %f", sum, average);
		// System.out.printf("총점: %d, 평균: %.2f\n", sum, avg);

	}

}
