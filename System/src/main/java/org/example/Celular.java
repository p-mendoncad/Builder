package org.example;

public class Celular {

    private String processador;
    private String gpu;
    private int memoriaRam; // em GB
    private int armazenamento; // em GB
    private String cameraFrontal;
    private String cameraTraseira;
    private int bateria; // em mAh
    private double tamanhoTela; // em polegadas
    private String sistemaOperacional;

    public Celular() {}

    // Getters e Setters
    public String getProcessador() { return processador; }
    public void setProcessador(String processador) { this.processador = processador; }

    public String getGpu() { return gpu; }
    public void setGpu(String gpu) { this.gpu = gpu; }

    public int getMemoriaRam() { return memoriaRam; }
    public void setMemoriaRam(int memoriaRam) { this.memoriaRam = memoriaRam; }

    public int getArmazenamento() { return armazenamento; }
    public void setArmazenamento(int armazenamento) { this.armazenamento = armazenamento; }

    public String getCameraFrontal() { return cameraFrontal; }
    public void setCameraFrontal(String cameraFrontal) { this.cameraFrontal = cameraFrontal; }

    public String getCameraTraseira() { return cameraTraseira; }
    public void setCameraTraseira(String cameraTraseira) { this.cameraTraseira = cameraTraseira; }

    public int getBateria() { return bateria; }
    public void setBateria(int bateria) { this.bateria = bateria; }

    public double getTamanhoTela() { return tamanhoTela; }
    public void setTamanhoTela(double tamanhoTela) { this.tamanhoTela = tamanhoTela; }

    public String getSistemaOperacional() { return sistemaOperacional; }
    public void setSistemaOperacional(String sistemaOperacional) { this.sistemaOperacional = sistemaOperacional; }
}