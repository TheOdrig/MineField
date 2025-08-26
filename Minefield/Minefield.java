package Minefield;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Minefield extends JFrame implements MouseListener {
    @Override
    public void mouseClicked(MouseEvent e) {
        Button b = (Button) e.getComponent();
        if(e.getButton() == MouseEvent.BUTTON1) {
            System.out.println("1 Clicked");
            if(b.isMine()){
                JOptionPane.showMessageDialog(this, "Game Over!");
                print();
            }else {
                open(b.getRow(), b.getCol());
                if(openButton == (board.length*board[0].length) - mineCount) {
                    JOptionPane.showMessageDialog(this, "You Won!");
                }
            }
        } else if(e.getButton() == MouseEvent.BUTTON3) {
            System.out.println("3 Clicked");
            if(!b.isFlag()){
                ImageIcon originalFlagIcon = new ImageIcon("src/Minefield/flag.png");
                Image scaledFlagImage = originalFlagIcon.getImage().getScaledInstance(
                        b.getWidth(), b.getHeight(), Image.SCALE_SMOOTH
                );
                b.setIcon(new ImageIcon(scaledFlagImage));
                b.setFlag(true);
            }else {
                b.setIcon(null);
                b.setFlag(false);

            }
        }
    }



    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    private Button[][] board;
    private int openButton;
    private final int mineCount;
    private final int border;

    public Minefield() {
        setTitle("Mine Field");
        mineCount = 20;
        border = 16;
        board = new Button[border][border];
        openButton = 0;

        ImageIcon icon = new ImageIcon("src/Minefield/mine.png");
        setIconImage(icon.getImage());


        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                Button b = new Button(i,j);
                board[i][j] = b;
                this.add(b);
                b.addMouseListener(this);
            }
        }

        generateMine();
        updateCount();
        //print();
    }

    public void generateMine(){

        for (int i = 0; i < mineCount; i++) {
            int randRow = (int)(Math.random()*border);
            int randCol = (int)(Math.random()*border);

            while (board[randRow][randCol].isMine()){
                randRow = (int)(Math.random()*border);
                randCol = (int)(Math.random()*border);
            }
            board[randRow][randCol].setMine(true);
        }
    }


    public void print(){
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if(board[i][j].isMine()){
                    ImageIcon originalMineIcon = new ImageIcon("src/Minefield/mine2.png");
                    Image scaledMineImage = originalMineIcon.getImage().getScaledInstance(
                            board[i][j].getWidth(), board[i][j].getHeight(), Image.SCALE_SMOOTH
                    );
                    board[i][j].setIcon(new ImageIcon(scaledMineImage));
                } else {
                    board[i][j].setText(board[i][j].getCount()+"");
                }
            }
        }
    }

    public void updateCount(){
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
               if(board[i][j].isMine()){
                   counting(i, j);
               }
            }
        }
    }

    public void counting(int row, int col){
        for(int i = row - 1; i <= row + 1; i++){
            for(int j = col - 1; j <= col + 1; j++){
                try {
                    int value = board[i][j].getCount();
                    board[i][j].setCount(++value);
                } catch (ArrayIndexOutOfBoundsException e) {
                }
            }
        }
    }

    public void open(int r, int c){
        if(r < 0 || r >= board.length || c < 0 || c >= board[0].length ||
                board[r][c].getText().length() > 0 || board[r][c].isEnabled()== false){
            return;
        } else if (board[r][c].getCount() != 0){
            board[r][c].setText(board[r][c].getCount()+"");
            board[r][c].setEnabled(false);
            openButton++;
        } else {
            openButton++;
            board[r][c].setEnabled(false);
            open(r-1, c);
            open(r+1, c);
            open(r, c-1);
            open(r, c+1);
        }
    }
}
