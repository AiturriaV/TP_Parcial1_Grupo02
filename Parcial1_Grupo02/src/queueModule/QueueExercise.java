package queueModule;
import java.util.Scanner;

import aplication.Exercise;
import stackModule.SimpleArrayStack;
import stackModule.SimpleLinkedStack;
import stackModule.SimpleStack;

public class QueueExercise<E> extends Exercise{
	private int currentPhase = 0;
	private boolean firstTime = true;
	private SimpleQueue<String> queue;

	public QueueExercise(Scanner scnr) {
		super(scnr);
		boolean invalidNumber = true;
		while (invalidNumber) {
			
			System.out.println("\nWhat Queue do you want?"
					+ "\n1)Simple Array Queue"
					+ "\n2)Simple Linked Queue");
			
			String option = scnr.nextLine();
			switch(option){
				case "1":
					queue = new SimpleArrayQueue<>();
					invalidNumber = false;
					break;
				

				case "2":
					queue = new SimpleLinkedQueue<>();
					invalidNumber = false;
					break;

				default:
					System.out.println("\nInvalid option. Try again");
					break;
			}
		
	
		}
		
		
	}

	@Override
	protected void exerciseLogic() {
		switch(currentPhase) {
		case 0:
			menuLogic();
			break;
		case 1:
			enqueueLogic();
			break;
		case 2:
			dequeueLogic();
			break;
		case 3:
			peekLogic();
			break;
		case 4:
			clearLogic();
			break;
		case 5:
			running = false;
			break;			
		}		
	}
	
	private void menuLogic() {
		if (firstTime) {
			System.out.println("Welcome to the Queue's exercise");
			firstTime = false;
			
		}
		else{
			
			System.out.println("\nQueue size: " + queue.size() 
					+"\nQueue is empty: " + queue.isEmpty());
			
			System.out.println("\nChoose an option: "
					+ "\n1)Enqueue"
					+ "\n2)Dequeue"
					+ "\n3)Peek"
					+ "\n4)Clear"
					+ "\n5)Main menu");
			
			String userInput = scanner.nextLine()
;
			switch(userInput) {
			case "1":
				currentPhase= 1;
				break;
			case "2":
				currentPhase = 2;
				break;
			case "3":
				currentPhase = 3;
				break;
			case "4":
				currentPhase = 4;
				break;
			case "5":
				currentPhase = 5;
				break;
			default:
				System.out.println("\nInvalid option");
				break;		
					
			}
		}
	}
	
	
	private void enqueueLogic() {
		boolean option = true;
		boolean option2 = true;
		
		while (option) {
			System.out.println("Enter a String: ");
			String userInput = scanner.nextLine();
			queue.enqueue(userInput);
			
			System.out.println("Action succesful");
			
			while(option2) {
				System.out.println("Do you want to enter another one? yes/no");
				userInput = scanner.nextLine();
			
				if (userInput.equalsIgnoreCase("yes")) {
					break;
				}
				else if (userInput.equalsIgnoreCase("no")) {
					option = false;
					option2 = false;
					currentPhase = 0;
					break;
				}
			
				else {
					System.out.println("Invalid option. Try again");
				}
			}
		}
	}
	
	private void dequeueLogic() {
		boolean option = true;
		boolean option2 = true;
		
		while (option) {
			if(queue.isEmpty()) {
				System.out.println("Invalid option. The Queue is empty");
				option = false;
			}
			else {
				
				String element = queue.dequeue();
				System.out.println("Element removed: " + element);
				while(option2) {
					System.out.println("Do you want to delete another one? yes/no");
					String userInput = scanner.nextLine();
				
					if (userInput.equalsIgnoreCase("yes")) {
						break;
					}
					else if (userInput.equalsIgnoreCase("no")) {
						option = false;
						option2 = false;
						currentPhase = 0;
					}
				
					else {
						System.out.println("Invalid option. Try again");
					}
				}
			}	
			
		}
		currentPhase = 0;
	}
	
	private void peekLogic() {
		if (queue.isEmpty()) System.out.println("Invalid option. The Queue is empty");
		else System.out.println("First Element: " + queue.peek());
		currentPhase = 0;
	}
		

	private void clearLogic() {
		if (queue.isEmpty()) System.out.println("Invalid option. The Queue is empty");
		else{
			queue.clear();
			System.out.println("Queue cleared");
		}
		currentPhase = 0;
	}

	
}