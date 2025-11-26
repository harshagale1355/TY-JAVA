package ass3;

// Base class
class Continent {
    String continent = "Asia";
}

// Country inherits Continent
class Country extends Continent {
    String country = "India";
}

// State inherits Country
class State extends Country {
    String state = "Maharashtra";
    String place = "Pune";

    void display() {
        System.out.println("Place     : " + place);
        System.out.println("State     : " + state);
        System.out.println("Country   : " + country);
        System.out.println("Continent : " + continent);
    }
}

// Main class
public class MultilevelDemo {
    public static void main(String[] args) {
        State obj = new State();
        obj.display();
    }
}

