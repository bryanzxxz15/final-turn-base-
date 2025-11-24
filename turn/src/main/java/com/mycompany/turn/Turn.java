/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.turn;

/**
 *
 * @author admin
 */
import java.util.Scanner;
import java.util.Random;
public class Turn {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        char again;

        do {
            String heroName;
            int heroHP = 100;

            System.out.println("==== Welcome to Legends of the Last Hero ====");
            System.out.print("Enter your hero name: ");
            heroName = sc.nextLine();

            String[] monsters = {"Goblin", "Orc", "Troll", "Dragon Boss"};
            int[] monstersHPs = {70, 90, 120, 150};

            int choice, damage;
            boolean defend;

            for (int m = 0; m < monsters.length; m++) {

                int monsterHP = monstersHPs[m];
                System.out.println("\nA wild " + monsters[m] + " appears!!");
                System.out.println("-----------------------------------");

                while (heroHP > 0 && monsterHP > 0) {
                    defend = false;

                    System.out.println("\n" + heroName + " HP: " + heroHP + " | " + monsters[m] + " HP: " + monsterHP);
                    System.out.println("[1] Attack");
                    System.out.println("[2] Heal");
                    System.out.println("[3] Defend");
                    System.out.print("Choose your action: ");
                    choice = sc.nextInt();
                    sc.nextLine();

                    //hero 
                    switch (choice) {
                        case 1:
                            damage = rand.nextInt(15) + 5;
                            System.out.println("\n-----------------");
                            System.out.println(heroName + " attacks and deals " + damage + " damage!");
                            System.out.println("-----------------");
                            monsterHP -= damage;
                            break;

                        case 2:
                            damage = rand.nextInt(10) + 10;
                            heroHP += damage;
                            if (heroHP > 100) heroHP = 100;
                            System.out.println("\n-----------------");
                            System.out.println(heroName + " heals for " + damage + " HP!");
                            System.out.println("-----------------");
                            break;

                        case 3:
                            defend = true;
                            System.out.println("\n-----------------");
                            System.out.println(heroName + " prepares to defend!");
                            System.out.println("-----------------");
                            break;

                        default:
                            System.out.println("\n-----------------");
                            System.out.println("Invalid action! You lose your turn!");
                            System.out.println("-----------------");
                    }
                    // monster died
                    if (monsterHP <= 0) {
                        System.out.println("\n" + monsters[m] + " is defeated!");

                        if (m != monsters.length - 1) {
                            System.out.println(heroName + ", prepare for the next battle!");
                        }
                        break;
                    }
                    //monster turn
                    int enemyAction = rand.nextInt(3) + 1;
                    if (enemyAction == 1) {
                        damage = rand.nextInt(12) + 8;
                        if (defend) damage /= 2;

                        heroHP -= damage;
                        System.out.println("\n-----------------");
                        System.out.println(monsters[m] + " attacks and deals " + damage + " damage!");
                        System.out.println("-----------------");
                    } 
                    
                    else if (enemyAction == 2) { 
                        damage = rand.nextInt(8) + 5;
                        monsterHP += damage;
                        if (monsterHP > monstersHPs[m]) monsterHP = monstersHPs[m];

                        System.out.println("\n-----------------");
                        System.out.println(monsters[m] + " heals for " + damage + " HP!");
                        System.out.println("-----------------");
                    } 
                    
                    else { 
                        System.out.println("\n-----------------");
                        System.out.println(monsters[m] + " is guarding!");
                        System.out.println("-----------------");
                    }

                    if (heroHP <= 0) {
                        System.out.println("\n-----------------");
                        System.out.println(heroName + " has fallen...");
                        System.out.println("Game over! You were defeated by " + monsters[m]);
                        break;
                    }
                }
                if (heroHP <= 0) break; 
            } 

            System.out.print("\nDo you want to play again? (y/n): ");
            again = sc.next().trim().toLowerCase().charAt(0);
            sc.nextLine(); 

        } while (again == 'y');

        System.out.println("\nThank you for playing Legends of the Last Hero!!!");
        sc.close();
    }
}