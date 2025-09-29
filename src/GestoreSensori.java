import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestoreSensori {
    private List<Sensore> sensori;
    public GestoreSensori(List<Sensore> sensori) {
        this.sensori = new ArrayList<Sensore>();
    }
    public void addSensore(Sensore sensore) {
        sensori.add(sensore);
    }
    public void removeSensore (String ip) {
        sensori.removeIf(s -> s.getIndirizzoIP().equals(ip));

    }
    public Sensore getSensore(String ip) {
        for (Sensore s : sensori) {
            if (s.getIndirizzoIP().equals(ip)) {
                return s;
            }
        }
        return null;
    }

    public List<Sensore> getSensoriByArea (double latMin, double latMax, double lonMin, double lonMax) {
        List<Sensore> found = new ArrayList<>();
        for (Sensore s : sensori) {
            if (s.getLatitudine() >= latMin && s.getLatitudine() <= latMax && s.getLongitudine() >= lonMin && s.getLongitudine() <= lonMax) {
                found.add(s);
            }
        }
        return found;
    }
    public List<Sensore> getSensoriBatteriaScaduta(){
        List<Sensore> found = new ArrayList<>();
        LocalDate oggi = LocalDate.now();
        for (Sensore s : sensori) {
            if (s.getSostituzione().isBefore(oggi.minusDays(365))) {
                found.add(s);
            }
        }
        return found;
    }
}
