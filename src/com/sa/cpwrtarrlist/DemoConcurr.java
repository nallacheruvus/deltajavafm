package com.sa.cpwrtarrlist;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class DemoConcurr extends Thread {
		static CopyOnWriteArrayList<String> colist=new CopyOnWriteArrayList<String>();//Thread safe
		
		@Override
		public void run() {
			colist.add("Surendar");
		}
		
		public static void main(String[] args) throws InterruptedException {
			String[] arr2= {"Physics","Nuclear Physics","Nano Physics","Astro Physics","Bio Physics"};
			for(String j:arr2) {
				colist.add(j);
			}
			DemoConcurr c=new DemoConcurr();
			c.start();
			Thread.sleep(5000);
			Iterator itr=colist.iterator();
			while(itr.hasNext()) {
				String k=(String)itr.next();
				System.out.println(k);
			}
		}
}
