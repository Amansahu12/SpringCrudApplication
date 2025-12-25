package com.aman.SpringCrudApp.Schedular;

import org.springframework.scheduling.annotation.Scheduled;

public class SchelularCron {

	int i = 0;
	
	
	@Scheduled(cron = "0 */05 11 23 12 *")
	public void runner() {
		System.out.println("hello aman");
		System.out.println("Number  :" +System.nanoTime());

		
	}
//	public int getRes() {
//		int res = i++;
//		return res;
//	}
	
	
}
