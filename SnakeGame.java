package snakeGame;

import java.util.*;

public class SnakeGame{
	Deque<Node> snake= new ArrayDeque<>();
	Queue<Node> food= new LinkedList<>();
	char board[][];
	Scanner sc= new Scanner(System.in);
	SnakeGame(int n){
		this.board= new char[n][n];
		snake.add(new Node(0,0));
		food.add(new Node(5,5));
		food.add(new Node(3,5));
		food.add(new Node(2,0));
		food.add(new Node(1,5));
		food.add(new Node(9,9));
		food.add(new Node(6,0));
		this.placeFood();
		
	}
	
	public void smove(int row, int col, char head) {
		if(row< board.length && col< board[0].length && board[row][col]!='.') {
			Node preHead= snake.removeLast();
			board[preHead.row][preHead.col]='#';
			
			snake.addLast(preHead);
			
			
			if(board[row][col]!='X') {
				Node tail= snake.removeFirst();
				board[tail.row][tail.col]='\0';
			}
			
			if(board[row][col]=='X') {
				if(food.isEmpty()) {
					printBoard();
					System.out.println("Game Over You reached Max!!!!");
					System.exit(0);
				}
				else {
					placeFood();
				}
			}
			
			moveHead(row, col, head);
			printBoard();
			
			System.out.println("d(For Down) u(For Up) l(For Left) r(For Right)\n make Your Move: ");
			char choice= sc.next().charAt(0);
			if(choice=='d') {
				smove(row+1, col, 'v');
			}
			if(choice=='u') {
				smove(row-1, col, '^');
			}
			if(choice=='r') {
				smove(row, col+1, '>');
			}
			if(choice=='l') {
				smove(row, col-1, '<');
			}
			else {
				smove(row, col, head);
			}
		}
		else {
			System.out.println("Snake get injured!!! So game over!!!");
		}
	}

	private void moveHead(int row, int col, char head) {
		// TODO Auto-generated method stub
		this.snake.addLast(new Node(row, col));
		board[row][col]= head;
	}

	private void placeFood() {
		// TODO Auto-generated method stub
		Node food= this.food.remove();
		board[food.row][food.col]= 'X';
	}

	private void printBoard() {
		// TODO Auto-generated method stub
		for(int i=0; i< board.length; i++) {
			for(int j=0; j< board[0].length; j++) {
				System.out.print(board[i][j]+" ");
			}
			System.out.println();
		}
		
	}
}
