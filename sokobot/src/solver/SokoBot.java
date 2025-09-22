package solver;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class SokoBot {

public String solveSokobanPuzzle(int width, int height, char[][] mapData, char[][] itemsData) {
  /*
    * YOU NEED TO REWRITE THE IMPLEMENTATION OF THIS METHOD TO MAKE THE BOT SMARTER
    */
  /*
    * Default stupid behavior: Think (sleep) for 3 seconds, and then return a
    * sequence
    * that just moves left and right repeatedly.
    */
	Crate targetCrate;
	StringBuilder movesHolder = new StringBuilder();
	String moves;

	findPlayer(itemsData, width, height);
	logItems(itemsData, mapData, width, height);

	targetCrate = findNearestCrate(mapData, width, height);

	
	goToCrate(targetCrate, movesHolder, mapData, itemsData, width, height);
  //System.out.println(isPlayerBesideCrate(itemsData));
	
  	movesHolder.reverse();
	moves = movesHolder.toString();
  
	System.out.print("moves is " + moves);


  
  return moves;
}

/*
  finds the spawnpoint of the player 
*/
public void findPlayer(char[][] itemsData, int width, int height){
  
    int row = 0;
    int col= 0;
    
    for(row = 0; row < height; row++ ){
        for(col = 0; col < width; col++){
          
          if(itemsData[row][col] == '@' ){
                System.out.println("player is in " + row);
                System.out.println(col);
                this.row = row;
                this.col = col;
                }
            }
        }

}
/**
 * logs the position of each crate and target
 */
public void logItems(char[][] itemsData, char[][] mapData, int width, int height){
    crateData = new ArrayList<Crate>();
    targetData = new ArrayList<Target>();
	Crate tempCrate;
	Target tempTarget;
    int row = 0;
    int col= 0;
    
    for(row = 0; row < height; row++ ){
        System.out.println();
        for(col = 0; col < width; col++){
			if(itemsData[row][col] == '$'){
				tempCrate = new Crate(row, col);
				crateData.add(tempCrate);
			}
			else if (mapData[row][col] == '.') {
				tempTarget = new Target(row, col);
				targetData.add(tempTarget);
			}
        }
    }

	
}

public void isReachable(char[][] itemsData, char[][] mapData, int width, int height){
	
}


/** 
 * finds nearest crate to player without regard to walls 
 */
public Crate findNearestCrate(char[][] mapData, int width, int height){
	Crate tempCrate;
	Crate closestCrate = null;
	int mhDistance; // manhattan distance
	int lowest = Integer.MAX_VALUE; // guarantees that the first manhattan distance is lower
	Iterator<Crate> crates = crateData.iterator();

	while(crates.hasNext()){
		tempCrate = crates.next();
		mhDistance = Math.abs(tempCrate.getRow() - this.row) + Math.abs(tempCrate.getCol() - this.col); // gets the manhattan distance of player from each crate
		if(lowest > mhDistance){
			lowest = mhDistance;
			closestCrate = tempCrate;
		}

	}

	

	System.out.println("closest crate is" + closestCrate.getRow() + closestCrate.getCol());

	

	return closestCrate;
	
  
  
}

/**
 * 
 */

public void goToCrate(Crate crate, StringBuilder moves,char[][] mapData,char [][] itemsData, int width, int height ){
	boolean canExplore = true;
	boolean[][] visited = new boolean[height][width];
	Queue<Path> queue = new LinkedList<>(); 
	Path tempPath;


	queue.add(new Path(row , col, null));
	visited[row][col] = true;


	while(!queue.isEmpty()){

		tempPath = queue.poll(); // tile the player would be currently in 
		
		int rowToVisit;
		int colToVisit;
		int i = 0;

		int[] dRow = {-1 ,1 , 0 , 0}; // directions to check
		int[] dCol = {0, 0 , -1 , 1};
		char[] dirs = {'u' , 'd' , 'l', 'r'}; // directions

		for(i = 0; i < 4; i++){

			rowToVisit = tempPath.getRow() + dRow[i];
			colToVisit = tempPath.getCol() + dCol[i];

			if(rowToVisit < 0 || rowToVisit >= mapData.length ||
			 colToVisit < 0 || colToVisit >= mapData[0].length){ // mapData.length is number of rows of the map
				continue;
			}

			if(mapData[rowToVisit][colToVisit] != '#' && itemsData[rowToVisit][colToVisit] != '$' &&
			!visited[rowToVisit][colToVisit]){ // checks if tile to visit is not blocked and has not been visited 

				System.out.println("queued " + rowToVisit + " " + colToVisit  );

				visited[rowToVisit][colToVisit] = true;
				queue.add(new Path(dirs[i], tempPath, rowToVisit, colToVisit));
			}

			if(isPlayerBesideCrate(crate, rowToVisit, colToVisit)){
				tempPath = new Path(dirs[i], tempPath, rowToVisit, colToVisit);
				System.out.println("called");
				getPath(tempPath, moves);
				return;
				
			}
			
			
		}

		
		
	}
}


public boolean isPlayerBesideCrate(Crate crate, int rowToVisit, int colToVisit){
	int[] dRow = {-1 ,1 , 0 , 0}; // directions to check
	int[] dCol = {0, 0 , -1 , 1};
	

	for(int i = 0; i < 4; i++){
		if(crate.getRow() + dRow[i] == rowToVisit && crate.getCol() + dCol[i] == colToVisit){
			return true;
		}
	}

	return false;

}
	/**
	 * reconstructs the path to get to a crate
	 * 
	 */
	public StringBuilder getPath(Path lastPath , StringBuilder moves){
		Path tempPath = lastPath;

		while(tempPath.getMove() != '\0'){// if it return \0 you are at the starting point
			//moves = moves.concat(Character.toString(tempPath.getMove()));

			moves.append(tempPath.getMove());
			tempPath = tempPath.getParent();
		} 

		return moves;

	}



/* checks if the box gets trapped in a corner with the move made

*/
public boolean isTrapped(char itemsData[][], char mapData[][]){
  return true;

}



int row;
int col;

private int destX; // destination of bot 
private int destY;
private ArrayList<Crate> crateData; // holds positions of crates for quick lookup
private ArrayList<Target> targetData;
}
