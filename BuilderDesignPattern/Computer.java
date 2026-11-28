package DesignPatterns.BuilderDesignPattern;

public class Computer {
    private final String cpu;
    private final int ram;
    private final int storage;
    private final String OS;
    private final String graphicsCard;
    private final boolean wifiEnabled;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.OS = builder.OS;
        this.graphicsCard = builder.graphicsCard;
        this.wifiEnabled = builder.wifiEnabled;
    }

    public String getCpu() {
        return cpu;
    }  
    public String getOS() {
        return OS;
    }   
    public int getRam() {
        return ram;
    }
    public int getStorage() {
        return storage;
    }
    public String getGraphicsCard() {
        return graphicsCard;
    }
    public boolean getWifiEnabled() {
        return wifiEnabled;
    }

    public static class Builder {
        private String cpu;
        private int ram;
        private int storage;
        private String OS;
        private String graphicsCard;
        private boolean wifiEnabled;

        public Builder(String cpu,int ram){
            this.cpu = cpu;
            this.ram = ram; 
        }
        
        public Builder setStorage(int storage) {
            this.storage = storage;
            return this;
        }
        public Builder  setOS(String OS) {
            this.OS = OS;
            return this;
        }
        public Builder setGraphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }
        public Builder setWifiEnabled(boolean wifiEnabled) {
            this.wifiEnabled = wifiEnabled;
            return this;
        }

        public Computer build(){
            return new Computer(this);
        }
    }
}
