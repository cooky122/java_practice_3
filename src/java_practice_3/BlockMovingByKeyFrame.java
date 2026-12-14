package java_practice_3;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame{
	public BlockMovingByKeyFrame() {
		super("스윙_채승현_20011555");
		setSize(300, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.add(new JLabel("상하좌우 키로 블록을 이동시킬 수 있습니다._20011555 채승현"), BorderLayout.NORTH);
		MyPanel gridPanel = new MyPanel();
		c.add(gridPanel, BorderLayout.CENTER);
		setVisible(true);
		gridPanel.setFocusable(true);
		gridPanel.requestFocus();
		
		JCheckBox pathCheckBox = new JCheckBox("이동 경로 표시", true);
		JButton resetButton = new JButton("reset");
		JPanel bottomPanel = new JPanel();
		
		bottomPanel.add(pathCheckBox);
		bottomPanel.add(resetButton);
		
		c.add(bottomPanel, BorderLayout.SOUTH);
		
		pathCheckBox.addItemListener(new ItemListener() {
		    @Override
		    public void itemStateChanged(ItemEvent e) {

		        if(e.getStateChange() == ItemEvent.SELECTED) {
		            gridPanel.setShowPath(true);
		        }
		        else {
		            gridPanel.setShowPath(false);
		        }

		        gridPanel.requestFocusInWindow();
		    }
		});
		
		resetButton.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        gridPanel.reset();
		        gridPanel.requestFocusInWindow();
		    }
		});
	}
	
	static class MyPanel extends JPanel {
		private final static int ROWS = 5, COLS = 5;
		private JLabel labels [][] = new JLabel [ROWS][COLS];
		private boolean visited[][] = new boolean[ROWS][COLS];
		
		private int curCol = COLS/2 , curRow = ROWS/2;
		private final static Color BLOCKCOLOR = Color.BLUE;
		private final static Color LINECOLOR =  Color.PINK;
		private final static Color BASECOLOR = Color.WHITE;
		private final static Color PATHCOLOR = Color.CYAN;
		private boolean showPath = true;
		
		public MyPanel() {
			setLayout(new GridLayout(ROWS, COLS, 1, 1));
			setBackground(LINECOLOR);
			for(int i=0; i<labels.length; i++) {
				for(int j=0; j<labels[i].length; j++) {
					labels[i][j] = new JLabel();
					labels[i][j].setOpaque(true);
					labels[i][j].setBackground(BASECOLOR);
					add(labels[i][j]);
				}
			}
		
			labels[curRow][curCol].setBackground(BLOCKCOLOR);
			visited[curRow][curCol] = true;
			
			this.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent e) {
					int key = e.getKeyCode();
					
					switch(key) {
						case KeyEvent.VK_LEFT:
							if(curCol == 0)
								break;
						labels[curRow][curCol].setBackground(BASECOLOR);
							curCol--;
							break;
						case KeyEvent.VK_RIGHT:
							if(curCol == COLS - 1)
								break;
							labels[curRow][curCol].setBackground(BASECOLOR);
							curCol++;
							break;
						case KeyEvent.VK_UP:
							if(curRow == 0)
								break;
							labels[curRow][curCol].setBackground(BASECOLOR);
							curRow--;
							break;
						case KeyEvent.VK_DOWN:
							if(curRow == ROWS - 1)
								break;
							labels[curRow][curCol].setBackground(BASECOLOR);
							curRow++;
							break;
						default:
							return;
					}
					
					visited[curRow][curCol] = true;
					updateColors();
				}
			});
		}
		
		private void updateColors() {
			for(int i=0; i<ROWS; i++) {
				for(int j=0; j<COLS; j++) {
					if(i==curRow && j == curCol) {
						labels[i][j].setBackground(BLOCKCOLOR);
					}
					else if(showPath && visited[i][j]) {
						labels[i][j].setBackground(PATHCOLOR);
					}
					else {
						labels[i][j].setBackground(BASECOLOR);
					}
				}
			}
			
			repaint();
		}
		
		public void setShowPath(boolean show) {
			showPath = show;
			updateColors();
		}
		
		private void reset() {
			for(int i=0; i<ROWS; i++) {
				for(int j=0; j<COLS; j++) {
					visited[i][j] = false;
				}
			}
			
			visited[curRow][curCol] = true;
			updateColors();
		}
	}
	
	public static void main(String[] args) {
		new BlockMovingByKeyFrame();
	}
}