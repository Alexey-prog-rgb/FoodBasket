package org.example;

import java.util.Scanner;

//TIP Для <b>запуска</b> кода нажмите <shortcut actionId="Run"/> или
// щелкните значок <icon src="AllIcons.Actions.Execute"/> в боковой области.
public class Main {
    private static final String[] foodName = {"Хлеб", "Молоко", "Сыр", "Гречневая крупа" };
    private static final int[] foodPrice = {50, 50, 200, 80};

    public static void printMenu(){
        System.out.println("Список продуктов / цена (руб.): ");
        for(int i = 0; i < foodName.length; i++){
            System.out.printf("%d. %s / %d\n", i, foodName[i], foodPrice[i]);
        }
    }

    public static void main(String[] args) {

        int[] foodCount = {0, 0, 0, 0};

        Scanner scan = new Scanner(System.in);
        String input = "";
        printMenu();
        while (true) {
            System.out.print("Введите № продукта и его количество (или end для подсчёта стоимости)    : ");
            input = scan.nextLine();
                if(input.equals("end")){
                    break;
                }
            String[] data = input.split(" ");
            int n = Integer.parseInt(data[0]);
            int count = Integer.parseInt(data[1]);
                foodCount[n] += count;
        }
        int price = 0;
        for(int i = 0; i < foodCount.length; i++){
            price += foodCount[i] * foodPrice[i];
        }
        System.out.println("Стоимость продуктовой корзины : " + price);
    }
}