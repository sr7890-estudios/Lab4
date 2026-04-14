class Perro extends Mascota {

    private String raza;

    public Perro(String Nombre, int Edad,String raza) {
        super(Nombre, Edad);
        this.raza=raza;
    }

    @Override
    public void hacersonido() {
        super.hacersonido();
        System.out.println("Sonido de perro");
    }

    @Override
    public void MostrarInfo() {
        System.out.println("La edad del perro es: " + Edad);
        System.out.println("La raza del Perro es: " + raza);
        System.out.println("La edad del Perro es: " + Edad);
    }
}
