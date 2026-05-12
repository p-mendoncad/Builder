package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CelularBuilderTest {

    @Test
    void deveRetornarExcecaoParaCelularSemProcessador() {
        try {
            CelularBuilder builder = new CelularBuilder();
            builder.setArmazenamento(128)
                    .setBateria(5000)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Processador inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaCelularComProcessadorVazio() {
        try {
            CelularBuilder builder = new CelularBuilder();
            builder.setProcessador("")
                    .setArmazenamento(128)
                    .setBateria(5000)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Processador inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaCelularComArmazenamentoInvalido() {
        try {
            CelularBuilder builder = new CelularBuilder();
            builder.setProcessador("Snapdragon 8 Gen 3")
                    .setArmazenamento(0)
                    .setBateria(5000)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Armazenamento deve ser maior que zero", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaCelularComBateriaInvalida() {
        try {
            CelularBuilder builder = new CelularBuilder();
            builder.setProcessador("Snapdragon 8 Gen 3")
                    .setArmazenamento(256)
                    .setBateria(0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Capacidade de bateria inválida", e.getMessage());
        }
    }

    @Test
    void deveRetornarCelularValido() {
        CelularBuilder builder = new CelularBuilder();
        Celular celular = builder
                .setProcessador("A17 Pro")
                .setGpu("Apple GPU")
                .setMemoriaRam(8)
                .setArmazenamento(512)
                .setCameraFrontal("12MP")
                .setCameraTraseira("48MP")
                .setBateria(4422)
                .setTamanhoTela(6.1)
                .setSistemaOperacional("iOS 17")
                .build();

        assertNotNull(celular);
        assertEquals("A17 Pro", celular.getProcessador());
        assertEquals(512, celular.getArmazenamento());
        assertEquals(4422, celular.getBateria());
        assertEquals(8, celular.getMemoriaRam());
        assertEquals("iOS 17", celular.getSistemaOperacional());
    }
}