package com.assignment;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
// Task3 


	public class Task3 {

	    // FIX: Use AtomicInteger because processedCount is updated by multiple
	    // threads concurrently. The ++ operator is not atomic and can cause
	    // lost updates, resulting in an incorrect final count.
	    private final AtomicInteger processedCount = new AtomicInteger(0);

	    public void process(List<StatementRecord> records) {
	        ExecutorService executor = Executors.newFixedThreadPool(10);

	        for (StatementRecord record : records) {
	            executor.submit(() -> {
	                processRecord(record);
	                processedCount.incrementAndGet();   // FIX: Thread-safe increment
	            });
	        }

	        executor.shutdown();
	        executor.awaitTermination(5, TimeUnit.MINUTES);
	    }

	    public int getProcessedCount() {
	        return processedCount.get();   // FIX: Return AtomicInteger value
	    }

	    private void processRecord(StatementRecord record) {
	        // Existing implementation
	    }
	
}
