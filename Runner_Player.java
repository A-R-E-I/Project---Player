package javaPack;

import java.util.Scanner;

public class Runner_Player {
    public static void main(String[] args) 
    {
    	Scanner input = new Scanner(System.in);
    	System.out.print("Enter name: ");
		String Name1 = input.nextLine();
		
		System.out.print("Enter another name: ");
		String Name2 = input.nextLine();
		
		System.out.print("Enter x coordinate: ");
		int Xcoor = input.nextInt();
		
		System.out.print("Enter y coordinate: ");
		int Ycoor = input.nextInt();
		
		System.out.print("Enter z coordinate: ");
		int Zcoor = input.nextInt();
		
		System.out.print("Enter amount of health (0-100): ");
		int health = input.nextInt();
		
		System.out.print("Enter Direction (1-6): ");
		int Dir = input.nextInt();
		System.out.print("\n");
		
        player p1 = new player();
        player p2 = new player(Name1, 5, 2, -3);
        player p3 = new player(Name1, Xcoor, Ycoor, Zcoor, health, Dir);
        System.out.println(p1);
        System.out.println();
        System.out.println(p2);
        System.out.println();
        System.out.println(p3);
        System.out.println();
        p1.move(1, 5);
        p2.attack(p1, 10);
        System.out.println("After actions:");
        System.out.println(p1);
        System.out.println();
        System.out.println(p2);
        System.out.println();
        System.out.println("Distance p1 to p3: " + p1.getDistance(p3));
    }
}