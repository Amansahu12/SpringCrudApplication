package com.aman.SpringCrudApp.Schedular;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SchedularEx {
	
	int i = 0;
	
	@Scheduled(fixedRate = 2000)
	public void runner() {
		System.out.println("Number : "+ System.currentTimeMillis());
	}

	public int getRes() {
		int res = i++;
		return res;
	}
}
