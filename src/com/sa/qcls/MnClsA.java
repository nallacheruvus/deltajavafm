package com.sa.qcls;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class MnClsA {

	public static void main(String[] args) {
		BlockingQueue<String> bq=new ArrayBlockingQueue<String>(5);
		BlockingQueueProducer bp=new BlockingQueueProducer(bq);
		BlockingQueueConsumer bc=new BlockingQueueConsumer(bq);
		new Thread(bp).start();
		new Thread(bc).start();
	}

}
