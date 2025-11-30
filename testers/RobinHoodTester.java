package testers;

import project.Edge;
import project.RobinHoodHashing;

public class RobinHoodTester {
	    public static void main(String[] args) {
	        RobinHoodHashing rh = new RobinHoodHashing();

	        // μερικά labels για να γεμίσει, να γίνει και rehash
	        String[] words = {
	            "bear", "bell", "bid", "bull",
	            "buy", "sell", "stock", "stop"
	        };

	        System.out.println("=== INSERT ===");
	        for (String w : words) {
	            rh.insert(new Edge(w, null));   // child = null για το test
	            System.out.println("Inserted: " + w);
	        }

	        System.out.println("\n=== SEARCH TESTS ===");
	        String[] queries = {
	            "bear", "bell", "bug", "stock", "stop", "apple"
	        };

	        for (String q : queries) {
	            Edge e = rh.search(q);
	            if (e != null) {
	                System.out.println("search(\"" + q + "\") -> FOUND (" + e.label + ")");
	            } else {
	                System.out.println("search(\"" + q + "\") -> NOT FOUND");
	            }
	        }

	        System.out.println("\n=== TABLE CONTENTS ===");
	        for (int i = 0; i < rh.capacity; i++) {
	            Edge e = rh.table[i];  // same package, οπότε επιτρέπεται
	            if (e == null || !e.occupied) {
	                System.out.println(i + ": _");
	            } else {
	                System.out.println(i + ": " + e.label);
	            }
	        }
	    }
	}



