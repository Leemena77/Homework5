//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
        System.out.println("Задача 1");
        int clientOS = 0;
        if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для iOS по ссылке");
        }
        {
            System.out.println("Задача 2");
            int clientDeviceYear = 2015;
            clientOS = 0;
            if (clientDeviceYear >= 2015 && clientOS == 0) {
                System.out.println("Установите версию приложения для iOS по ссылке");
            } else if (clientDeviceYear >= 2015 && clientOS == 1) {
                System.out.println("Установите версию приложения для Android по ссылке");
            } else if (clientDeviceYear < 2015 && clientOS == 0) {
                System.out.println("Установите облегчённую версию приложения для iOS по ссылке");
            } else if (clientDeviceYear < 2015 && clientOS == 1) {
                System.out.println("Установите облегчённую версию приложения для Android по ссылке");
            }
            {
                System.out.println("Задача 3");
            }
            int year = 2021;
            if (year > 1584) {
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    System.out.println(year + " год является високосным");
                } else {
                    System.out.println(year + " год не является високосным");
                }
            } else {
                System.out.println("Год должен быть больше 1584");
                System.out.println("Задача 4");
            }
            int deliveryDistance = 95;
            if (deliveryDistance <= 20) {
                System.out.println("Доставка сутки");
            }
            if (deliveryDistance > 20 && deliveryDistance <= 60) {
                System.out.println("Доставка 2 суток");
            }
            if (deliveryDistance > 60 && deliveryDistance <= 100) {
                System.out.println("Доставка 3 суток");
            }
            if (deliveryDistance > 100) {
                System.out.println("Доставки нет");
            }
            {
                System.out.println("Задача 5");
            }
            int monthNumber = 12;
            switch (monthNumber) {
                case 12, 1, 2:
                    System.out.println("Это зима!");
                    break;
                case 6, 7, 8:
                    System.out.println("Это лето");
                    break;
                case 9, 10, 11:
                    System.out.println("Это осень");
                    break;
                case 3, 4, 5:
                    System.out.println("Это весна");
                default:
                    System.out.println("В году всего 12 месяцев");
            }
        }
    }
}
