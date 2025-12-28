import factory.BikeTransport;
import factory.CarTransport;
import factory.MotocycleTransport;
import factory.Transport;

public class Main {

    private static Transport transport;

    public static void main(String[] args) {


        configure("Bike");
        if (transport != null){
            runTransport();
        }
    }

    private static void runTransport(){
        transport.startTransport();
    }

    private static void configure(String type){
        switch (type){
            case "uber":
                transport = new CarTransport();
                break;
            case "log":
                transport = new MotocycleTransport();
                break;
            case "Bike":
                transport = new BikeTransport();
                break;
            default:
                System.out.println("Selecione o tipo de entrega");
        }
    }
}