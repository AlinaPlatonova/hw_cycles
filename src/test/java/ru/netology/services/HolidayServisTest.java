package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class HolidayServisTest {

    @ParameterizedTest
    @CsvFileSource(files ="src/test/resources/holiday.csv")

    public void testCalculateRestMonths(int expected, int income, int expenses, int threshold) {
        HolidayServis service = new HolidayServis();

        //int expected = 3;
        int actual = service.calculateRestMonths(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);

    }
}