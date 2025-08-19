package com.gamingroom;

/**
 * A class to test a singleton's behavior
 * 
 * @author coce@snhu.edu
 */
public class SingletonTester {

	public void testSingleton() {
		
		System.out.println("\nAbout to test the singleton...");
		
		// Obtain local reference to the singleton instance
		GameService service = GameService.getInstance(); 
		// Null pointer to send an error if instance is null
		if (service != null) {
			
			// loop to print names
			for (int i = 0; i < service.getGameCount(); i++) {
				System.out.println(service.getGame(i));
			}
		} else {
			System.err.println("Error: GameService instance is null");
		}
	}
}
