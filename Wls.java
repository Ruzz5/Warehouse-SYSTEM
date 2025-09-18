package rizz;
import java.awt.*;
import java.util.Scanner;
import java.util.ArrayDeque;

public class Wls {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayDeque<Truck> ArrayDeque= new ArrayDeque<Truck>();
		ArrayDeque<Warehouse> ArrayDequeue= new ArrayDeque<Warehouse>();
		Scanner sc = new Scanner(System.in);
	 //   FIELDS =  ("code", "name", "quantity");
			
		while (true) {
			System.out.println("==Warehouse Loading System==");
			System.out.println("[1] Store Item");
			System.out.println("[2] View Warehouse stack");
			System.out.println("[3] Register arriving truck(enque)");
			System.out.println("[4] View Waiting trucks");
			System.out.println("[5] Load next truck");
			System.out.println("[0] Exit ");
			System.out.println("choose: ");
			int choice;
			 choice = sc.nextInt();
			 switch(choice) {
			 
			System.out.print();
				
				case 1: 
					System.out.println("Enter name: ");
					String name = sc.nextLine();
					System.print.out("Enter code: ");
					int code = sc.nextInt();
					sc.nextLine();
					System.print.out("Enter quantity: ");
					int quantity = sc.nextInt();
					sc.nextLine();
					System.out.println("added", name, code, quantity);
					break;	
				
				case 2: 
					
					WarehouseStack.forEach(System.out:: print);
					break;	
				
				case 3:
					System.out.println("Enter Truck Plate: ");
					String plate = sc.nextLine();
					System.out.println("Driver name: ");
					String name1 = sc.nextLine();
					System.out.print("Registered:", plate, name1);       		
					break;
				
				case 4: 
					break;
					
				
				case 5: 
					if(Truck.isEmpty() || Warehouse.isEmpty()) {
					System.out.println("Empty");				
					return;
					
					}
					break;
				default:
					System.out.println("Inavlid input");
		}
		
		}
	}
}

