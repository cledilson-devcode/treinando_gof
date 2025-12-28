package factory;

import factory.vehicles.IVehicle;
import factory.vehicles.Motocycle;

public class MotocycleTransport extends Transport {
    @Override
    protected IVehicle createTransport() {
        return new Motocycle();
    }
}
