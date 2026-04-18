package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class DeloiteInterviewQuestion {

	public static void main(String[] args) {

		// 10 num , multiple of 3 , sum of all
		//Given Integer Array sum of min , max -> 6+1=7
		List<Integer> numbrs = Arrays.asList(2,5,2,3,1,4,4,6,3,2);
		Integer finlReslt =0;
		Integer result =null;
		for (Integer integer : numbrs) {
			result=integer*3;
			
			finlReslt+=result;
		}
		System.out.println(finlReslt);
		
		Set<Integer> set = new TreeSet<>();
		
		
		Integer min =null;
		Integer max=null;
		for (Integer integer : numbrs) {
			
			set.add(integer);
			
			
			if (max == null || max > integer) {
				max = integer;
			} else if (min == null || min > integer) {
				min = integer;
			}
		}
		System.out.println("sum of min and max :" +max+min);
		
	}

}
