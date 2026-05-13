/*
To find a way through a maze we can represent the maze as a graph. We can divide the maze into cells, 
where each cell is represented by a vertex. If it is possible to step from one cell to another, we 
represent that with an edge between the corresponding vertices.

Using a weighted directed graph to represent the maze allows us to distinguish between difficult paths and easy paths.

The file maze.txt represents a maze using the following characters:

	• - regular cell. It is possible to step on such a cell from the cells that are north, south, east or west of it.
	• = slippery cell. It is possible to step on it as on a regular cell, but it is twice as difficult.
	• I entrance. A regular cell where we start.
	• U exit. A regular cell where we want to get to.
	• X inaccessible cell (walls).

An edge pointng to a regular cell has weight 1, while an edge pointing to a slippery cell has weight 2. 

Program that reads the maze from the file, constructs the corresponding graph and finds the shortest path from the entrance to the exit.
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.io.*;
import utils.*;

public class MazeSolver {
    public static void main(String[] args) {
        String[] lines = new In("maze.txt").readAllLines();

		int rows = lines.length;
        int columns = lines[0].length();

		String[][] maze = new String[rows][columns];
        // double array to store the nodes only
        String[][] regMaze = new String[rows][columns];
        
		int vertices = 0;
		int edges = 0;
        
        // maze populated and regMaze populated with nodes only where X is not 
        for (int i = 0; i < rows; i++) {
        	for (int j = 0; j < columns; j++) {
        		maze[i][j] =  String.valueOf(lines[i].charAt(j));
        		if (!maze[i][j].equals("X")) {
        			regMaze[i][j] = vertices + "";
        			vertices++;
        		}
        	}
        }
        
        Map<String, ArrayList<String>> myMap = new HashMap<String, ArrayList<String>>();
        try {

			FileWriter fstream = new FileWriter("mazeSolver.txt",false);
	  		BufferedWriter out = new BufferedWriter(fstream);
        
        	for (int i = 1; i < rows-1; i++) {
        		for (int j = 1; j < columns-1; j++) {
        			if ((maze[i-1][j].equals("-")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i-1][j];

						myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("1");

						out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if ((maze[i][j+1].equals("-")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i][j+1];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("1");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if ((maze[i][j-1].equals("-")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i][j-1];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("1");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if ((maze[i+1][j].equals("-")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i+1][j];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("1");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if ((maze[i-1][j].equals("=")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i-1][j];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("2");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if ((maze[i][j+1].equals("=")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i][j+1];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("2");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if ((maze[i][j-1].equals("=")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i][j-1];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("2");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if ((maze[i+1][j].equals("=")) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i+1][j];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("2");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if (((maze[i-1][j].equals("I")) || (maze[i-1][j].equals("U"))) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i-1][j];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("0");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if (((maze[i][j+1].equals("I")) || (maze[i][j+1].equals("U"))) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i][j+1];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("0");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if (((maze[i][j-1].equals("I")) || (maze[i][j-1].equals("U"))) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i][j-1];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("0");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        			if (((maze[i+1][j].equals("I")) || (maze[i+1][j].equals("U"))) && (!maze[i][j].equals("X"))) {
        				String key = regMaze[i][j];
        				String val = regMaze[i+1][j];
        				myMap.put(key, new ArrayList<String>());
        				myMap.get(key).add(val);
        				myMap.get(key).add("0");
        				out.write(key + myMap.get(key) + "\n");
        				edges++;
        			}
        		}
        	}
        	out.close();
        }
        
        catch (Exception e){
	 		System.err.println("Error while writing to file: " +
          	e.getMessage());
  		}
  		
  		try {
			FileWriter log = new FileWriter("tempMazeSolver.txt",false);
	  		BufferedWriter bw = new BufferedWriter(log);
			FileReader fr = new FileReader("mazeSolver.txt");
			BufferedReader br = new BufferedReader(fr);

			bw.write(vertices + "\n");
			bw.write(edges + "\n");
			String s;

			while ((s = br.readLine()) != null) {
       			s=s.replaceAll("\\[", " ");
       			s=s.replaceAll("\\]", "");
       			s=s.replaceAll("\\,", "");
				bw.write(s + "\n");
			}
			br.close();
			bw.close();
		}
		
		catch (Exception e){
	 		System.err.println("Error while writing to file: " +
          	e.getMessage());
  		}
  		
  		In in = new In("tempMazeSolver.txt");
        EdgeWeightedDigraph G = new EdgeWeightedDigraph(in);
        int s = 1;
        DijkstraSP sp = new DijkstraSP(G, s);

        // print shortest path
        for (int t = 0; t < G.V(); t++) {
            if (sp.hasPathTo(t)) {
                StdOut.printf("%d to %d (%.2f)  ", s, t, sp.distTo(t));
                for (DirectedEdge e : sp.pathTo(t)) {
                    StdOut.print(e + "   ");
                }
                StdOut.println();
            }
            else {
                StdOut.printf("%d to %d         no path\n", s, t);
            }
        }
    }
}