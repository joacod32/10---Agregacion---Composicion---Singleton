package tp10;

public class Principal{
    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        Contacto c1 = new Contacto("Juan", "223123456");
        c1.agregarCelular("223555111");
        c1.agregarCelular("223555222");

        Contacto c2 = new Contacto("María", "223987654");
        c2.agregarCelular("223777888");

        agenda.agregarContacto(c1);
        agenda.agregarContacto(c2);

        agenda.mostrarContactos();

        System.out.println("Búsqueda:");
        System.out.println(agenda.buscarContacto("Juan"));
    }
}