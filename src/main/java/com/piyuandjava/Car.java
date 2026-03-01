package com.piyuandjava;

public class Car {

	IEngine eng; // DI null petrol/Diseal
	
	
	
	
	public void setEng(IEngine eng) {
		this.eng = eng;
	}




	public void journey() {
		eng.start();
		System.out.println("Happy journey .... Thank you");
	}
}
