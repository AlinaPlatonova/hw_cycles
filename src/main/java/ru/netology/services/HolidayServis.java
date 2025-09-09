package ru.netology.services;

public class HolidayServis {

    public int calculateRestMonths(int income, int expenses, int threshold) {
        int money = 0; // изначальная сумма денег
        int restMonths = 0; // счетчик месяцев отдыха

        for (int month = 1; month <= 12; month++) {
            if (money >= threshold) {
                // Отдых
                money = money - expenses; // обязательные траты
                money = money / 3; // траты на отдых
                restMonths++; // увеличиваем счетчик месяцев отдыха
            } else {
                // Работа
                money = money + income; // доход от работы
                money = money - expenses; // обязательные траты
            }
        }

        return restMonths;
    }
}