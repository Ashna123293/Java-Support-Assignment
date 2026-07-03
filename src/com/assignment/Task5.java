package com.assignment;

//Task5
	import org.slf4j.Logger;
	import org.slf4j.LoggerFactory;

	public class Task5 {

	    private static final Logger logger =
	            LoggerFactory.getLogger(DocumentValidator.class);

	    public ValidationResult validate(Document doc) {
	        try {

	            // FIX: Expected validation failure - no exception required.
	            if (doc == null) {
	                return ValidationResult.invalid("Document is null");
	            }

	            String content = doc.extractContent();

	            // FIX: Expected validation failure - return invalid result.
	            if (content == null || content.isEmpty()) {
	                return ValidationResult.invalid("Empty content");
	            }

	            return runValidationRules(content);

	        } catch (Exception e) {

	            // FIX: Log only unexpected errors using SLF4J instead of printStackTrace().
	            logger.error("Unexpected error while validating document.", e);

	            // FIX: Never return null. Return an invalid ValidationResult.
	            return ValidationResult.invalid("Validation failed due to internal error.");
	        }
	    }

	    public void validateBatch(List<Document> docs) {

	        for (Document doc : docs) {
	            try {

	                ValidationResult result = validate(doc);

	                // FIX: Prevent NullPointerException before calling isValid().
	                if (result != null && result.isValid()) {
	                    saveResult(result);
	                }

	            } catch (Exception e) {

	                // FIX: Never swallow exceptions silently.
	                logger.error("Error while processing document in batch.", e);
	            }
	        }
	    }
	}

}
