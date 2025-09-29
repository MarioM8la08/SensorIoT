import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        GestoreSensori gestore = new GestoreSensori(new ArrayList<Sensore>());

        Sensore s1 = new Sensore("192.168.1.10", 45.4642, 9.1900, java.time.LocalDate.of(2023, 1, 15));
        Sensore s2 = new Sensore("192.168.1.20", 45.4650, 9.1910, java.time.LocalDate.of(2022, 6, 10));
        Sensore s3 = new Sensore("192.168.1.30", 45.4660, 9.1920, java.time.LocalDate.of(2021, 3, 5));

        gestore.addSensore(s1);
        gestore.addSensore(s2);
        gestore.addSensore(s3);

        System.out.println("Tutti i sensori:");
        for (Sensore s : gestore.getSensoriByArea(-90, 90, -180, 180)) {
            System.out.println(s);
        }

        System.out.println("\nRicerca sensore con IP 192.168.1.20:");
        System.out.println(gestore.getSensore("192.168.1.20"));

        gestore.removeSensore("192.168.1.20");
        System.out.println("\nDopo rimozione sensore con IP 192.168.1.20:");
        for (Sensore s : gestore.getSensoriByArea(-90, 90, -180, 180)) {
            System.out.println(s);
        }

        System.out.println("\nSensori nell'area lat 45.4640-45.4660, lon 9.1900-9.1920:");
        for (Sensore s : gestore.getSensoriByArea(45.4640, 45.4660, 9.1900, 9.1920)) {
            System.out.println(s);
        }

        System.out.println("\nSensori con batteria scaduta:");
        for (Sensore s : gestore.getSensoriBatteriaScaduta()) {
            System.out.println(s);
        }
    }
}
