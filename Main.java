import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello and welcome!");

        System.out.println("Enter your hero name!");
        String name = scanner.nextLine();

        System.out.println("Enter the number of victories the hero has: ");
        int wins = scanner.nextInt();

        System.out.println("Enter the number of defeats the hero has: ");
        int loses = scanner.nextInt();

        int winsbalance = wins - loses;

        String level;

        if (winsbalance == 10){
            level = "iron";

        } else if (winsbalance == 20){
            level = "Bronze";

        } else if (winsbalance == 50){
            level = "Silver";

        } else if (winsbalance == 80){
            level = "Gold";

        } else if (winsbalance == 90){
            level = "Diamond";

        } else if (winsbalance == 100){
            level = "Ascending";

        } else {
            level = "Immortal";
        }

        System.out.println("The Hero named: " + name + " is at the level of " + level + " and has " + winsbalance + " win-loss ratio. ");

        scanner.close();
    }
}