package JavaPositiveOrNegativeNumbers; // project made in eclipse
import java.util.Scanner;// imported scanner class

public class PositiveOrNegativeNumbers {// public class 'PositiveOrNegativeNumbers' made

	public static void main(String[] args) {// reads, runs & executes code
	Scanner input = new Scanner(System.in); // object 'input' created, (System.in) allows keyboard use
	
	System.out.print("Please input a number: "); // display text
	int number = input.nextInt(); // reads in the integer value and stored it in variable 'number'

	input.close(); // close the scanner
	
	if(number<0) { // if statement set, if number less than 0
		System.out.print(number + " is a negative number");// display text
	}else {
		System.out.print(number + " is a positive number");// if more than 0, display text
	}
	
	}

}

//result:
//Please input a number: 5
//5 is a positive number