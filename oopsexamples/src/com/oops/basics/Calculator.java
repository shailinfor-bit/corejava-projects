package com.oops.basics;

public class Calculator {
	
	 void sum(int...numbers ) {
			int sum=0;
			
			for (int i : numbers) {
				sum+=i;
			}
			System.out.println("The sum is:"+sum);
			}

}
