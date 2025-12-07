package animalCounter;

public class Alligator extends Animal {
	
	    // Reference to the sheep so we can deduct 1 sheep if needed
	    private Sheep sheep;
	    
	        public Alligator(Sheep sheep) {
	        	        this.sheep = sheep;
	        	                resetCount();
	        }
	        
	            // Adds 1 more alligator and deducts 1 sheep if any are left
	            @Override
	                public void incrementCount() {
	            	        count += 1;
	            	        
	            	                // deduct 1 sheep if any are left
	            	                if (sheep != null) {
	            	                	            sheep.decreaseByOne();
	            	                }
	            }
}