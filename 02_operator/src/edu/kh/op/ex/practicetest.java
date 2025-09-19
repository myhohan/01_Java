package edu.kh.op.ex;

import java.util.Scanner;

public class practicetest {

		Scanner hc = new Scanner(System.in);
		System.out.print("숫자를 입력하세요");
	int intnum = hc.nextInt();
	
		// 조건식 ? true수행될값 : false수행될값
	String result = intnum >= 0 ? "양수 입니다." : "음수 입니다.";
	System.out.println(result);
	
	
	}
}
