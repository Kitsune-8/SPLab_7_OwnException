import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

// Собственное исключение для игры в кальмара
class SquidGameException extends Exception {
    public SquidGameException(String message) {
        super(message);
    }
}
class OwnException {
    private static final List<String> characters = new ArrayList<>();
    static {
        characters.add("Сон Ки Хун (№456)");
        characters.add("Чо Сан У (№218)");
        characters.add("Кан Сэ Бёк (№067)");
        characters.add("Хван Ин Хо");
        characters.add("Хван Джун Хо (полицейский)");
        characters.add("Фронтмен");
        characters.add("Солдат");
        characters.add("Сэ Ми");
        characters.add("Кан Дэ Хо");
        characters.add("Ли Мён Ги");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n ДОБРО ПОЖАЛОВАТЬ В ИГРУ!");
        showCharacters();

        try {
            System.out.print("\n Введите номер вашего любимого персонажа (1-" + characters.size() + "): ");
            int choice = scanner.nextInt();
            checkFavoriteCharacter(choice);

        } catch (SquidGameException e) {
            System.out.println("❌ " + e.getMessage());
            System.out.println("Нарушены правила игры! Вы выбыли! \uD83D\uDD2B");
        } catch (InputMismatchException e) {
            System.out.println("❌ Ошибка: Введите число от 1 до " + characters.size() + "!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("❌ Ошибка: Персонажа с таким номером не существует!");
        } finally {
            scanner.close();
            System.out.println("\n Игра окончена!");
        }
    }

    private static void showCharacters() {
        System.out.println("\n СПИСОК ОСНОВНЫХ ПЕРСОНАЖЕЙ СЕРИАЛА 'Squid Game':");
           for (int i = 0; i < characters.size(); i++) {
            System.out.println((i + 1) + ". " + characters.get(i));
        }
    }

    private static void checkFavoriteCharacter(int choice) throws SquidGameException {
        if (choice < 1 || choice > characters.size()) {
            throw new SquidGameException("Неверный номер персонажа!");
        }

        String chosenCharacter = characters.get(choice - 1);
        System.out.println("\n Ваш выбор: " + chosenCharacter);

        if (choice != 5) {
            throw new SquidGameException(
                    "ОШИБОЧНЫЙ ВЫБОР! '" + chosenCharacter + "' не может быть вашим любимчиком!\n" +
                            "Единственный правильный выбор - Хван Джун Хо!"
            );
        } else {
            System.out.println("💖 ПРАВИЛЬНО! Хван Джун Хо - лучший персонаж! 💖");
            System.out.println("Рисковал жизнью, чтобы раскрыть тайну игры.");
            System.out.println("Настоящий герой, который не боится опасностей.");
        }
    }
}