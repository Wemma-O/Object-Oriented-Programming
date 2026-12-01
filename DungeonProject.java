import java.util.Scanner;

public class DungeonProject {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int MAX_POTIONS = 3; 
        String heroName = "Knight";
        int heroHP = 100;
        int potionsLeft = MAX_POTIONS;
        double critMultiplier = 1.5;

        int[] enemyWaveHP = {40, 65, 90};
        String[] inventory = {"Iron Sword", "Health Potion", "Wooden Shield"};

        System.out.println("=== DUNGEON ARENA: WAVE SURVIVAL ===");
        System.out.println("Hero: " + heroName + " | Starting HP: " + heroHP);

        for (int wave = 0; wave < enemyWaveHP.length; wave++) {
            int currentEnemyHP = enemyWaveHP[wave];
            int enemyDamage = 12 + (wave * 5); 

            System.out.println("\n--- Wave " + (wave + 1) + " | Enemy HP: " + currentEnemyHP + " ---");

            while (currentEnemyHP > 0 && heroHP > 0) {
                int action;

                do {
                    System.out.println("\n[Hero HP: " + heroHP + " | Enemy HP: " + currentEnemyHP + " | Potions: " + potionsLeft + "]");
                    System.out.println("Choose Action: (1) Slash  (2) Heavy Crit  (3) Drink Potion  (4) Inspect Bag");
                    System.out.print("> ");
                    action = input.nextInt();

                    if (action < 1 || action > 4) {
                        System.out.println("Invalid command! Choose 1-4.");
                    }
                } while (action < 1 || action > 4);

         
                switch (action) {
                    case 1:
                        int baseDamage = 25;
                        currentEnemyHP -= baseDamage; 
                        System.out.println("You slash the enemy for " + baseDamage + " damage!");
                        break;
                    case 2:
                        int critDamage = (int) (25 * critMultiplier);
                        currentEnemyHP -= critDamage;
                        System.out.println("CRITICAL HIT! You deal " + critDamage + " damage!");
                        break;
                    case 3:

                        if (potionsLeft > 0) {
                            heroHP += 30;
                            if (heroHP > 100) {
                                heroHP = 100; 
                            }
                            potionsLeft--;
                            System.out.println("You drank a potion! HP restored to " + heroHP + ".");
                        } else {
                            System.out.println("No potions left! You wasted your turn.");
                        }
                        break;
                    case 4:
                        System.out.print("Inventory: ");
                        for (int i = 0; i < inventory.length; i++) {
                            System.out.print("[" + inventory[i] + "] ");
                        }
                        System.out.println();
                        continue;
                }

  
                if (currentEnemyHP > 0) {
                    heroHP -= enemyDamage;
                    System.out.println("Enemy strikes back for " + enemyDamage + " damage!");
                } else {
                    System.out.println("Enemy defeated!");
                }
            }
            if (heroHP <= 0) {
                System.out.println("\n=== GAME OVER! You fell on Wave " + (wave + 1) + ". ===");
                break;
            }
        }

        if (heroHP > 0) {
            System.out.println("\n=== VICTORY! All waves cleared with " + heroHP + " HP remaining! ===");
        }

        input.close();
    }
}
