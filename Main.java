public class Main {
    public static void main(String[] args) {
        Warrior player = new Warrior("Воин");
        Mage enemy = new Mage("Маг");
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("Игра началась! Воин против Мага.");

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\nВаш ход: 1-Атака, 2-Защита, 3-Способность");
            int choice;
            try {
                choice = sc.nextInt();
                int dmg = player.chooseAction(choice);

                if (dmg >= 0) {
                    enemy.takeDamage(dmg);
                    System.out.println("Вы нанесли " + dmg + " урона Магу.");
                } else {
                    System.out.println("Вы защищаетесь.");
                }

            } catch (Exception e) {
                System.out.println("Введите число от 1 до 3.");
                sc.nextLine();
                continue;
            }

            if (!enemy.isAlive()) break;

            int enemyDmg = (enemy.health <= 30) ? enemy.ability() : enemy.attack();
            System.out.println("Маг наносит " + enemyDmg + " урона.");
            player.takeDamage(enemyDmg);

            System.out.println("Ваше здоровье: " + player.health);
            System.out.println("Здоровье мага: " + enemy.health);
        }

        System.out.println(player.isAlive() ? "Вы победили!" : "Маг победил...");
        sc.close();
    }
}
