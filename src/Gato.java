class Gato extends Mascota {
    private boolean EsDelInterior;

    public Gato (String Nombre, int Edad, boolean esDelInterior){
        super(Nombre,Edad);
        this.EsDelInterior = esDelInterior;
    }

    @Override
    public void hacersonido() {
        super.hacersonido();
        System.out.println("Sonido de gato");
    }

    @Override
    public void MostrarInfo() {
        System.out.println("Nombre del gato es: " + Nombre);
        System.out.println("La edad es: " + Edad);
        System.out.println("El gato es de interior: " + EsDelInterior);
    }
}
