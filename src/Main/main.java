package Main;

import Instancia.ChocolateBoiler;

public class main {
	public static void main(String[] args) {

        ChocolateBoiler boiler = ChocolateBoiler.getInstance();

        boiler.fill();   // Fill 
        boiler.mix();    // Blend
        boiler.drain();  // Empty
    }

}
