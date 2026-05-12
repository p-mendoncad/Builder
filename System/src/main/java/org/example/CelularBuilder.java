package org.example;

public class CelularBuilder {

    private Celular celular;

    public CelularBuilder() {
        celular = new Celular();
    }

    public Celular build() {
        if (celular.getProcessador() == null || celular.getProcessador().isEmpty()) {
            throw new IllegalArgumentException("Processador inválido");
        }
        if (celular.getArmazenamento() <= 0) {
            throw new IllegalArgumentException("Armazenamento deve ser maior que zero");
        }
        if (celular.getBateria() <= 0) {
            throw new IllegalArgumentException("Capacidade de bateria inválida");
        }
        return celular;
    }

    public CelularBuilder setProcessador(String processador) {
        celular.setProcessador(processador);
        return this;
    }

    public CelularBuilder setGpu(String gpu) {
        celular.setGpu(gpu);
        return this;
    }

    public CelularBuilder setMemoriaRam(int memoriaRam) {
        celular.setMemoriaRam(memoriaRam);
        return this;
    }

    public CelularBuilder setArmazenamento(int armazenamento) {
        celular.setArmazenamento(armazenamento);
        return this;
    }

    public CelularBuilder setCameraFrontal(String cameraFrontal) {
        celular.setCameraFrontal(cameraFrontal);
        return this;
    }

    public CelularBuilder setCameraTraseira(String cameraTraseira) {
        celular.setCameraTraseira(cameraTraseira);
        return this;
    }

    public CelularBuilder setBateria(int bateria) {
        celular.setBateria(bateria);
        return this;
    }

    public CelularBuilder setTamanhoTela(double tamanhoTela) {
        celular.setTamanhoTela(tamanhoTela);
        return this;
    }

    public CelularBuilder setSistemaOperacional(String sistemaOperacional) {
        celular.setSistemaOperacional(sistemaOperacional);
        return this;
    }
}