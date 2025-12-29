import ClasesAnonimas.Animal;
import ClasesAnonimas.Vehiculo;
import FuncionesLambda.Mensajero;
import ReferenciaMetodos.Empleado;
import ReferenciaMetodos.Gerente;
import ReferenciaMetodos.Persona;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //CLASES ANONIMAS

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

        System.out.println("---------------------------------------------");

        //FUNCIONES LAMBDA

        //Una funcion lambda es una forma corta de escribir funciones
        //que se utilizan para implementar una metodo de una interfaz
        //funcional que cuenta con un solo metodo abstracto

        Mensajero mensaje = (nombre, edad) -> {
            System.out.println("Hola " + nombre + " edad " + edad);
            System.out.println("Mensaje emitido");
        };

        mensaje.emitirMensaje("Alan", 23);

        System.out.println("---------------------------------------------");

        //REFERENCIA A METODOS

        //Permiten usar un metodo ya exitente sin tener que escribir una funcion
        //anonmia o lambda para ejecutarlo

        //Referencia a un metodo estatico
        Function<Integer,String> convertidor = String::valueOf;
        String resultado = convertidor.apply(35);
        System.out.println("EL resultado es : " + resultado);

        //Referencia a un metodo de instancia de un objeto
        Persona persona = new Persona();
        persona.nombre = "Alan";

        Runnable saludo = persona::saludar;
        saludo.run();

        //Referencia a un constructor
        BiFunction<String, Double, Persona> crearPersona = Persona::new;
        Persona persona2 = crearPersona.apply("Alan", 1.73);
        System.out.println("La persona nueva es : " +  persona2.toString());

        //Referencia a un metodo de un objeto arbitrario
        List<Persona> personas = new ArrayList<>();
        personas.add(new Empleado());
        personas.add(new Gerente());
        personas.add(new Empleado());
        personas.add(new Gerente());

        personas.forEach(Persona::saludar);

        System.out.println("---------------------------------------------");

        //STREAMS

        //Son una secuencia de elementos sobre las que se puede realizar operaciones
        //se usan operaciones intermedias y operaciones finales

        List<String> nombres = new ArrayList<>();
        nombres.add("Juan");
        nombres.add("Pablo");
        nombres.add("Javier");
        nombres.add("Sebastian");

        nombres.stream().forEach(System.out::println);

        List<String> paises = Arrays.asList("España","México","Argentina",
                "Francia","Italia","Alemania","Portugal","Chile","Colombia","Peru");

        paises.stream().filter(pais -> pais.toLowerCase().contains("a"))
                .forEach(System.out::println);

        System.out.println("---------------------------------------------");

        //OPTIONALS

        //Es una clase introducida a partir de jAVA 8 que se usa
        //para manejar de forma segura valores que pueden ser nulos y
        //asi evitar la excepcion NullPointerException

        //Con el metodo ofNullable podemos ingresar un valor nulo y en
        //ese caso se convierte en un objeto con valor vacio
        Optional<String> stringNull = Optional.ofNullable(null);
        //El metodo of solo permite ingresar valores y no nulos, en caso
        //de recibir un nulo manda una excepcion
        //Optional<String> stringNull = Optional.of(null);
        if (stringNull.isEmpty()){
            System.out.println("El valor es vacio");
        }

        if (stringNull==null){
            System.out.println("El valor es nulo");
        }

        System.out.println("---------------------------------------------");

        //COLLECTORS

        //Son una herramienta de la API Streams de Java que permiten
        //recolectar los resultados de un stream en una estructura final

        //Collectors.toList Recolecta el resultado en una lista
        List<String> nombresCollector = List.of("Juan","Sebastian","Pablo","Jose","Enrique");
        List<String> nombresConA = nombresCollector.stream()
                .filter(nombre -> nombre.contains("a"))
                .collect(Collectors.toList());

        System.out.println("Nombres : " + nombresCollector);
        System.out.println("Nombres con a : " + nombresConA);

        //Collectors.toSet Recolecta el resultado en una coleccion de tipo Set
        List<String> lenguajes = List.of("java","python","java","PHP","javascript");
        Set<String> lenguajesSinRepetidos = lenguajes.stream().map(String::toUpperCase).collect(Collectors.toSet());

        System.out.println("Lenguajes : " + lenguajes);
        System.out.println("Lenguajes sin repetir : " + lenguajesSinRepetidos);

        //Collectors.joining Une en un String los resultados de la forma que se le indique
        List<String> sgbds = List.of("MySQL","Oracle","PostgreSQL");
        String listaTecnologia = sgbds.stream().
                map(String::toUpperCase)
                .collect(Collectors.joining(" | "));

        System.out.println(listaTecnologia);

        //Collectors.counting Permite contar en base a un criterio y retorna el resultado
        List<String> paisesCollector = List.of("Lituania","España","Argentina","Laos","Perú","México");
        Long cantidadConL = paisesCollector.stream()
                .filter(pais -> pais.startsWith("L"))
                .collect(Collectors.counting());

        System.out.println("Cantidad de paises con L : " + cantidadConL);

        //Collectors.partitioningBy Permite generar particiones en base a un valor booleano
        List<Integer> edades = List.of(13,15,20,21,35,33,32,48,57,12,10);
        Map<Boolean, List<Integer>> mayores = edades.stream().collect(Collectors.partitioningBy(edad -> edad>18));

        System.out.println(mayores);

        System.out.println("---------------------------------------------");

        //PARALLEL STREAM

        //Son streams que se pueden procesar en paralelo aprovechando
        //la capacidad del procesor, los nucleos y los hilos de cada uno

        //La principal diferencia es que al ejecutarse en paralelo no se
        //garantiza que los elementos se procesen de manera secuencial u
        //ordenada

        int[] numeros = {1,2,3,4,5,6,7,8,9,10};

        long tiempoInicio = System.nanoTime();
        Arrays.stream(numeros).forEach(num -> System.out.println("Secuencial " + num));
        long tiempoFin = System.nanoTime();

        System.out.println("Tiempo secuencial " + (tiempoFin-tiempoInicio) + " nanosegundos");

        tiempoInicio = System.nanoTime();
        Arrays.stream(numeros).parallel().forEach(num -> System.out.println("Paralelo " + num));
        tiempoFin = System.nanoTime();

        System.out.println("Tiempo paralelo " + (tiempoFin-tiempoInicio) + " nanosegundos");
    }
}