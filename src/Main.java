import articulos.*;
import usuarios.*;
import utilidades.Factura;

public class Main {
    public static void main(String[] args) {

        // 2 artículos de cada tipo
        AlbumMusica album1 = new AlbumMusica("LGL", 2021, 1.5, "JC Reyes", 10, false, "LGL");
        AlbumMusica album2 = new AlbumMusica("El PLUGG 3", 2025, 2, "Yung Beef", 8, true,  "El PLUGG 3");

        Libro libro1 = new Libro("Harry Potter 2", 1998, "J.K Rowling", 4, Libro.Genero.FANTASIA, "Harry Potter 2");
        Libro libro2 = new Libro("La historia interminable", 1979, "Michael Ende", 5, Libro.Genero.HISTORIA,  "La historia interminable");

        Pelicula peli1 = new Pelicula("It", 1090, 2.5, "Stephen King", 120, "x");
        Pelicula peli2 = new Pelicula("El viaje de Chihiro", 2002, 3.0, "Hayao Miyakazi", 140, "x");

        Videojuego juego1 = new Videojuego("Undertale", 2015, "Toby Fox", "PC", 12, "v1.0", "x");
        Videojuego juego2 = new Videojuego("Grand Theft Auto V", 2013, "Rockstar Games", "PS5", 18, "v2.4", "x");

        // 2 clientes
        Cliente cliente1 = new Cliente("Carlos", "password1", 1, 2006, album1, 101);
        Cliente cliente2 = new Cliente("Laura", "password2", 2, 1999, peli2, 102);
cliente1.saludo();
cliente2.saludo();
        // 1 administrador
        Administrador admin = new Administrador("Admin", "admin1234", 999, 1980, Administrador.Rol.JEFE);

        // Asignar un artículo a un cliente
        admin.asignarArticulo(cliente1, "Juego 2");

      Factura factura = new Factura (juego1, cliente1, 2334, 2);
      Factura factura2 = new Factura (juego2, cliente2, 2334, 2);

    }
}