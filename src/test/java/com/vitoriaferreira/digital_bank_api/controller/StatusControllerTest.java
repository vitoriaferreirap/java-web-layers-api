package com.vitoriaferreira.digital_bank_api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.vitoriaferreira.digital_bank_api.controller.StatusController;

public class StatusControllerTest {
    @Test
    void ReturnStatusApi() {
        StatusController controller = new StatusController();
        String result = controller.status();
        assertEquals("API no ar", result);
    }

}
