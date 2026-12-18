package com.shawarma.tests;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;

@Slf4j
public abstract class BaseTest {

    @BeforeEach
    void logTestStart(TestInfo testInfo) {
        log.info("START: {}", testInfo.getDisplayName());
    }

    @AfterEach
    void logTestEnd(TestInfo testInfo) {
        log.info("FINISH: {}", testInfo.getDisplayName());
    }
}