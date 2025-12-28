package factory;

import factory.vehicles.Bike;
import factory.vehicles.IVehicle;

public class BikeTransport extends Transport{

    @Override
    protected IVehicle createTransport() {
        return new Bike();
    }
}
