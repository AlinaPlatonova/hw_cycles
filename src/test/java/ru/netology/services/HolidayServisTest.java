package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class HolidayServisTest {

    @Test
    public void testCalculateRestMonths() {
        HolidayServis service = new HolidayServis();

        int expected = 3;
        int actual = service.calculateRestMonths(10, 3, 20);

        Assertions.assertEquals(expected, actual);

    }


    @Test
    public void testCalculateRestMonthsMoreIncome() {
        HolidayServis service = new HolidayServis();

        int expected = 2;
        int actual = service.calculateRestMonths(100, 60, 150);

        Assertions.assertEquals(expected, actual);

    }
}