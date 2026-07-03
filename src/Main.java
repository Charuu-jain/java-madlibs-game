import java.util.*;
public class Main {
    public static void main (String [] args){
        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;
        Scanner scanner = new Scanner (System.in);


        System.out.print("enter an adjective(description): ");
        adjective1 = scanner.nextLine();

        System.out.print("enter an noun(a person or animal): ");
        noun1 = scanner.nextLine();

        System.out.print("enter an adjective(description): ");
        adjective2 = scanner.nextLine();

        System.out.print("enter a verb(action ending with ing): ");
        verb1 = scanner.nextLine();

        System.out.print("enter an adjective(description): ");
        adjective3 = scanner.nextLine();

        System.out.println("\n Today i saw a " + adjective1 + " person");
        System.out.println("The moment i saw i knew he was up to something " + noun1 + " were chasing after them");
        System.out.println(noun1 + " were " + adjective2 + " and really stupidly " + verb1 + " that person"+ '.');
        System.out.println("It made me " + adjective3 + " in the morning.");

    }
}