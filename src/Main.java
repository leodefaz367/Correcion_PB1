import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("---------------------------------");
        System.out.println("SISTEMA DE DRONES");
        System.out.println("---------------------------------");

        Dron dron1 = new DronLiviano("", "", 0, 0, 0, 3.00, 2);
        Dron dron2 = new DronCarga("", "", 0, 0, 0, 6.00, 0.2);
        Dron dron3 = new DronEmergencia("", "", 0, 0, 0, 9.00, 1.20, 1);

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("INFORMACION INICIAL");
        System.out.println("---------------------------------");

        System.out.println();
        System.out.println("DRON 1");
        dron1.mostrarInformacion();

        System.out.println();
        System.out.println("DRON 2");
        dron2.mostrarInformacion();

        System.out.println();
        System.out.println("DRON 3");
        dron3.mostrarInformacion();

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("INGRESO DE DATOS DRON 1");
        System.out.println("---------------------------------");

        System.out.print("Codigo: ");
        dron1.setCodigo(sc.nextLine());

        System.out.print("Modelo: ");
        dron1.setModelo(sc.nextLine());

        System.out.print("Distancia en Km: ");
        dron1.setDistanciaKm(sc.nextDouble());

        System.out.print("Peso del paquete: ");
        dron1.setPesoPaquete(sc.nextDouble());

        System.out.print("Horas de vuelo: ");
        dron1.setHorasVuelo(sc.nextDouble());
        sc.nextLine();

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("INGRESO DE DATOS DRON 2");
        System.out.println("---------------------------------");

        System.out.print("Codigo: ");
        dron2.setCodigo(sc.nextLine());

        System.out.print("Modelo: ");
        dron2.setModelo(sc.nextLine());

        System.out.print("Distancia en Km: ");
        dron2.setDistanciaKm(sc.nextDouble());

        System.out.print("Peso del paquete: ");
        dron2.setPesoPaquete(sc.nextDouble());

        System.out.print("Horas de vuelo: ");
        dron2.setHorasVuelo(sc.nextDouble());
        sc.nextLine();

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("INGRESO DE DATOS DRON 3");
        System.out.println("---------------------------------");

        System.out.print("Codigo: ");
        dron3.setCodigo(sc.nextLine());

        System.out.print("Modelo: ");
        dron3.setModelo(sc.nextLine());

        System.out.print("Distancia en Km: ");
        dron3.setDistanciaKm(sc.nextDouble());

        System.out.print("Peso del paquete: ");
        dron3.setPesoPaquete(sc.nextDouble());

        System.out.print("Horas de vuelo: ");
        dron3.setHorasVuelo(sc.nextDouble());
        sc.nextLine();

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("ACTUALIZACION DE DATOS");
        System.out.println("---------------------------------");

        System.out.println();
        System.out.println("Actualizar Dron 1");
        System.out.print("Nueva distancia en Km: ");
        dron1.setDistanciaKm(sc.nextDouble());
        sc.nextLine();

        System.out.println();
        System.out.println("Actualizar Dron 2");
        System.out.print("Nuevo peso del paquete: ");
        dron2.setPesoPaquete(sc.nextDouble());
        sc.nextLine();

        System.out.println();
        System.out.println("Actualizar Dron 3");
        System.out.print("Nuevas horas de vuelo: ");
        dron3.setHorasVuelo(sc.nextDouble());
        sc.nextLine();

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("INFORMACION FINAL");
        System.out.println("---------------------------------");

        System.out.println();
        System.out.println("DRON 1");
        dron1.mostrarInformacion();

        System.out.println();
        System.out.println("DRON 2");
        dron2.mostrarInformacion();

        System.out.println();
        System.out.println("DRON 3");
        dron3.mostrarInformacion();

        System.out.println();
        System.out.println("---------------------------------");
        System.out.println("PRUEBA DE POLIMORFISMO");
        System.out.println("---------------------------------");

        Dron[] drones = {dron1, dron2, dron3};

        for (Dron dron : drones) {
            System.out.println();
            dron.mostrarInformacion();
            System.out.println("---------------------------------");
        }

        sc.close();
    }
}