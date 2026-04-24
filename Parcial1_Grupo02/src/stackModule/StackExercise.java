package stackModule;
import java.util.Scanner;

import aplication.Exercise;
import listModule.SimpleArrayList;
import listModule.SimpleLinkedList;
import listModule.SimpleList;

public class StackExercise<E> extends Exercise {
	private int currentPhase = 0;
	private boolean firstTime = true;
	private SimpleStack<String> stack;
	

	
	public StackExercise(Scanner scnr) {
		super(scnr);
		boolean invalidNumber = true;
		while (invalidNumber) {
			
			System.out.println("\nWhat Stack do you want?"
					+ "\n1)Simple Array Stack"
					+ "\n2)Simple Linked Stack");
			
			String option = scnr.nextLine();
			switch(option){
				case "1":
					stack = new SimpleArrayStack<>();
					invalidNumber = false;
					break;

				case "2":
					stack = new SimpleLinkedStack<>();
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
			pushLogic();
			break;
		case 2:
			popLogic();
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
			System.out.println("Welcome to the Stack's exercise");
			firstTime = false;
			
		}
		else{
			
			System.out.println("\nStack size: " + stack.size() 
					+"\nStack is empty: " + stack.isEmpty());
			
			System.out.println("\nChoose an option: "
					+ "\n1)Push"
					+ "\n2)Pop"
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
				System.out.println("Invalid option");
				break;		
					
			}
		}
	}
	
	private void pushLogic() {
		boolean option = true;
		boolean option2 = true;
		
		
		
		while (option) {
			System.out.println("Enter a String: ");
			String userInput = scanner.nextLine();
			stack.push(userInput);
			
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
	
	private void popLogic() {
		boolean option = true;
		
		while (option) {
			if(stack.isEmpty()) {
				System.out.println("Invalid option. The stack is empty");
				option = false;
			}
			else {
				String element = stack.pop();
				System.out.println("Element removed: " + element);

				System.out.println("Do you want to enter another one? yes/no");
				String userInput = scanner.nextLine();
				
				if (userInput.equalsIgnoreCase("yes")) {
					continue;
				}
				else {
					option = false;
					currentPhase = 0;
					}
			}
		
		}
		currentPhase = 0;
	}
	
	private void peekLogic() {
		if (stack.isEmpty()) System.out.println("Invalid option. The stack is empty");
		else System.out.println("Last Element: " + stack.peek());
		currentPhase = 0;
	}
		

	private void clearLogic() {
		if (stack.isEmpty()) System.out.println("Invalid option. The stack is empty");
		else{
			stack.clear();
			System.out.println("Stack cleared");
		}
		currentPhase = 0;
	}

}
