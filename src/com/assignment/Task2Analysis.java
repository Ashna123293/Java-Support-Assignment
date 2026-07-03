package com.assignment;

 Task2 {

	    1. Cause:
		ConcurrentModificationException occurs when a collection is structurally modified during iteration using an Iterator or enhanced for loop, except through the iterator's own remove() method.

		2. Most likely code at line 142:

		for (Transaction transaction : transactions) {
		    if (transaction.isInvalid()) {
		        transactions.remove(transaction);
		    }
		}

		3. Minimal safe fix:

		Replace

		transactions.remove(transaction);

		with

		iterator.remove();

		This safely removes the current element without causing ConcurrentModificationException.
}
