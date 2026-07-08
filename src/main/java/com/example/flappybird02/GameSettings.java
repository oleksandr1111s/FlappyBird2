package com.example.flappybird02;
public class GameSettings {
    private double pipeSpeed = 0.2;
    private static GameSettings instance;
    private GameSettings() {
    }
    public static GameSettings getInstance(){
        if (instance == null)
            instance = new GameSettings();
        System.out.println(instance);
        return instance;
    }
    public double getPipeSpeed() {
        return pipeSpeed;
    }
    public void setPipeSpeed(double PipeSpeed) {
        this.pipeSpeed = PipeSpeed;
    }
}