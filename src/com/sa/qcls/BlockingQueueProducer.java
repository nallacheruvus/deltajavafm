package com.sa.qcls;

import java.util.concurrent.BlockingQueue;

public class BlockingQueueProducer implements Runnable {

	protected BlockingQueue<String> bQueue;
	
	public BlockingQueueProducer(BlockingQueue<String> bQueue) {
		this.bQueue = bQueue;
	}
	
	@Override
	public void run() {
		try {
			Thread.sleep(5000);
			bQueue.put("Varahamihira");
			Thread.sleep(4000);
			bQueue.put("Ramanujam");
			Thread.sleep(3000);
			bQueue.put("Bose");
			Thread.sleep(2000);
			bQueue.put("Aryabhatta");
			Thread.sleep(1000);
			bQueue.put("Raman");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
}
