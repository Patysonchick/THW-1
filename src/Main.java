import java.util.Scanner;

enum Entities {
    MonsterBig,
    MonsterSmall,
    Castle,
    Hero,
    Null
}

class Hero {
    public int lives;
    public int x;
    public int y;
}

public class Main {
    private static void print_row() {
        System.out.print("+");
        for (int i = 0; i < 5; i++) {
            System.out.print(" -- +");
        }
        System.out.println();
    }

    private static void print_map(Entities[][] entities_map) { // TODO! сделать ссылку, иначе каждый раз копируется карта
        for (int i = 0; i < 5; i++) {
            print_row();
            System.out.print("| ");
            for (int j = 0; j < 5; j++) {
                Entities symbol = entities_map[i][j];
                switch (symbol) {
                    case MonsterBig -> System.out.print("Мб");
                    case MonsterSmall -> System.out.print("Мм");
                    case Castle -> System.out.print("З ");
                    case Hero -> System.out.print("Гг");
                    case Null -> System.out.print("  ");
                }
                System.out.print(" | ");
            }
            System.out.println();
        }
        print_row();
    }

    public static void main(String[] args) {
        Entities[][] entities_map = {
                {Entities.Castle, Entities.MonsterBig, Entities.MonsterBig, Entities.MonsterSmall, Entities.MonsterSmall},
                {Entities.MonsterBig, Entities.MonsterBig, Entities.Null, Entities.MonsterSmall, Entities.MonsterBig},
                {Entities.MonsterSmall, Entities.Null, Entities.MonsterSmall, Entities.Null, Entities.MonsterSmall},
                {Entities.Null, Entities.MonsterBig, Entities.MonsterSmall, Entities.MonsterSmall, Entities.MonsterSmall},
                {Entities.Null, Entities.Null, Entities.Hero, Entities.Null, Entities.Null}
        };

        Hero hero = new Hero();
        hero.lives = 3;
        hero.x = 2;
        hero.y = 4;

        Scanner in = new Scanner(System.in);

        System.out.println("THW-1");
        System.out.println("Введите уровень сложности:");
        int difficulty = in.nextInt();
        System.out.print("\033[H\033[J");
        System.out.flush();

        while ((hero.x != 0 || hero.y != 0) && hero.lives > 0) {
            System.out.print("\033[H\033[J");
            System.out.flush();

            System.out.println("x:" + hero.x + " y:" + hero.y);

            print_map(entities_map);

            System.out.println("\nЖизни " + hero.lives);

            // W - вперёд
            // A - влево
            // S - назад
            // D - вправо
            System.out.println("Введите действие:");

            char action = Character.toLowerCase(in.next().charAt(0));
            // TODO! сделать проверку на дурака, проверять координаты
            System.out.print("Действие: ");
            entities_map[hero.y][hero.x] = Entities.Null;
            switch (action) {
                case 'w':
                    hero.y--;
                    System.out.println("вперёд");
                    break;
                case 'a':
                    hero.x--;
                    System.out.println("влево");
                    break;
                case 's':
                    hero.y++;
                    System.out.println("назад");
                    break;
                case 'd':
                    hero.x++;
                    System.out.println("вправо");
                    break;
                default:
                    System.out.println("Неизвестное действие");
            }
            Entities enemy = entities_map[hero.y][hero.x];
            entities_map[hero.y][hero.x] = Entities.Hero;

            if (enemy != Entities.Null) {
                System.out.print("Загадака: ");
                switch (enemy) {
                    case MonsterBig -> {
                        System.out.print(hero.x + "*" + hero.y + "+" + (difficulty * difficulty + 1) + "=");
                        int res = hero.x * hero.y + difficulty * difficulty + 1;
                        if (in.nextInt() != res) {
                            hero.lives--;
                            System.out.println("-1 жизнь");
                        }
                    }
                    case MonsterSmall -> {
                        System.out.print(hero.x + "+" + hero.y + "=");
                        int res = hero.x + hero.y;
                        if (in.nextInt() != res) {
                            hero.lives--;
                            System.out.println("-1 жизнь");
                        }
                    }
                }

            }
        }

        if (hero.lives <= 0) {
            System.out.print("\033[H\033[J");
            System.out.flush();

            System.out.println("Вы проиграли :(");
        } else {
            System.out.print("\033[H\033[J");
            System.out.flush();

            System.out.println("Вы выйграли!!!");
        }
    }
}