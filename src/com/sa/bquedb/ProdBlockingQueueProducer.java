package com.sa.bquedb;

import java.util.List;
import java.util.concurrent.BlockingQueue;

import co.sa.inte.DbUtilCls;
import co.sa.inte.Products;

public class ProdBlockingQueueProducer implements Runnable {

	DbUtilCls ut = new DbUtilCls();
	protected BlockingQueue<Products> bQueue;

	public ProdBlockingQueueProducer(BlockingQueue<Products> b) {
		this.bQueue = b;
	}

	@Override
	public void run() {
		List<Products> lsp = ut.retProds();
		lsp.stream().forEach(n -> {
			try {
				Thread.sleep(1000);
				bQueue.put(n);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		});
	}

}
