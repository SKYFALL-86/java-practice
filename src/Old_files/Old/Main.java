/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//public class Main {
//    public static void main(String[] args) {
//        // Здесь пишется код
//        System.out.println("Привет! Я изучаю Java.");
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//public class Main {
//    public static void main(String[] args) {
//        int a = 10; // создали переменную a и записали в неё 10
//        int b = 5;  // создали переменную b и записали в неё 5
//
//        int sum = a + b; // складываем и сохраняем в sum
//
//        System.out.println("Результат сложения: " + sum); // Выведет: Результат сложения: 15
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//public class Main {
//    public static void main(String[] args) {
//        int a = 20, b = 4;
//        int sum = a * b;
//        System.out.println("Результат умножения = " + sum);
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
// //        System.out.println("Choose a language.\n'EN'\n'RU'\n'UKR'");
//        System.out.print("'EN' Enter the first number.\n'RU' Введите первое число.\n'UKR' Введіть перше число:\n> ");
//        float firstnum = input.nextFloat();
//        System.out.print("'EN' Enter the second number.\n'RU' Введите второе число.\n'UKR' Введіть друге число:\n> ");
//        float secondnum = input.nextFloat();
//        System.out.print("'EN' Choose type of action.\n'RU' Выберете тип действия.\n'UKR' Виберіть тип дії:\n1. 'plus'\n2. 'minus'\n3. 'add'\n4. 'subtract'.\n> ");
//        int choice = input.nextInt();
//        input.close();
//        float result;
//        if (choice == 1) {
//            result = firstnum + secondnum;
//            System.out.print("'EN' Result.\n'RU' Результат.\n'UKR' Результат:\n'" + firstnum + " + " + secondnum + "' = " + result);
//        } else if (choice == 2) {
//            result = firstnum - secondnum;
//            System.out.print("'EN' Result.\n'RU' Результат.\n'UKR' Результат:\n'" + firstnum + " - " + secondnum + "' = " + result);
//        } else if (choice == 3) {
//            result = firstnum * secondnum;
//            System.out.print("'EN' Result.\n'RU' Результат.\n'UKR' Результат:\n'" + firstnum + " * " + secondnum + "' = " + result);
//        } else if (choice == 4) {
//            result = firstnum / secondnum;
//            System.out.print("'EN' Result.\n'RU' Результат.\n'UKR' Результат:\n'" + firstnum + " / " + secondnum + "' = " + result);
//        } else {
//            System.out.println("Invalid choice.");
//        }
//        System.out.println("\n'EN' Shutdown a programme.\n'RU' Завершение программы.\n'UKR' Закінчення программки.");
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("'EN' Enter the first number.\n'RU' Введите первое число:\n> ");
//        float firstnum = input.nextFloat();
//
//        System.out.print("'EN' Enter the second number.\n'RU' Введите второе число:\n> ");
//        float secondnum = input.nextFloat();
//
//        System.out.print("'EN' Choose type of action.\n'RU' Выберите тип действия:\n" +
//                "1. plus\n2. minus\n3. multiply\n4. divide\n> ");
//        int choice = input.nextInt();
//
//        float result;
//        if (choice == 1) {
//            result = firstnum + secondnum;
//            System.out.println("Result: " + firstnum + " + " + secondnum + " = " + result);
//        } else if (choice == 2) {
//            result = firstnum - secondnum;
//            System.out.println("Result: " + firstnum + " - " + secondnum + " = " + result);
//        } else if (choice == 3) {
//            result = firstnum * secondnum;
//            System.out.println("Result: " + firstnum + " * " + secondnum + " = " + result);
//        } else if (choice == 4) {
//            if (secondnum == 0) {
//                System.out.println("Error: Division by zero! / Ошибка: Деление на ноль!");
//            } else {
//                result = firstnum / secondnum;
//                System.out.println("Result: " + firstnum + " / " + secondnum + " = " + result);
//            }
//        } else {
//            System.out.println("Invalid choice. / Неверный выбор.");
//        }
//
//        input.close();
//        System.out.println("\n'EN' Program shutdown.\n'RU' Завершение программы.");
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//int i=1;
//        while(i<=5){
//        System.out.println("Число: "+i);
//        i++; // увеличиваем i на 1, чтобы цикл не стал бесконечным
//        }
//
//        for(int i=1;i<=5;i++){
//        System.out.println("Итерация №"+i);
//        }
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//public class Main {
//    public static void main(String[] args) {
//        int a = 0, b = 0, result_while = 0, result_for = 0, i = 0;
//        System.out.println("-----------------------------------------------------");
//        while (i <= 20) {
//            System.out.println("Iteration while №: " + i);
//            if (a % 2 == 0) {
//                result_while = a;
//                System.out.println("Result: " + result_while);
//            }
//            System.out.println("-----------------------------------------------------");
//            i++;
//            a++;
//        }
//        for (int y = 0; y <= 20; y++) {
//            System.out.println("Iteration for №: " + y);
//            if (b % 2 == 0) {
//                result_for = b;
//                System.out.println("Result: " + result_for);
//            }
//            b++;
//            System.out.println("-----------------------------------------------------");
//        }
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        System.out.println("--- Использование цикла while ---");
//        int sumWhile = 0;
//        int i = 1;
//        while (i <= 20) {
//            if (i % 2 == 0) {
//                sumWhile += i; // накапливаем сумму четных чисел
//            }
//            i++;
//        }
//        System.out.println("Сумма четных чисел от 1 до 20 (через while): " + sumWhile);
//
//        System.out.println("-----------------------------------");
//
//        System.out.println("--- Использование цикла for ---");
//        int sumFor = 0;
//        for (int y = 1; y <= 20; y++) {
//            if (y % 2 == 0) {
//                sumFor += y; // накапливаем сумму четных чисел
//            }
//        }
//        System.out.println("Сумма четных чисел от 1 до 20 (через for): " + sumFor);
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//public class Main {
//    public static void main(String[] args) {
//        // Создаем массив на 5 элементов
//        int[] numbers = new int[5];
//
//        // Заполняем элементы по индексам (индексация начинается с 0!)
//        numbers[0] = 10;
//        numbers[1] = 20;
//        numbers[2] = 30;
//        numbers[3] = 40;
//        numbers[4] = 50;
//
//        // Выводим элемент с индексом 2
//        System.out.println("Элемент под индексом 2: " + numbers[2]); // Выведет 30
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Arrays;
//public class Main {
//    public static void main(String[] args) {
//        int[] numbers = new int[]{3, 15, 7, 22, 9};
//        int max = numbers[0];
//
//        System.out.println("-----------------------------------");
//        System.out.println("Matrix:\n>" + Arrays.toString(numbers));
//
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] > max) {
//                max = numbers[i];
//            }
//        }
//
//        System.out.println("-----------------------------------");
//        System.out.println("Max number:\n>" + max);
//        System.out.println("-----------------------------------");
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//public class Main {
//
//    // Объявление метода
//    // public static — модификаторы доступа
//    // int — тип возвращаемого значения (void, если ничего не возвращает)
//    // sumNumbers — название метода
//    // (int a, int b) — параметры (аргументы), которые принимает метод
//    public static int sumNumbers(int a, int intB) {
//        int result = a + intB;
//        return result; // Возвращаем результат наружу
//    }
//
//    public static void main(String[] args) {
//        // Вызываем наш метод и сохраняем результат в переменную
//        int total = sumNumbers(10, 20);
//        System.out.println("Результат: " + total); // Выведет 30
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Scanner;
//
//public class Main {
//    public static boolean isEven(int number) {
//        System.out.println("-----------------------------------");
//        System.out.println("Checking if '" + number + "' is even:\n> " + number + " % 2 == 0.");
//        boolean isTrue = true;
//        if (number % 2 == 0) {
//            System.out.println("\nThe number " + number + " is even.");
//            return isTrue;
//        } else {
//            System.out.println("\nThe number " + number + " is not even.");
//            isTrue = false;
//            return isTrue;
//        }
//    }
//
//    public static void main(String[] args) {
//        System.out.println("--- Program of checking is number even ---\n\t\t\tProgram started.\n------------------------------------------");
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a number:\n> ");
//        boolean answer = isEven(input.nextInt());
//        input.close();
//        System.out.println("------------------------------------------");
//        System.out.println("Answer:\n> " + answer);
//        System.out.println("\n------------------------------------------\nProgram shutdown.\n------------------------------------------");
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Arrays;
//
//public class Main {
//    public static int findMin(int[] arr) {
//        int min = arr[0];
//        System.out.println("Searching for the min number from this array:\n> " + Arrays.toString(arr));
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] < min) {
//                min = arr[i];
//            }
//        }
//        return min;
//    }
//
//    public static void main(String[] args) {
//        System.out.println("\n--------------------------------------------------\n------- Program of searching a min number  -------" +
//        "\n--------------------------------------------------\n\t\t\t\tProgram started.\n--------------------------------------------------");
//        int result = findMin(new int[]{12, 5, 27, 3, 19});
//        System.out.println("--------------------------------------------------");
//        System.out.println("The minimal number is:\n> " + result);
//        System.out.println("--------------------------------------------------\n\t\t\t\tProgram shutdown.\n--------------------------------------------------");
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Arrays;
//
//public class Main {
//    public static int sumMatrix(int[][] matrix) {
//        int sum = 0;
//        for (int i = 0; i < matrix.length; i++) {
//            for (int j = 0; j < matrix[i].length; j++) {
//                sum += matrix[i][j];
//            }
//        }
//        return sum;
//    }
//
//    public static void main(String[] args) {
//        int[][] matrix = new int[][]{{1, 2, 3,}, {4, 5, 6}};
//        System.out.println("Sum of matrix:\n> " + sumMatrix(matrix));
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Arrays;
//
//public class Main {
//    public static int countEvenNumbers(int[] arr) {
//        int count = 0;
//        System.out.println("Найденные четные числа:");
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                count++;
//                System.out.println("> " + arr[i]);
//            }
//        }
//        System.out.println("--------------------------------------------------");
//        return count;
//    }
//
//    public static void main(String[] args) {
//        System.out.println();
//        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        System.out.println("--------------------------------------------------");
//        System.out.println("Массив данных:\n> " + Arrays.toString(arr));
//        System.out.println("--------------------------------------------------");
//        System.out.println("Сумма найденные четных чисел:\n> " + countEvenNumbers(arr));
//        System.out.println("--------------------------------------------------");
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.Arrays;
//
//public class Main {
//    public static int[] filterEvenNumbers(int[] arr) {
//        // Шаг 1: Считаем, сколько четных чисел в массиве
//        int count = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                count++;
//            }
//        }
//
//        // Шаг 2: Создаем новый массив точно такого размера, сколько нашлось четных чисел
//        int[] result = new int[count];
//
//        // Шаг 3: Заполняем новый массив
//        int index = 0; // индекс для нового массива
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                result[index] = arr[i]; // записываем четное число
//                index++; // сдвигаем индекс для следующего элемента
//            }
//        }
//
//        return result; // возвращаем готовый массив
//    }
//
//    public static void main(String[] args) {
//        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int[] evenArray = filterEvenNumbers(arr);
//
//        System.out.println("Исходный массив: " + Arrays.toString(arr));
//        System.out.println("Отфильтрованные четные числа: " + Arrays.toString(evenArray));
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.ArrayList;
//import java.util.Arrays;
//
//public class Main {
//    // Метод возвращает ArrayList вместо обычного массива
//    public static ArrayList<Integer> filterEvenNumbers(int[] arr) {
//        // Создаем динамический список
//        ArrayList<Integer> evenList = new ArrayList<>();
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                // Метод add() автоматически добавляет элемент и расширяет список
//                evenList.add(arr[i]);
//            }
//        }
//
//        return evenList;
//    }
//
//    public static void main(String[] args) {
//        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//
//        System.out.println("Исходный массив: " + Arrays.toString(arr));
//        System.out.println("Четные числа (ArrayList): " + filterEvenNumbers(arr));
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.ArrayList;
//import java.util.Arrays;
//
//public class Main {
//    public static double calculateAverage(int[] arr) {
//        ArrayList<Integer> averageNum = new ArrayList<>();
//        double sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            sum += arr[i];
//        }
//        return sum / arr.length;
//    }
//
//    public static ArrayList<Integer> findAboveAverage(int[] arr) {
//        double avg = calculateAverage(arr);
//        ArrayList<Integer> resultList = new ArrayList<>();
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > avg) {
//                resultList.add(arr[i]);
//            }
//        }
//        return resultList;
//    }
//
//    public static void main(String[] args) {
//        int[] arr = new int[]{10, 15, 8, 22, 35, 4, 19};
//        System.out.println("\nИсходный массив:\n> " + Arrays.toString(arr));
//        System.out.println("\nСреднее арифметическое:\n> " + calculateAverage(arr));
//        System.out.println("\nМассив чисел превышающий среднее арифметическое:\n> " + findAboveAverage(arr));
//
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.ArrayList;
//import java.util.Arrays;
//
//public class Main {
//    public static ArrayList<Integer> filterByThreshold(int[] arr, int threshold) {
//        ArrayList<Integer> list = new ArrayList<>();
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > threshold) {
//                list.add(arr[i]);
//            }
//        }
//        return list;
//    }
//
//    public static void main(String[] args) {
//        int[] arr = new int[]{5, 12, 18, 3, 25, 7, 30};
//        int threshold = 10;
//        System.out.println("\nИсходный массив данных:\n> " + Arrays.toString(arr) + "\n\nПороговое значение:\n> " + threshold + "\n\nОтфильтрованный массив:\n> " + filterByThreshold(arr, threshold));
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.Arrays;
//
//public class Main {
//    public static ArrayList<Integer> getPassingGrades(ArrayList<Integer> grades) {
//        ArrayList<Integer> passingGrades = new ArrayList<>();
//        for (int i = 0; i < grades.size(); i++) {
//            if (grades.get(i) >= 4) {
//                passingGrades.add(grades.get(i));
//            }
//        }
//        return passingGrades;
//    }
//
//    public static double calculateAverageGrade(ArrayList<Integer> grades) {
//        double sum = 0;
//        for (int i = 0; i < grades.size(); i++) {
//            sum += grades.get(i);
//        }
//        return sum / grades.size();
//    }
//
//    public static void main(String[] args) throws IOException {
/// /        int[] grades = new int[]{3, 5, 4, 2, 6, 4};
//        ArrayList<Integer> grades = new ArrayList<>();
//        grades.add(3);
//        grades.add(5);
//        grades.add(4);
//        grades.add(2);
//        grades.add(6);
//        grades.add(4);
//        System.out.println("\nВсе оценки:\n> " + grades);
//        System.out.println("\nПроходные оценки:\n> " + getPassingGrades(grades));
//        System.out.println("\nСредний балл:\n> " + calculateAverageGrade(grades));
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.ArrayList;
//
//class Student {
//    // 1. Атрибуты (поля) класса
//    String name;
//    ArrayList<Integer> grades;
//
//    // 2. Конструктор для инициализации объекта
//    public Student(String studentName, ArrayList<Integer> studentGrades) {
//        name = studentName;
//        grades = studentGrades;
//    }
//
//    // 3. Метод для вывода информации
//    public void printInfo() {
//        System.out.println("Студент: " + name);
//        System.out.println("Оценки: " + grades);
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        // Создаем список оценок для примера
//        ArrayList<Integer> initialGrades = new ArrayList<>();
//        initialGrades.add(5);
//        initialGrades.add(4);
//        initialGrades.add(6);
//
//        // Создаем объект класса Student через оператор new
//        Student student1 = new Student("Алексей", initialGrades);
//
//        // Вызываем метод объекта
//        student1.printInfo();
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.util.ArrayList;
//
//class Student {
//    String name;
//    ArrayList<Integer> grades;
//
//    // Конструктор
//    public Student(String studentName, ArrayList<Integer> studentGrades) {
//        name = studentName;
//        grades = studentGrades;
//    }
//
//    // Метод вывода информации
//    public void printInfo() {
//        System.out.println("Студент: " + name);
//        System.out.println("Оценки: " + grades);
//    }
//
//    // Допиши этот метод внутри класса Student:
//    public double getAverageGrade() {
//        if (grades.isEmpty()) return 0.0;
//
//        double sum = 0;
//        for (int i = 0; i < grades.size(); i++) {
//            sum += grades.get(i);
//        }
//        return sum / grades.size();
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        ArrayList<Integer> initialGrades = new ArrayList<>();
//        initialGrades.add(5);
//        initialGrades.add(4);
//        initialGrades.add(6);
//
//        Student student1 = new Student("Алексей", initialGrades);
//
//        student1.printInfo();
//
//        // Вызываем новый метод прямо у объекта student1!
//        System.out.println("Средний балл студента: " + student1.getAverageGrade());
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//import java.awt.*;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Date;
//
/// /a) une température
/// /b) une liste de prix (nom de l'article, et le montant en francs et centimes)
/// /c) un triangle dans l'espace
/// /d) une fiche personnelle (nom, prénom, date de naissance, photographie)
/// /e) un ordre d'arrivée d'une course de chevaux
/// /f) une image noir/blanc
/// /
//class Temperature {
//    double temperature = 26.5;
//}
//
//class PriceList {
//    String[] itemName;
//    double[] prise;
//
//    public PriceList(String[] itemName, double[] prise) {
//        this.itemName = itemName;
//        this.prise = prise;
//    }
//}
//
//class Point3D {
//    double x, y, z;
//
//    public Point3D(double x, double y, double z) {
//        this.x = x;
//        this.y = y;
//        this.z = z;
//    }
//}
//
//class Triangle {
//    Point3D p1, p2, p3;
//
//    public Triangle(Point3D p1, Point3D p2, Point3D p3) {
//        this.p1 = p1;
//        this.p2 = p2;
//        this.p3 = p3;
//    }
//}
//
//class UserID {
//    String lastName;
//    String firstName;
//    String birthDate;
//    String gender;
//    String email;
//    String personalID;
//
//    public UserID(String lastName, String firstName, String birthDate, String gender, String email, String personalID) {
//        this.lastName = lastName;
//        this.firstName = firstName;
//        this.birthDate = birthDate;
//        this.gender = gender;
//        this.email = email;
//        this.personalID = personalID;
//    }
//}
//
//class HorseRAcing {
//    String[] ranking;
//
//    public HorseRAcing(String[] ranking) {
//        this.ranking = ranking;
//    }
//
//    public void printRanking() {
//        System.out.println("\nRanking:\n> " + Arrays.toString(ranking));
//    }
//}
//
//class B_W_Image {
//    int[][] BlackAndWhiteImage = new int[160][160];
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Temperature t = new Temperature();
//        System.out.println("\nActual temperature:\n> " + t.temperature + "°C");
//        String[] items = {"Milk", "Orange", "Bread", "Chees"};
//        Double[] prices = {2.50, 0.45, 1.5, 1.25};
//        System.out.println("\nItems:\n> " + items[0] + ", " + items[1] + ", " + items[2] + ", " + items[3] + "." + "\nPrices:\n> " + prices[0] + ", " + prices[1] + ", " + prices[2] + ", " + prices[3] + ". " + " CHF.");
//        String[] horses = {"Thunder", "Lightning", "Spirit", "Shadow"};
//        HorseRAcing race = new HorseRAcing(horses);
//        race.printRanking();
//    }
//}
/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//public class Main {
//    public static void main(String[] args) {
//        char star = '*';
//        int height = 5;
//        for (int i = 1; i <= height; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(star);
//            }
//            System.out.println();
//        }
//    }
//}

/// -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
/// EX1.
//
//import java.util.ArrayList;
//
/// / 1. Создаем класс Product
//class Product {
//    String name;
//    double price;
//
//    // Конструктор
//    public Product(String name, double price) {
//        this.name = name;
//        this.price = price;
//    }
//
//    // Метод для вывода информации о товаре
//    public void printDetails() {
//        System.out.println(name + " — " + price + " CHF");
//    }
//}
//
//public class Main {
//
//    // 3. Статический метод фильтрации (возвращает ArrayList<Product>)
//    public static ArrayList<Product> filterAffordableProducts(ArrayList<Product> products, double maxPrice) {
//        ArrayList<Product> filteredList = new ArrayList<>();
//
//        for (int i = 0; i < products.size(); i++) {
//            Product currentProduct = products.get(i); // получаем товар по индексу
//            if (currentProduct.price <= maxPrice) {    // если цена подходит
//                filteredList.add(currentProduct);      // добавляем в новый список
//            }
//        }
//        return filteredList;
//    }
//
//    public static void main(String[] args) {
//        // 2. Создаем список товаров и наполняем его
//        ArrayList<Product> allProducts = new ArrayList<>();
//        allProducts.add(new Product("Ноутбук", 1200.0));
//        allProducts.add(new Product("Мышь", 25.0));
//        allProducts.add(new Product("Клавиатура", 75.0));
//        allProducts.add(new Product("Кофе", 12.0));
//
//        // Вызываем наш метод фильтрации (оставляем только то, что дешевле или равно 80 CHF)
//        ArrayList<Product> cheapProducts = filterAffordableProducts(allProducts, 80.0);
//
//        System.out.println("Товары по доступной цене:");
//        for (int i = 0; i < cheapProducts.size(); i++) {
//            cheapProducts.get(i).printDetails();
//        }
//    }
//}
/// EX2.
//public class Main {
//    public static void main(String[] args) {
//        char one = '1';
//        char two = '2';
//        char three = '3';
//        char four = '4';
//        int height = 5;
//        for (int i = 1; i <= height; i++) {
//            for (int j = 1; j <= i; j++) {
//                if (i == 1) {
//                    System.out.print(one);
//                } else if (i == 2) {
//                    System.out.print(two);
//                } else if (i == 3) {
//                    System.out.print(three);
//                } else if (i == 4) {
//                    System.out.print(four);
//                }
//            }
//            System.out.println();
//        }
//    }
//}
/// EX3.
//import java.util.Arrays;
//
//public class Main {
//    public static int[] filterEvenNumbers(int[] arr) {
//        // Шаг 1: Считаем, сколько четных чисел в массиве
//        int count = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                count++;
//            }
//        }
//
//        // Шаг 2: Создаем новый массив точно такого размера, сколько нашлось четных чисел
//        int[] result = new int[count];
//
//        // Шаг 3: Заполняем новый массив
//        int index = 0; // индекс для нового массива
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                result[index] = arr[i]; // записываем четное число
//                index++; // сдвигаем индекс для следующего элемента
//            }
//        }
//
//        return result; // возвращаем готовый массив
//    }
//
//    public static void main(String[] args) {
//        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int[] evenArray = filterEvenNumbers(arr);
//
//        System.out.println("Исходный массив: " + Arrays.toString(arr));
//        System.out.println("Отфильтрованные четные числа: " + Arrays.toString(evenArray));
//    }
//}
/*
import java.util.Arrays;

public class Main {
    public static int[] analyzeNumbers(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }
        int[] result = new int[count];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                result[index] = arr[i];
                index++;
            }
            int sum = 0;
            for (int j = 0; j < arr.length; j++) {
                sum += arr[i];
            }
            int max = arr[0];
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] resultNums = analyzeNumbers(arr);
        System.out.println(Arrays.toString(arr));

    }
}
*/
















