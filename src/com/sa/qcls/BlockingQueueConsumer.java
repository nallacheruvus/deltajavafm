package com.sa.qcls;

import java.util.concurrent.BlockingQueue;

public class BlockingQueueConsumer implements Runnable {

	protected BlockingQueue<String> bcQueue;
	
	public BlockingQueueConsumer(BlockingQueue<String> q) {
			this.bcQueue=q;
	}
	
	@Override
	public void run() {
		try {
			System.out.println(bcQueue.take());
			System.out.println(bcQueue.take());
			System.out.println(bcQueue.take());
			System.out.println(bcQueue.take());
			System.out.println(bcQueue.take());
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
