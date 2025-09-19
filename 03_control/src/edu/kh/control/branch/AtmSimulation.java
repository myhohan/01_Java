package edu.kh.control.branch;

	import java.util.Scanner;

	public class AtmSimulation {

	Scanner sc = new Scanner(System.in);
	public void ATM() {
		int money = 10000;
		int iterator = 1;
	
do {
	System.out.println("메뉴를 설정하세요");
	System.out.println("1. 입금하기");
	System.out.println("2. 출금하기");
	System.out.println("3. 잔액조회");
	System.out.println("4. 종료");
	
	int menu = sc.nextInt();
		if (menu == 4) {
			System.out.print("종료되었습니다.");
			break;
		}
		else if (menu > 4 && 1 < menu){
			System.out.print("잘못된 입력입니다. 1~4번 중에서 선택하세요.");
		} 
	
		
	switch (menu) {
		case 1:
			
			System.out.println("입금할 금액을 입력하세요 : ");
			int inputMoney = sc.nextInt();
			

			
			int newMoney = money + inputMoney;
			money = newMoney;
			System.out.println(money);
			break;
		case 2:
			
			System.out.println("출금할 금액을 입력하세요");
			int withDraw = sc.nextInt();
			
			if(money > 0) {
				
		
			money = money - withDraw ;
			System.out.printf("출금완료! 잔액은 %d입니다.", money);
			} else if(money - withDraw < 0) {
				System.out.print("잔액이 부족합니다");
				
				
			}
			break;
			
		case 3:
			
			System.out.printf("잔액은 %d원입니다.", money);
			break;
	
	}
		
		
	
	

	
	
	
} while (iterator == 1);
	}
	}

