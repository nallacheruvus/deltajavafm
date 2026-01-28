package com.sa.bquedb;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

import co.sa.inte.Products;

public class MainClsProdQueueTester {

	public static void main(String[] args) {
		BlockingQueue<Products> bq = new ArrayBlockingQueue<Products>(10);
		ProdBlockingQueueProducer bp = new ProdBlockingQueueProducer(bq);
		ProdBlockingQueueConsumer bc = new ProdBlockingQueueConsumer(bq);
		new Thread(bp).start();
		new Thread(bc).start();
//		System.exit(-1);
		Thread.yield();
	}
}
