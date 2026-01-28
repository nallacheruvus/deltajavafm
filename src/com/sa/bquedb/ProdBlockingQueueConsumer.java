package com.sa.bquedb;

import java.util.concurrent.BlockingQueue;

import co.sa.inte.DbUtilCls;
import co.sa.inte.Products;

public class ProdBlockingQueueConsumer implements Runnable {
	protected BlockingQueue<Products> bQueue;
	DbUtilCls ut = new DbUtilCls();
	public ProdBlockingQueueConsumer(BlockingQueue<Products> b) {
		this.bQueue = b;
	}

	@Override
	public void run() {
			int a=20;
			for(int i=0;i<a;i++) {
				try {
					System.out.println(bQueue.take());
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.exit(-1);
	}

}
