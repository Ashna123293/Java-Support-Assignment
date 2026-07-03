package com.assignment;

//Task4 

	public class Task4 {

	    private DataSource dataSource;

	    public List<ReportEntry> fetchMonthlyReport(String accountId,
	                                                int month,
	                                                int year) throws SQLException {

	        // FIX: Use try-with-resources so Connection, PreparedStatement,
	        // and ResultSet are closed automatically, preventing connection leaks.
	        try (Connection conn = dataSource.getConnection();
	             PreparedStatement ps = conn.prepareStatement(
	                     "SELECT * FROM report_entries " +
	                     "WHERE account_id = ? AND MONTH(entry_date) = ? " +
	                     "AND YEAR(entry_date) = ?"
	             )) {

	            ps.setString(1, accountId);
	            ps.setInt(2, month);
	            ps.setInt(3, year);

	            try (ResultSet rs = ps.executeQuery()) {

	                List<ReportEntry> result = new ArrayList<>();

	                while (rs.next()) {
	                    result.add(mapRow(rs));   // Query logic unchanged
	                }

	                return result;
	            }
	        }
	    }
	}
}
