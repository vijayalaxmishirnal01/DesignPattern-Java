package structuralpatterns;

public class MainDemo1 {

    public static void main(String[] args) {

    	System.out.println("\n=== Proxy Pattern Output ===");

    	Internet internet = new ProxyInternet();

    	try {
    	    internet.connectTo("google.com");     // Allowed
    	    internet.connectTo("facebook.com");   // Blocked
    	} 
    	catch (Exception e) {
    	    System.out.println(e.getMessage());
    	}
    }
}
