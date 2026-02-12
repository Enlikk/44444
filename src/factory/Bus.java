package factory;

public class Bus implements IVehicle {

    private int seats;
    private boolean isCityBus;

    public Bus(int seats, boolean isCityBus) {
        this.seats = seats;
        this.isCityBus = isCityBus;
    }

    @Override
    public void drive() {
        System.out.println("Автобус едет. Мест: " + seats);
    }

    @Override
    public void refuel() {
        System.out.println(isCityBus ? "Заправка городского автобуса" : "Заправка междугороднего автобуса");
    }
}