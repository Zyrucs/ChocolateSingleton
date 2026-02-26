package Instancia;

public class ChocolateBoiler {
    private static ChocolateBoiler instance;

    private boolean empty;
    private boolean heaterOn;

    private ChocolateBoiler() {
        empty = true;     
        heaterOn = false;   
    }

    public static ChocolateBoiler getInstance() {
        if (instance == null) {
            instance = new ChocolateBoiler();
        }
        return instance;
    }

    public void fill() {
        if (empty && !heaterOn) {
            empty = false;
            System.out.println("Boiler full with the Chocolate-Milk Blend.");
        } else {
            System.out.println("Isn´t possible to fill it up.");
        }
    }

    public void mix() {
        if (!empty && !heaterOn) {
            heaterOn = true;
            System.out.println("Iniciating blend process...");
        } else {
            System.out.println("Isn´t possible to iniciate the blending.");
        }
    }


    public void drain() {
        if (!empty && heaterOn) {
            empty = true;
            heaterOn = false;
            System.out.println("Boiler empty.");
        } else {
            System.out.println("Isn´t possible to empty the boiler.");
        }
    }

    public boolean isEmpty() {
        return empty;
    }

    public boolean isHeaterOn() {
        return heaterOn;
    }
}


