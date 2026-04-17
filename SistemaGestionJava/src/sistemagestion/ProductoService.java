package sistemagestion;

import java.util.ArrayList;

public class ProductoService {

    public String listarProductos() {
        ArrayList<Producto> productos = new ArrayList<>();

        productos.add(new Producto(1, "Laptop", 2500));
        productos.add(new Producto(2, "Mouse", 80));
        productos.add(new Producto(3, "Teclado", 150));

        StringBuilder lista = new StringBuilder();

        for(Producto p : productos) {
            lista.append(p.getNombre())
                 .append(" - S/")
                 .append(p.getPrecio())
                 .append("\n");
        }

        return lista.toString();
    }
}
