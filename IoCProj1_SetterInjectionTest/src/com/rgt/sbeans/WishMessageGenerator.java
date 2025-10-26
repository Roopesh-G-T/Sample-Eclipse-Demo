package com.rgt.sbeans;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wmg")
public class WishMessageGenerator {
	private LocalDateTime dateTime;

	public WishMessageGenerator() {
		System.out.println("WishMessageGenerator.WishMessageGenerator()");
	}

	
	  @Autowired public void setDateTime(LocalDateTime dateTime) {
	  System.out.println("WishMessageGenerator.setDateTime()"); this.dateTime =
	  dateTime; }
	 
	public String generateWishMessage(String user) {
		System.out.println("WishMessageGenerator.generateWishMessage()");
		System.out.println("Adding this to reflect in GIT");

		int hour = dateTime.getHour();
		if (hour < 12) {
			return "Good Morning! " + user;
		} else if (hour > 12 && hour < 16) {
			return "Good Afternoon! " + user;
		} else if (hour > 16 && hour < 20) {
			return "Good Afternoon! " + user;
		} else {
			return "Good Night! " + user;
		}
	}

}
