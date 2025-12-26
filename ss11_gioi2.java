package ss11;

import java.util.Scanner;

public class ss11_gioi2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(001, "Iphone");
        devices[1] = new Laptop(002, "Asus");
        devices[2] = new Television(003, "Laptop");
        for (Device device : devices) {
            if (device instanceof SmartPhone) {
                device.turnOn();
                ((SmartPhone) device).charge();
                ((SmartPhone) device).connectWifi();
                device.turnOff();
            }
            if (device instanceof Laptop) {
                device.turnOn();
                ((Laptop) device).charge();
                ((Laptop) device).connectWifi();
                device.turnOff();
            }
            if (device instanceof Television) {
                device.turnOn();
                ((Television) device).connectWifi();
                device.turnOff();
            }
        }
    }
    abstract static class Device {
        private int id;
        private String name;
        public Device(int id, String name) {
            this.id = id;
            this.name = name;
        }
        abstract void turnOn();
        abstract void turnOff();
    }
    interface Connectable {
        void connectWifi();
    }
    interface Chargeable {
        void charge();
    }

    static class SmartPhone extends Device implements Connectable, Chargeable {

        public SmartPhone(int id, String name) {
            super(id, name);
        }

        @Override
        public void charge() {
            System.out.println("Đang sạc");
        }

        @Override
        public void connectWifi() {
            System.out.println("Đã kết nối wifi");
        }

        @Override
        void turnOn() {
            System.out.println("Xin chào!");
        }

        @Override
        void turnOff() {
            System.out.println("Tạm biệt!");
        }
    }

    static class Laptop extends Device implements Connectable, Chargeable {
        public Laptop(int id, String name) {
            super(id, name);
        }

        @Override
        void turnOn() {
            System.out.println("Xin chào!");
        }

        @Override
        void turnOff() {
            System.out.println("Tạm biệt!");
        }

        @Override
        public void charge() {
            System.out.println("Đang sạc");
        }

        @Override
        public void connectWifi() {
            System.out.println("Đã kết nối wifi");
        }
    }

    static class Television extends Device implements Connectable {
        public Television(int id, String name) {
            super(id, name);
        }

        @Override
        void turnOn() {
            System.out.println("Xin chào!");
        }

        @Override
        void turnOff() {
            System.out.println("Tạm biệt!");
        }

        @Override
        public void connectWifi() {
            System.out.println("Đã kết nối wifi");
        }
    }
}
