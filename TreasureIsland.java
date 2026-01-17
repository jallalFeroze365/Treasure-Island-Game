import java.util.Scanner;
import java.util.Random;
public class TreasureIsland {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
Random random = new Random();
boolean keepPlaying = true;
while (keepPlaying) {
int treasureLocation = random.nextInt(200) + 1;
int attempts = 8;
boolean found = false;
System.out.println("\n--- Welcome to Treasure Island! ---");
System.out.println("I've hidden a treasure between 1 and 200.");
System.out.println("You have 8 attempts to find it.");
for (int i = 1; i <= attempts; i++) {
System.out.print("Attempt " + i + ": Enter your guess: ");
int guess = input.nextInt();
if (guess < 1 || guess > 200) {
System.out.println("Invalid! Stay between 1 and 200.");
continue;
}
if (guess == treasureLocation) {
System.out.println("Congratulations! You found it!");
found = true;
break;
} else if (guess < treasureLocation) {
System.out.println("Hint: The treasure is farther North (higher).");
} else {
System.out.println("Hint: The treasure is farther South (lower).");
}
}
if (!found) {
System.out.println("Out of turns! The treasure was at " + treasureLocation);
}
System.out.print("\nDo you want to play again? (y/n): ");
char choice = input.next().toLowerCase().charAt(0);            
if (choice != 'y') {
keepPlaying = false; 
}
}
System.out.println("Thanks for playing! Goodbye.");
}
}