package com.GreenCart.framework.utils;

import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import org.testng.Assert;
import org.testng.asserts.Assertion;

import java.util.Objects;

public final class Verify {

    private Verify() {}

    /** Records the check as an Allure step with expected and actual values, then asserts. */
    public static void assertEquals(Object actual, Object expected, String message) {
        boolean passed = Objects.equals(actual, expected);
        String text = message + " | expected: [" + expected + "], actual: [" + actual + "]";

        Allure.step(text, passed ? Status.PASSED : Status.FAILED);
        Assert.assertEquals(actual, expected, message);
    }

    /** Records the check as an Allure step, then asserts the condition is true. */
    public static void assertTrue(boolean condition, String message) {
        Allure.step(message + " | condition: [" + condition + "]",
                condition ? Status.PASSED : Status.FAILED);
        Assert.assertTrue(condition, message);
    }


    public static void assertContainsText(String actualtext,String expectedText) {
        Assert.assertEquals(actualtext, expectedText);



    }
}