package debugging;

public class Calculator {


	    // Gauri
	    int addTwo(int n1, int n2){
	        int res = n1 + n2;
	        System.out.println("Addition = " + res);
	        return res;
	        
	       
	    }

	    // Atharva
	    float avgTwo(int a, int b){
	        int r = a + b;
	        float avg = r / 2.0f;
	        System.out.println("Average = " + avg);
	        return avg ;
	    }

	    // OM
	    float discount(int n1, int n2){
	        int r = n1 + n2;
	        float avg = r / 2.0f;
	        float per = avg * 0.05f;
	        float discPrice = avg - per;
	        System.out.println("Discount Price = " + discPrice);
	        return discPrice;
	    }

		
	}
	


