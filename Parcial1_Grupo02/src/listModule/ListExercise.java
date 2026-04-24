package listModule;
//import java.util.List;
//import java.util.ArrayList;
import java.util.Scanner;
import aplication.Exercise;
import aplication.MainProgram;
import stackModule.SimpleArrayStack;
import stackModule.SimpleLinkedStack;

public class ListExercise<E> extends Exercise {
	private int currentPhase = 0;
	private boolean firstTime = true;
	private SimpleList<String> list;
	

	public ListExercise(Scanner scnr) {
		super(scnr);
		boolean invalidNumber = true;
		while (invalidNumber) {
			
			System.out.println("\nWhat List do you want?"
					+ "\n1)Simple Array List"
					+ "\n2)Simple Linked List");
			
			String option = scnr.nextLine();
			switch(option){
				case "1":
					list = new SimpleArrayList<>();
					invalidNumber = false;
					break;

				case "2":
					list = new SimpleLinkedList<>();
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
			addLogic();
			break;
		case 2:
			removeByIndexLogic();
			break;
		case 3:
			removeByRefLogic();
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
			System.out.println("Welcome to the List's exercise");
			firstTime = false;
			
		}
		else{
			
			//mostrar todos los elementos separados por coma
			String fullList = "";
			for (int i = 0; i< list.size(); i++) 
			{
				fullList += list.get(i);
				if (i < list.size()-1) fullList += ", ";
			}
			//mostrar cantidad de elementos
			//mostrar si esta vacia
			System.out.println("\nList contents: "
					+ fullList
					+ "\nList size: " + list.size() 
					+"\nList is empty: " + list.isEmpty());
			
			System.out.println("\nChoose an option: "
					+ "\n1)Add element"
					+ "\n2)Remove by index"
					+ "\n3)Remove by reference"
					+ "\n4)Clear list"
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
	
	private void addLogic() {
		boolean option = true;
		boolean option2 = true;
		
		while (option) {
			System.out.println("Enter a String: "); 
			String userInput = scanner.nextLine();
			list.add(userInput);
			
			System.out.println("\nAction succesful");
			
			while(option2) {
				System.out.println("\nDo you want to enter another one? yes/no");
				userInput = scanner.nextLine();
				
				if (userInput.equalsIgnoreCase("yes")) {
					break;
				}
				else if (userInput.equalsIgnoreCase("no")){
					option = false;
					option2 = false;
					currentPhase = 0;
					
				}
				else {
					System.out.println("\nInvalid option. Try agin");
				}
			
				
			}
			
		}
		
	}	
		
		//Pide elementos para agegar por consola
		//Lo agregamos con list.add(elemento)
		//pregunta si agrefar otrro elemento
		//SI: vuelve a lo anterior
		//No: no hace nada 
		//Lo mismo para las demas 
	
	
	private void removeByIndexLogic() {
		boolean option = true;
		boolean option2 = true;
		
		try {
			while (option) {
				if (list.isEmpty()) {
					System.out.println("\nThe list is already empty, you can't remove anything");
					option = false;
					currentPhase = 0; //Volvemos al menu para evitar un bucle infinito
					break;
				
				}
				
				System.out.println("Enter a index: ");
				int index = Integer.parseInt(scanner.nextLine()); //Hay que controlar que el usuario meta un entrada que se pueda convertir a Integer, 
																 //por eso el bloque protegido y el catch con la exception 
				
				if (index <= list.size()-1 && index >= 0) {
					list.remove(index);
					System.out.println("\nAction succesful");
				}
				else {
					System.out.println("\nThe index doesnt exist");
					
				}
				
				while(option2) {
					System.out.println("Do you want to enter another one? yes/no");
					String userInput = scanner.nextLine();
					
					if (userInput.equalsIgnoreCase("yes")) {
						break;
					}
					else if (userInput.equalsIgnoreCase("no")){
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
		catch(NumberFormatException index){
			System.out.println("\nYou can't enter a string, you have to enter an int");
		}
	}
	
	
	private void removeByRefLogic() {
		boolean option = true;
		boolean option2 = true;
		
		while (option) {
			
			if (list.isEmpty()) {
				System.out.println("\nThe list is already empty, you can't remove anything");
				option = false;
				currentPhase = 0; //Volvemos al menu para evitar un bucle infinito
				break;
		
			}
			
			System.out.println("Enter a ref: ");
			String ref = scanner.nextLine();
			
			if (list.contains(ref)) {
				list.remove(ref);
				System.out.println("\nAction succesful");
				
			}
			else {
				System.out.println("\nRef doesn´t exist");
			}
			
			while(option2) {
				System.out.println("\nDo you want to enter another one? yes/no");
				String userInput = scanner.nextLine();
				
				if (userInput.equalsIgnoreCase("yes")) {
					break;
				}
				else if (userInput.equalsIgnoreCase("no")){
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
	private void clearLogic() {
		if(list.isEmpty()!= true) {
			list.clear();
			System.out.println("The list was clear");
		}
		else {
			System.out.println("The list is empty, you can't clear it");
		}
		currentPhase = 0;
	}

}