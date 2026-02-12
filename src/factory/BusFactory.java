package factory;

public class BusFactory extends VehicleFactory {

    private int seats;
    private boolean isCityBus;

    public BusFactory(int seats, boolean isCityBus) {
        this.seats = seats;
        this.isCityBus = isCityBus;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(seats, isCityBus);
    }
}