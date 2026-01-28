package com.sa.cls;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ClsMainB {

	public static void main(String[] args) {
			Map<Integer, String> map=new HashMap<Integer, String>();
			Integer[] arr= {1111,222,333,444,5554};
			String[] arr2= {"Physics","Nuclear pHysics","Nano Physics","Astro Physics","Bio Physics"};
			for(int i=0;i<arr.length;i++) {
				map.put(arr[i], arr2[i]);
			}
//			System.out.println(map);
			Iterator<Integer> itr=map.keySet().iterator();;
			while(itr.hasNext()) {
				var key=itr.next();
				map.put(2222222, "King");
				System.out.println(key+" "+map.get(key));
			}
	}

}
