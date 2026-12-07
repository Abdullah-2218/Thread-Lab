import java.util.LinkedList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import java.util.Random;

public class CarQueue {
	
	private BlockingQueue<Integer> queue = new LinkedBlockingQueue<>();
	 private Random rand = new Random();
	 
	 public CarQueue() {
		 for (int i=0; i< 6; i++) {
			 queue.add(rand.nextInt(4));
		 }
	 }
	 
	 public void addToQueue() {
		 
		 class QueueRunnable implements Runnable{
			 public void run() {
				 try {
					 while(true) {
						 queue.add(rand.nextInt(4));
						 Thread.sleep(500);
					 }
				 }catch(InterruptedException e) {
					 Thread.currentThread().interrupt();
					 
				 }
			 }
		 }
		 
		 Runnable r = new QueueRunnable();
		 Thread t = new Thread(r);
		 t.setDaemon(true);
		 t.start();
		 
	 }
	 
	 public Integer deleteQueue() throws InterruptedException{
		 return queue.take();
		 
	 }

}
