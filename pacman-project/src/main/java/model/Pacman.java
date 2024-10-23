package model;

import engine.Cmd;

public class Pacman {
    private int x;
    private int y;

    public Pacman(int x0, int y0) {
        this.x = x0;
        this.y = y0;
    }

    /**
     * En pixel
     * @return
     */
    public int getX() {
        return x;
    }
    /**
     * En pixel
     * @return
     */
    public int getY() {
        return y;
    }
    
    /**
     * Obtenir la position de Pacman dans le tableau
     * @return
     */
    public int[] getCell(){
    	int[] cell = new int[2];
    	cell[0] = y/20; // Numero de ligne donc position verticale
    	cell[1] = x/20; // Numero de colonne donc position horizontale
    	return cell;
    }

    public void move(PacmanGame game, Cmd commande, Labyrinth labyrinth) {
    	
    	/* ### Affichage ### */
    	System.out.print("Coord * (");
    	System.out.print(this.getCell()[0]);
    	System.out.print("/");
    	System.out.print(labyrinth.getHeight());
    	System.out.print(" ");
    	System.out.print(this.getCell()[1]);
        System.out.print("/");
        System.out.print(labyrinth.getWidth());
        System.out.print(" ");
        System.out.print(this.getX());
        System.out.print(" ");
        System.out.println(this.getY());
        System.out.print("Score * ");
        System.out.println(game.getScore());
        /* ################# */
        
        switch (commande) {
        
            case LEFT:
            	if (this.getCell()[1]==0) {
                	x = (labyrinth.getWidth()) * 20; // Le joueur est a la limite gauche -> TP a droite
                }
				x -= 20;
                if (labyrinth.getCellType(this.getCell()[0], this.getCell()[1]) > 5) {
                    x += 20;
                }
                break;
                
            case RIGHT:
            	if (this.getCell()[1]==labyrinth.getWidth()-1) { // Le joueur est a la limite droite -> TP a gauche
                	x = -20;
                 }
            	x += 20;
            	if (labyrinth.getCellType(this.getCell()[0], this.getCell()[1]) > 5) {
                    x -= 20;
                }
                break;
                
            case UP:
            	if (this.getCell()[0]==0) {
                	y = (labyrinth.getHeight()) * 20; // Le joueur est a la limite haute -> TP en bas
                }
            	y -= 20;
            	if (labyrinth.getCellType(this.getCell()[0], this.getCell()[1]) > 5) {
                    y += 20;
                }
                break;
                
            case DOWN:
            	 if (this.getCell()[0]==labyrinth.getHeight()-1) { 
                	y = -20; // Le joueur est a la limite basse -> TP en haut
                 }
            	 y += 20;
            	 if (labyrinth.getCellType(this.getCell()[0], this.getCell()[1]) > 5) {
                    y -= 20;

                }
                break;
            default: // IDLE
                break;
        }
        
        if (labyrinth.getCellType(this.getCell()[0], this.getCell()[1]) == 1) {
           game.addScore(50);
           labyrinth.setCellType(this.getCell()[0], this.getCell()[1], 0);
        }
   
    }
}

