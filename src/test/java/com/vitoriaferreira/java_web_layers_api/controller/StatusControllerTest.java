package com.vitoriaferreira.java_web_layers_api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class StatusControllerTest {
    @Test
    void ReturnStatusApi() {
        StatusController controller = new StatusController();
        String result = controller.status();
        assertEquals("API no ar", result);
    }

}
