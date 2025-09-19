package edu.kh.control.branch;
import java.util.Scanner;


public class RSPgame {
	// 가위바위보 게임
			// 몇 판할지 입력받음
			// 입력받은 판 수 만큼 반복
			
			// 컴퓨터 : Math.random() : 0.0 ~ 1.0 사이 난수
			// 1 ~ 3 사이 난수 생성
			// 1이면 가위, 2이면 바위, 3이면 보 지정
			// 컴퓨터와 플레이어 가위바위보 판별
			// 플레이어 승! / 졌습니다 ㅠㅠ / 비겼습니다
			// 매판마다 - 현재기록 : 2승 1무 0패 출력
	Scanner rsp = new Scanner(System.in);
	public void RSP () {
	
	
	
	
	int win = 0;
	int draw = 0;
	int lose = 0;
	
	String PlayerSelectionNull = null;
	String ComputerSelectionNull = null;
	
	int RandomNum = (int)(Math.random() * 3 + 1);
	String PlayerSelection = rsp.next();
	
	
	System.out.println("몇 판을 플레이할까요?");
	int HowManygames = rsp.nextInt();
	
	
	
	
	for (int i=1 ; i <= HowManygames ; i++) {
	
	
		if (PlayerSelection.equals("가위")) {
			PlayerSelectionNull = PlayerSelection;
			System.out.printf("플레이어는 %s를 선택했습니다", PlayerSelection);
	}
		else if (PlayerSelection.equals("바위")) {
			PlayerSelectionNull = PlayerSelection;
			System.out.printf("플레이어는 %s를 선택했습니다", PlayerSelection);
	}
		else if (PlayerSelection.equals("보")) {
			PlayerSelectionNull = PlayerSelection;
			System.out.printf("플레이어는 %s를 선택했습니다", PlayerSelection);
			
	
	}
		
		if (RandomNum == 1) {
			ComputerSelectionNull = "가위";
			System.out.printf("컴퓨터는 [%s]를 선택했습니다", ComputerSelectionNull);
		}
		else if (RandomNum == 2) {
			ComputerSelectionNull = "바위";
			System.out.printf("컴퓨터는 [%s]를 선택했습니다", ComputerSelectionNull);
			
		}
		else if (RandomNum == 3) {
			ComputerSelectionNull = "보";
			System.out.printf("컴퓨터는 [%s]를 선택했습니다", ComputerSelectionNull);
		}
		
		if (PlayerSelectionNull.equals(ComputerSelectionNull)) {
			System.out.print("비겼습니다.");
			draw++;
		}
		else if (ComputerSelectionNull == "보" && PlayerSelection == "가위") {
					System.out.print("이겼습니다.");
					win++;
		}
		else if (ComputerSelectionNull == "바위" && PlayerSelection == "보") {
			System.out.print("이겼습니다.");
			win++;
}
		else if (ComputerSelectionNull == "가위" && PlayerSelection == "바위") {
	System.out.print("이겼습니다.");
	win++;
}
		
		
		else {
		System.out.print("졌습니다");
		lose++;
			} // else 문 끝
					
				
			
			
	} // if 문 끝
	
	System.out.printf("win : %s, draw : %s, lose : %s", win, draw, lose );
} // for 문 끝
	
	
	
}

