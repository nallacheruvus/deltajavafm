package co.sa.skplst;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

import co.sa.inte.Products;

public class ConcurrSkpLst {

	public static void main(String[] args) {
		ConcurrentNavigableMap csMap=new ConcurrentSkipListMap();
		Integer[] arr= {1111,222,333,444,5554};
		String[] arr2= {"Physics","Nuclear Physics","Nano Physics","Astro Physics","Bio Physics"};
		for(int i=0;i<arr.length;i++) {
			csMap.put(arr[i], arr2[i]);
		}
		System.out.println(csMap.ceilingEntry(1111));
		NavigableSet set=csMap.descendingKeySet();
		Iterator itr=set.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("*".repeat(50));
		itr.forEachRemaining(System.out::println);
		System.out.println(csMap.firstEntry());
		System.out.println(csMap.lastEntry());
		System.out.println(csMap.pollFirstEntry());
		System.out.println(csMap.firstEntry());
		System.out.println(csMap.pollLastEntry());
		System.out.println(csMap.lastEntry());
		for (int i = 0; i < 10000000; i++) {
			var p=new Products(i, "Candidate "+i, i+10.5f);
			System.out.println(p);
		}
	}

}
