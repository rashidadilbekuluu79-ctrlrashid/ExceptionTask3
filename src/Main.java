import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cylinder cylinder = new Cylinder();
        Parallelepiped parallelepiped = new Parallelepiped();

        System.out.println("Программа для вычисления объём и плошать: ");
        boolean tumbler = true;
        while (tumbler) {
            try {


                System.out.println("-Выбери Действия-" +
                        "\n1. для вычисления объём цилиндра; " +
                        "\n2. для вычисления плошать цилиндра; " +
                        "\n3. для вычисления объём параллелепипеда; " +
                        "\n4. для вычисления плошать параллелепипеда; " +
                        "\n0. Выйти.");
                System.out.print("Выбор действия: ");
                int number = scanner.nextInt();
                scanner.nextLine();

                switch (number) {
                    case 1: {
                        System.out.print("Ведите радиус цилиндра; ");
                        double radius = Main.CheckZero(scanner);
                        System.out.print("Ведите высоту цилиндра; ");
                        double height = Main.CheckZero(scanner);
                        System.out.println(cylinder.volumeCylinder(radius, height));
                        break;
                    }
                    case 2: {
                        System.out.print("Ведите радиус цилиндра; ");
                        double radius = Main.CheckZero(scanner);
                        System.out.print("Ведите высоту цилиндра; ");
                        double height = Main.CheckZero(scanner);
                        System.out.println(cylinder.areaCylinder(radius, height));
                        break;
                    }
                    case 3: {
                        System.out.print("Ведите высоту параллелепипеда; ");
                        double height = Main.CheckZero(scanner);
                        System.out.print("Ведите длину параллелепипеда; ");
                        double length = Main.CheckZero(scanner);
                        System.out.print("Ведите ширину параллелепипеда; ");
                        double width = Main.CheckZero(scanner);
                        System.out.println(parallelepiped.volumeParallelepiped(height, length, width));
                        break;
                    }
                    case 4: {
                        System.out.print("Ведите высоту параллелепипеда; ");
                        double height = Main.CheckZero(scanner);
                        System.out.print("Ведите длину параллелепипеда; ");
                        double length = Main.CheckZero(scanner);
                        System.out.print("Ведите ширину параллелепипеда; ");
                        double width = Main.CheckZero(scanner);
                        System.out.println(parallelepiped.areaParallelepiped(height, length, width));
                        break;
                    }
                    case 0: {
                        tumbler = false;
                        System.out.println("Программа завершён. ");
                        break;
                    }
                    default:
                        System.out.println("Ведено не правильное число! ");
                        break;

                }

            } catch (InputMismatchException e) {
                System.out.println("Ведите число! ");
            } catch (ExceptionHandling e) {
                System.out.println("Ошибка " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Не учтённый ошибка! ");
            }
        }

    }

    public static double CheckZero(Scanner scanner) throws ExceptionHandling {
        if (!scanner.hasNextDouble()) {
            throw new InputMismatchException();
        }
        double number = scanner.nextDouble();
        if (number < 0) {
            throw new ExceptionHandling("Ведите положительное число! ");
        }
        return number;
    }
}