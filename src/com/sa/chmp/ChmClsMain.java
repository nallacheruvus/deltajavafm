package com.sa.chmp;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class ChmClsMain {

	public static void main(String[] args) {
		Integer[] arr= {1111,222,333,444,5554};
		String[] arr2= {"Physics","Nuclear Physics","Nano Physics","Astro Physics","Bio Physics"};
		ConcurrentHashMap<Integer, String> chm=new ConcurrentHashMap<Integer, String>();
		for (int i = 0; i < arr2.length; i++) {
			chm.put(arr[i], arr2[i]);
		}
//		for(Entry<Integer, String> m:chm.entrySet()) {
//			chm.put(22222222, "Satish");
//			System.out.println(m.getKey()+" "+m.getValue());
//		}
		Iterator<Integer> itr=chm.keySet().iterator();
//		while(itr.hasNext()) {
//			var key=itr.next();
//			chm.put(2222, "King");
//			System.out.println(key+" "+chm.get(key));
//		}
		
		itr.forEachRemaining(n->{
			var key=n;
			chm.put(2222, "King");
			System.out.println(key+" "+chm.get(key));
		});
		
	}

}
