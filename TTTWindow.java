//You should not modify this file - grading will use the provided version

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * A subclass of JFrame that represents a GUI window with a
 * 3x3 grid that allows the user to play tic-tac-toe.
 * 
 * @author Carl Phanor
 */
public class TTTWindow extends JFrame implements KeyListener{
    private TTTPanel[][] panels; //A 2D array of clickable panels with custom appearance
    private char[][] grid; //A 2D array of characters, which stores 'X', 'O', and '\0'
                           //to represent squares marked with X, O, or nothing.
    private char symbol; //the current player's symbol, either 'X' or 'O'
                            //the 'X' player always goes first in this version.
    private boolean won; //true iff a player has 3 of their symbol in a row.
    
    /**
     * A modifier to be called when the user presses escape.
     * This method resets the grid to all null characters (no player marks),
     * makes it X's turn, sets won to false, and restores the starting title.
     */
    public void reset(){
        for(int r = 0; r < 3; ++r){
            for(int c = 0; c < 3; ++c){
                grid[r][c] = '\0';
            }
        }
        repaint();
        setTitle("Let's play Tic-tac-toe!");
        symbol = 'X';
        won = false;
    }
    
    /**
     * This method is called whenever a key is pressed. If that key is escape,
     * this method resets the game, otherwise this method does nothing.
     * 
     * Also a required KeyListener method.
     */
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();
        if(code == KeyEvent.VK_ESCAPE){
            reset();
        }
    }
    
    /**
     * This is a required KeyListener method - only here for compilation.
     * This method is called whenever a key is released, but has no effect.
     */
    public void keyReleased(KeyEvent e){
        //do nothing
    }
    
    
    /**
     * This is a required KeyListener method - only here for compilation.
     * This method is called whenever a printable key is typed, but has no effect.
     */
    public void keyTyped(KeyEvent e){
        //do nothing
    }
    
    /**
     * An accessor that returns true iff a player has won since the last reset
     * (or since the start of the program, if there have been no resets).
     */
    public boolean getWon(){
        return won;
    }
    
    /**
     * An accessor that returns the current mark at row r and column c of the
     * grid of characters tracking the game state.
     * @param - r and c should be values 0, 1, or 2
     * 
     * Can be used to determine which player, if any, has clicked that space.
     */
    public char getMark(int r, int c){
        return grid[r][c];
    }
    
    /**
     * An accessor that sets the mark at row r and column c of the
     * grid of characters tracking the game state.
     * 
     * This method also toggles the current symbol between 'X' and 'O'.
     * 
     * @param - r and c should be values 0, 1, or 2
     * 
     * Note: This method always sets the mark equal to the current player's symbol.
     *       This method does not check if there was a mark in this space prior
     *       to the method call, so it should only be called if the move is valid.
     */
    public void setMark(int r, int c){
        grid[r][c] = symbol;
        checkVictory();
        if(symbol == 'X') symbol = 'O';
        else symbol = 'X';
    }
    
    /**
     * A method to check for victory according to the rules of tic-tac-toe.
     * The logic mostly involves a lot of array indexing in the rows, columns,
     * and diagonals where 3-in-a-row is possible.
     * 
     * If either player has won, the instance variable won is set to true,
     * and the title is updated accordingly.
     * 
     * This method is called after each mark is made in the game.
     */
    public void checkVictory(){
        for(int row = 0; row < 3; ++row){
            if(grid[row][0] == symbol && grid[row][1] == symbol && grid[row][2] == symbol){
                setTitle(symbol + " Player Wins!");
                won = true;
            }
        }
        for(int col = 0; col < 3; ++col){
            if(grid[0][col] == symbol && grid[1][col] == symbol && grid[2][col] == symbol){
                setTitle(symbol + " Player Wins!");
                won = true;
            }
        }
        if(grid[0][0] == symbol && grid[1][1] == symbol && grid[2][2] == symbol){
            setTitle(symbol + " Player Wins!");
            won = true;
        }
        if(grid[0][2] == symbol && grid[1][1] == symbol && grid[2][0] == symbol){
            setTitle(symbol + " Player Wins!");
            won = true;
        }
    }
    
    /**
     * A helper method to initialize the arrays of chars and TTTPanels
     * before the first game of this run of the program. Not needed for resets.
     */
    private void createGrid(){
        setLayout(new GridLayout(3,3));
        panels = new TTTPanel[3][3];
        for(int r = 0; r < 3; ++r){
            for(int c = 0; c < 3; ++c){
                panels[r][c] = new TTTPanel(r,c,this);
                add(panels[r][c]);
            }
        }
        grid = new char[3][3];
    }
    
    /**
     * Default constructor for TTTWindow.
     * Uses a helper to initializes the grid and panels.
     */
    public TTTWindow(){
        setSize(600,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        setVisible(true);
        addKeyListener(this);
        
        createGrid();
        reset();
    }
    
    /**
     * A main method that constructs a default TTTWindow and leaves the rest
     * of the program for code responding to events and underlying graphics code.
     */
    public static void main(String[] args){
        new TTTWindow();
    }
}
