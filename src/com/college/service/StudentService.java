package com.college.service;
public class StudentService {
	public double calculateDiscountedFee(double fee, String department)
	{
		if(department.equals("IT") || department.equals("it") || department.equals("It"))
		{
			return fee-=fee*0.10;
		}
		return fee;
	}
}
