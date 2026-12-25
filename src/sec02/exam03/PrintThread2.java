package sec02.exam03;

public class PrintThread2 extends Thread {
	public void run() {
		while(true) {
				System.out.println("실행 중");
				if (Thread.interrupted()) {
					break;
				}
			}
		
		System.out.println("자원정리");
		System.out.println("실행종료");
	
	}
}
