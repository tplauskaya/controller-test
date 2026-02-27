package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class ParallelExecutionTest extends BaseTest {

    @Test
    @Description("Verifies that tests run on at least 3 parallel threads")
    public void testParallelExecutionUsesThreeThreads() {
        assertTrue(THREAD_NAMES.size() >= 3,
                "Expected at least 3 threads but got " + THREAD_NAMES.size() + ": " + THREAD_NAMES);
    }
}
