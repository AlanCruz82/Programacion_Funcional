import ClasesAnonimas.Animal;
import ClasesAnonimas.Vehiculo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Una clase anonima es una clase sin nombre que se define y se instancia
        //en el mismo lugar, se usa suele suar para implementar una clase o
        //interfaz sin definir una clase aparte
        Animal perro = new Animal(){

            @Override
            public void hacerSonido() {
                System.out.println("Ladrando");
            }
        };

        perro.hacerSonido();

        System.out.println("---------------------------------------------");

        new Vehiculo() {
            private int numPasajeros;

            public void manejar(){
                System.out.println("Manejando tutu ....");
            }
        }.manejar();

    }
}