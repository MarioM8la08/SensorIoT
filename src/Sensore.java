
import java.time.LocalDate;

public class Sensore {
    private String IndirizzoIP;
    private  double Latitudine;
    private  double Longitudine;
    private LocalDate Sostituzione;
    public Sensore(String IndirizzoIP, double Latitudine, double Longitudine, LocalDate Sostituzione) {
        this.IndirizzoIP = IndirizzoIP;
        this.Latitudine = Latitudine;
        this.Longitudine = Longitudine;
        this.Sostituzione = Sostituzione;
    }

    public String getIndirizzoIP() {
        return IndirizzoIP;
    }

    public double getLatitudine() {
        return Latitudine;
    }
    public double getLongitudine() {
        return Longitudine;
    }

    public LocalDate getSostituzione() {
        return Sostituzione;
    }

    @Override
    public String toString() {
        return "Sensore{" +
                "IndirizzoIP='" + IndirizzoIP + '\'' +
                ", Latitudine=" + Latitudine +
                ", Longitudine=" + Longitudine +
                ", Sostituzione=" + Sostituzione +
                '}';
    }
}
