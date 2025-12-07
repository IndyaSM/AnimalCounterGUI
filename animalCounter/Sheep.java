package animalCounter;

public class Sheep extends Animal {
	
	    public Sheep() {
	    	        resetCount();
	    }
	    
	        // Adds 2 more sheep
	        @Override
	            public void incrementCount() {
	        	        count += 2;
	        }
	        
	            // Helper so alligators can eat one sheep, if any are left
	            public void decreaseByOne() {
	            	        if (count > 0) {
	            	        	            count--;
	            	        }
	            }
}