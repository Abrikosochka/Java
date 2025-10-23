import classes.AppRegAuth;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppRegAuth app = new AppRegAuth("users.json");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Система ===");
            System.out.println("1. Регистрация");
            System.out.println("2. Вход");
            System.out.println("3. Показать всех");
            System.out.println("4. Выход");
            System.out.print("Выберите: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Логин: ");
                    String regLogin = scanner.nextLine();
                    System.out.print("Пароль: ");
                    String regPassword = scanner.nextLine();
                    app.registr(regLogin, regPassword);
                    break;
                
                case 2:
                    System.out.print("Логин: ");
                    String authLogin = scanner.nextLine();
                    System.out.print("Пароль: ");
                    String authPassword = scanner.nextLine();
                    app.auth(authLogin, authPassword);
                    break;
                
                case 3:
                    app.showAllUsers();
                    break;
                case 4:
                    System.out.println("До свидания!");
                    scanner.close();
                    return;
                
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }
}