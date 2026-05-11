public class DronEmergencia extends Dron {
    private double costoBase = 9.00;
    private double recargoUrgencia;
    private int nivelPrioridad;

    public DronEmergencia(String codigo, String modelo, double distanciaKm, double pesoPaquete, double horasVuelo, double costoBase, double recargoUrgencia, int nivelPrioridad) {
        super(codigo, modelo, distanciaKm, pesoPaquete, horasVuelo, costoBase);
        setRecargoUrgencia(recargoUrgencia);
        setNivelPrioridad(nivelPrioridad);
    }

    @Override
    double calcularCostoEntrega() {
        if(validarDatos()){
            return costoBase + (getDistanciaKm()* 1.00 + recargoUrgencia);
        }else{
            System.out.println("Error... no se puede realizar el calculo");
            return 0;
        }
    }

    @Override
    boolean validarDatos() {
        if(getPesoPaquete() > 10){
            System.out.println("Error... El peso del paquete supera los 10kg");
            return false;
        }else if(getHorasVuelo() > 3){
            System.out.println("Error... Las horas de vuelo superan las 3 horas");
            return false;
        }else{
            return true;
        }
    }
    public void mostrarInformacion(){
        System.out.println("====Dron Emergencia====");
        super.mostrarInformacion();
        System.out.println("Nivel de prioridad: " + nivelPrioridad);
        System.out.println("Recargo por Urgencia: " + recargoUrgencia);
        if(validarDatos()){
            System.out.println("Costo de entrega: " + calcularCostoEntrega());
        }
    }

    public int getNivelPrioridad() {
        return nivelPrioridad;
    }

    public void setNivelPrioridad(int nivelPrioridad) {
        this.nivelPrioridad = nivelPrioridad;
    }

    public double getRecargoUrgencia() {
        return recargoUrgencia;
    }

    public void setRecargoUrgencia(double recargoUrgencia) {

        this.recargoUrgencia = recargoUrgencia;
    }


}
