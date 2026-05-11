public class DronCarga extends Dron{
    private double costoBase = 6.00;
    private double costoPorKg;

    public DronCarga(String codigo, String modelo, double distanciaKm, double pesoPaquete, double horasVuelo, double costoBase, double costoPorKg) {
        super(codigo, modelo, distanciaKm, pesoPaquete, horasVuelo, costoBase);
        setCostoPorKg(costoPorKg);
    }

    @Override
    double calcularCostoEntrega() {
        if(validarDatos()){
           return costoBase + ( getDistanciaKm()*0.70)+ (getPesoPaquete() * costoPorKg);
        }else{
            System.out.println("El calculo no se puede realizar.");
            return 0;
        }
    }

    @Override
    boolean validarDatos() {
        if(getPesoPaquete() > 30) {
            System.out.println("El peso del paquete es mayor a 30kg");
            return false;
        }else if(getHorasVuelo()> 5){
            System.out.println("Las horas de vuelo superan lo permitido");
            return false;
        }else{
            return true;
        }
    }
    public void mostrarInformacion(){
        System.out.println("=====Dron Carga=====");
        super.mostrarInformacion();
        System.out.println("Costo por Kg: " + costoPorKg);
        System.out.println("Analizando...");
        if(validarDatos()){
            System.out.println("Costo por entrega: " + calcularCostoEntrega());
        }
    }
    public double getCostoPorKg() {
        return costoPorKg;
    }

    public void setCostoPorKg(double costoPorKg) {
        this.costoPorKg = costoPorKg;
    }
}
