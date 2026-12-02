package com.codified.esword.revelationunsealed;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.MonthDay;

import org.junit.jupiter.api.Test;
import com.codified.esword.util.DateUtils;
import com.codified.esword.util.DateUtils.Operation;

class WithoutWitnessTest {

    @Test
    void determineMonthAndDay_addFromMonthDay_returnsFeb4() {
        String description = "Act 14:17 Nevertheless he left not himself without witness, G267 in that he did "
                + "good, and gave us rain from heaven, and fruitful seasons, filling our hearts with food and gladness.";
        assertEquals("February 4",
                DateUtils.determineMonthAndDay(MonthDay.of(5, 13), Operation.ADD, 267, description));
    }
}
