package lecture1.la.algolism;

import java.util.Scanner;

public class stars {
	public static void main(String[] args) {
		while(true) {
			Scanner scan = new Scanner(System.in);
			System.out.print("1-5の整数を入力してください：");
			int number = scan.nextInt();
			if(1<=number&&number<=5) {
				star(number);
			}else {
				System.out.println("1-5の範囲内で入力してください");
				System.out.println("");
			}
		}
	}

	static void star(int number) {
		for (int i = 0; i < number; i++) {
			System.out.print("★");
		}
		if(number<=4) {
			for (int i = 0; i < 5-number; i++) {
				System.out.print("☆");
			}
		}
		System.out.println("");
	}
}
