//Este comando indica en qué paquete se encuentra la clase.
package articulos;
    //Declara atributos privados.
    public class Libro extends Articulo {
        private String autor;
        private int numPaginas;
        public enum Genero {MISTERIO, TERROR, ACCION, HISTORIA, FANTASIA, OTRO}
        private Genero genero;
        private boolean edicionEspecial;
        //Constructor con parámetros: inicializa los atributos al crear un objeto.
        public Libro(String titulo, int anyoLanzamiento, double precioPorDia, String autor, int numPaginas, String director, boolean edicionEspecial, String descripcion) {
            super(titulo, anyoLanzamiento, precioPorDia);
            this.autor = autor;
            this.numPaginas = numPaginas;
            this.descripcion = descripcion;
        }
        //Constructor vacío: permite crear un objeto sin inicializar atributos.
        public Libro() {
        }
        //Defino la variable del número de páginas, que en este caso serían 100.
        public Libro(String titulo, int anyoLanzamiento, String autor, double precioPorDia, Genero genero, String descripcion) {
            super(titulo, anyoLanzamiento, precioPorDia);
            this.autor = autor;
            this.genero = genero;
            this.numPaginas = 100;
            this.descripcion = descripcion;
        }
        //Sirven para acceder y modificar los atributos privados de una clase, respectivamente, lo que permite un control y una encapsulación adecuados de los datos.
        public String autor() {
            return autor;
        }

        public void setAutor(String autor) {
            this.autor = autor;
        }

        public int numPaginas() {
            return numPaginas;
        }

        public void setNumPaginas(int numPaginas) {
            this.numPaginas = numPaginas;
        }

        public Genero genero() {
            return genero;
        }

        public void setGenero(Genero genero) {
            this.genero = genero;
        }
        //Método que devuelve true si el libro tiene más de 200 páginas.
        public boolean esLargo() {
            return numPaginas > 200;
        }

        public String getResumen(){
            return titulo() + ", un libro de género " + genero;
        }
        //Devuelve una representación en texto.
        @Override
        public String toString() {
            return "[Libro] " + titulo() + ", de " + autor + "(" + precioPorDia() + " €)";
        }

    }

