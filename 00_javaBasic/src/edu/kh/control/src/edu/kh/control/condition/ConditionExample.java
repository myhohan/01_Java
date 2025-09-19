package edu.kh.control.condition;

import java.util.Scanner;

public class ConditionExample {
 Scanner sc = new Scanner(System.in); // 필드
 
 // 메서드 ( +생성자)
 public void ex1() {
	 
	 // if 문
	 // 조건식이 true 일 때만 내부 코드 수행
	 
	 // 입력받은 정수가 양수인지 검사
	 // 양수라면 "양수입니다" 출력
	 System.out.print("정수 입력 :");
	 int input = sc.nextInt();
	 
	 if(input > 0) {
		 System.out.println("양수입니다");
		 
		 
	 }
 }
 
}
