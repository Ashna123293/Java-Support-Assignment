package com.assignment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

	public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

	    // FIX: Initialize the result list instead of keeping it null.
	    List<LoanAccount> result = new ArrayList<>();

	    // FIX: Handle null input list to avoid NullPointerException.
	    if (accounts == null) {
	        return result;
	    }

	    Date today = new Date();

	    for (LoanAccount account : accounts) {

	        // FIX: Skip null accounts and handle null dueDate before calling before().
	        if (account != null
	                && account.getDueDate() != null
	                && account.getDueDate().before(today)
	                && account.getOutstandingBalance() > 0) {

	            result.add(account);
	        }
	    }

	    return result;
	}
}
