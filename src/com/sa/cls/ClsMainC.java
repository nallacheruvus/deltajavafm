package com.sa.cls;

import java.util.Arrays;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import co.sa.inte.DbUtilCls;
import co.sa.inte.Dish;

public class ClsMainC {

	private static DbUtilCls cls=new DbUtilCls();
	public static void main(String[] args) {
//		int[] arrb=IntStream.rangeClosed(1, 25).toArray();
//		for(int a:arrb) {
//			System.out.println(a);
//		}
		
		double avgCalRate=cls.retDishes().stream().mapToInt(Dish::calories).average().getAsDouble();
		System.out.println(avgCalRate);
		System.out.println("*".repeat(50));
		double avgCalRatea=cls.retDishes().stream().map(Dish::calories).reduce(0, (a,b)->a+b)/cls.retDishes().size();
		System.out.println(avgCalRatea);
		System.out.println(avgCalRatea);
	}
	private static void intStrAdv() {
		IntStream.range(1, 25).forEach(System.out::println);
		System.out.println("*".repeat(50));
		IntStream.rangeClosed(1, 25).forEach(System.out::println);
	}
	private static void intStrSamp() {
		IntStream inStr=cls.retDishes().stream().mapToInt(Dish::calories);
//		Stream<Integer> nStr=inStr.boxed();
//		nStr.forEach(System.out::println);
//		System.out.println(inStr.count());
		System.out.println(inStr.average().getAsDouble());
	}
	private static void dobStr() {
		Double[] arr3= {9.9656565,43.444444,54.555555,65.6666666,78.88888};
		DoubleStream dStr=Arrays.asList(arr3).stream().mapToDouble(n->n);
//		dStr.forEach(System.out::println);
		System.out.println("*".repeat(50));
		Stream<Double> dStra=dStr.boxed();
		dStra.forEachOrdered(System.out::println);
	}
	private static void methB() {
		Stream<Dish> calsb=cls.retDishes().stream();
		var sums=calsb.mapToInt(Dish::calories).sum();
		System.out.println(sums);
	}
	private static void methA() {
		int cals=cls.retDishes().stream().map(Dish::calories).reduce(0, Integer::sum);
		System.out.println(cals);
	}

}
