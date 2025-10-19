
/*2. Написать простой класс Телефонный Справочник, который хранит в себе список фамилий и телефонных номеров.
В этот телефонный справочник с помощью метода add() можно добавлять записи, а с помощью методы get() искать
номер телефона по фамилии. Следует учесть, что под одной фамилией может быть несколько телефонов (в случае
 однофамильцев), тогда при запросе такой фамилии должны выводиться все телефоны. Не забыть про использование интерфейса.*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        PhoneBook myPhoneBook = new PhoneBook();
        myPhoneBook.add("Иванова", "Анна", "+7 (921) 123-45-67");
        myPhoneBook.add("Петров", "Алексей", "+7 (921) 234-56-78");
        myPhoneBook.add("Козлов", "Дмитрий", "+7 (921) 456-78-90");
        myPhoneBook.add("Козлов", "Евгений", "+7 (921) 467-28-90");

        System.out.println("Телефонный справочник");

        int action = 1;
        do {
            System.out.println("Что нужно сделать?");
            System.out.print("добавить контакт - 1, найти контакт по фамилии - 2, выход - 0: ");
            System.out.println();
            Scanner sc = new Scanner(System.in);
            action = sc.nextInt();
            sc.nextLine();

            if (action == 1) {
                System.out.print("Введите Фамилию: ");
                String surname = sc.nextLine();

                System.out.print("Введите Имя: ");
                String name = sc.nextLine();

                System.out.print("Введите Номер телефона: ");
                String phoneNumber = sc.nextLine();

                myPhoneBook.add(surname, name, phoneNumber);

                System.out.println("Контакт добавлен ");
                System.out.println();

            }
            else if (action == 2) {
                System.out.print("Введите фамилию: ");
                String surname = sc.nextLine();

                System.out.println("Найденные контакты: ");
                myPhoneBook.get(surname);
                System.out.println();
            }

            else if (action == 0) {
                System.out.print("Завершение программы");
                System.out.println();
            }

            else {
                System.out.println("Неверный ввод");
                System.out.println();
            }
        }
        while (action != 0);
    }
}