package process;

public class SimulationUtility {
    public static void unitTime() {
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}