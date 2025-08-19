package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A singleton service for the game engine
 * 
 * 
 * 
 * 
 * 
 * 
 * @author coce@snhu.edu
 */
public class GameService {
	
	// Singleton instance (eager initialization for thread safety)
	private static GameService instance = new GameService();

	/**
	 * A list of the active games
	 */
	private static List<Game> games = new ArrayList<Game>();

	/*
	 * Holds the next game identifier
	 */
	private static long nextGameId = 1;
	
	/**
	 * Private constructor to prevent instantiation
	 */

	private GameService() {}
	
	/**
	 * Get the singleton instance of GameService
	 * 
	 * @return the singleton GameService instance
	 */
	
	public static GameService getInstance() {
		return instance;
	}


	/**
	 * Construct a new game instance
	 * 
	 * Uses Iterator to scan the games collection
	 * Checks for game updates with the same name
	 * Prevents duplicate names while still staying private
	 * 
	 * @param name the unique name of the game
	 * @return the game instance (new or existing)
	 */
	public Game addGame(String name) {

		// a local game instance
		Game game = null;

		// Use iterator to check for existing game with same name
		Iterator<Game> gamesIterator = games.iterator();
		while (gamesIterator.hasNext()) {
			Game existingGame = gamesIterator.next();
			if (existingGame.getName().equalsIgnoreCase(name)) {
				// Game with same name found, returns current instance
				game = existingGame;
				break;
			}
		}

		// if not found, make a new game instance and add to list of games
		if (game == null) {
			game = new Game(nextGameId++, name);
			games.add(game);
		}

		// return the new/existing game instance to the caller
		return game;
	}

	/**
	 * Returns the game instance at the specified index.
	 * <p>
	 * Scope is package/local for testing purposes.
	 * </p>
	 * @param index index position in the list to return
	 * @return requested game instance
	 */
	Game getGame(int index) {
		return games.get(index);
	}
	
	/**
	 * Returns the game instance with the specified id.
	 * 
	 * Scans game collection using iterator
	 * Finds unique game IDs
	 * 
	 * @param id unique identifier of game to search for
	 * @return requested game instance
	 */
	public Game getGame(long id) {

		// a local game instance
		Game game = null;

		Iterator<Game> gamesIterator = games.iterator();
		while (gamesIterator.hasNext()) {
			Game existingGame = gamesIterator.next();
			if (existingGame.getId() == id) {
				game = existingGame;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the game instance with the specified name.
	 * 
	 * Scan game collection
	 * Case sensitive unique name finder
	 * 
	 * @param name unique name of game to search for
	 * @return requested game instance
	 */
	public Game getGame(String name) {

		// a local game instance
		Game game = null;

		Iterator<Game> gamesIterator = games.iterator();
		while (gamesIterator.hasNext()) {
			Game existingGame = gamesIterator.next();
			if (existingGame.getName().equalsIgnoreCase(name)) {
				game = existingGame;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the number of games currently active
	 * 
	 * @return the number of games currently active
	 */
	public int getGameCount() {
		return games.size();
	}
}
