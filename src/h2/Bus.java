package h2;
import java.util.ArrayList;

public class Bus {
    ArrayList<Passenger> passengers;
    public Bus() {
        passengers = new ArrayList<>();
    }
    public void enterBus(Passenger p){
        passengers.add(p);
    }
    private void exitBus(){
        for(int i=passengers.size()-1;i>=0;i--){
            Passenger p= passengers.get(i);

            if(p.visited==p.planned){
                passengers.remove(i);
            }
        }
    }
    public void nextStop(Passenger[] boarding){
        for(Passenger p: passengers){ //passagiere fahren eine station weiter
            p.visited++;
        }
        exitBus(); //passagiere auststeigen lassen

        //neue passagiere steigen ein
        for(Passenger p:passengers){
            passengers.add(p);
        }
    }
    public void nextStop(){
        for(Passenger p : passengers){
            p.visited++;
        }
        exitBus();
    }
    public ArrayList<Passenger> findPassengersWithoutTickets() {

        ArrayList<Passenger> removed = new ArrayList<>();

        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);

            if (!p.ticket) {
                removed.add(0, p);   // Reihenfolge erhalten
                passengers.remove(i);
            }
        }

        return removed;
    }
    public void transferPassengers(Bus otherBus, String[] passengerNames) {

        for (String name : passengerNames) {

            for (int i = 0; i < passengers.size(); i++) {
                if (passengers.get(i).name.equals(name)) {

                    Passenger p = passengers.remove(i);
                    otherBus.enterBus(p);
                    break;
                }
            }
        }
    }
}





