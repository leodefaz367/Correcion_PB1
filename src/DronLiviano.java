public class DronLiviano extends Dron{
    private double costoBase = 3.00;
    private double limiteHoras;

    public DronLiviano(String codigo, String modelo, double distanciaKm, double pesoPaquete, double horasVuelo, double costoBase, double limiteHoras) {
        super(codigo, modelo, distanciaKm, pesoPaquete, horasVuelo, costoBase);
        setLimiteHoras(limiteHoras);

    }

    @Override
    double calcularCostoEntrega() {
        if(validarDatos()){
            return costoBase + (getDistanciaKm() * 0.50);
        }else{
            System.out.println("Error... el calculo no se puede realizar");
            return 0;
        }
    }
    @Override
    boolean validarDatos(){
        if(getHorasVuelo() > 2){
            System.out.println("El limite de horas es de 2");
            return false;
        }else if(getPesoPaquete() > 5){
            System.out.println("El peso limite es de 5kg");
            return false;
        }else{
            return true;
        }
    }
    public void mostrarInformacion(){
        System.out.println("======Dron Liviano=======");
        super.mostrarInformacion();
        System.out.println("Limite de horas: " + limiteHoras);
        System.out.println("Analizando...");
        if(validarDatos()){
            System.out.println("Costo de entrega: " + calcularCostoEntrega());
        }else{
            System.out.println("Error... no se puede cotizar el viaje");
        }

    }

    public double getLimiteHoras() {
        return limiteHoras;
    }

    public void setLimiteHoras(double limiteHoras) {
        this.limiteHoras = limiteHoras;
    }


}
