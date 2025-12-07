package animalCounter;

public abstract class Animal {
	
	    // Data: count (number of Alligators or Sheep)
	    protected int count;
	    
	        public Animal() {
	        	        count = 0;
	        }
	        
	            // i. resetCount() sets count to zero.
	            public void resetCount() {
	            	        count = 0;
	            }
	            
	                // ii. getCount() returns the count of animals.
	                public int getCount() {
	                	        return count;
	                }
	                
	                    // iii. incrementCount() (abstract)
	                    public abstract void incrementCount();
}