package com.Automation.Utils;

public class TimeUtil {

	public static void shortertWait() 
	{

		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void shortWait() {

		try {
			Thread.sleep(600);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void leastShortWait() {

		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void mediumWait() {

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void longwait() {
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void longwaitforCCCWordPreview() {
		try {
			Thread.sleep(20000); // 4.5 min
//			Thread.sleep(402000); // 6.7 min
//			Thread.sleep(390000); // 6.5 min
//			Thread.sleep(372000); // 6.2 min

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void waitforCCCWordPreviewAtEditing() {
		try {
			Thread.sleep(70000); // 1.6 min
//			Thread.sleep(402000); // 6.7 min
//			Thread.sleep(390000); // 6.5 min
//			Thread.sleep(372000); // 6.2 min

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
