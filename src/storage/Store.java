package storage;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Store {
    private static final String DATA_DIR = "data";
    private static final String FILE_NAME = "store.bin";

    public static class Data implements Serializable {
        public int nextUsuarioId = 1;
        public int nextProductoId = 1;
        public int nextClienteId = 1;
        public int nextVentaId = 1;
        public int nextReclamoId = 1;

        public List<model.Usuario> usuarios = new ArrayList<>();
        public List<model.Producto> productos = new ArrayList<>();
        public List<model.Cliente> clientes = new ArrayList<>();
        public List<model.Venta> ventas = new ArrayList<>();
        public List<model.Reclamo> reclamos = new ArrayList<>();
        public List<model.MovimientoInventario> movimientos = new ArrayList<>();
    }

    private static Data data;

    public static synchronized void init() {
        if (data != null) return;
        try {
            Path dir = Paths.get(DATA_DIR);
            if (!Files.exists(dir)) Files.createDirectories(dir);
            Path file = dir.resolve(FILE_NAME);

            if (Files.exists(file)) {
                try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(file))) {
                    data = (Data) ois.readObject();
                }
            } else {
                data = new Data();
                save();
            }
        } catch (Exception e) {
            data = new Data();
            save();
        }
    }

    public static synchronized Data data() {
        if (data == null) init();
        return data;
    }

    public static synchronized void save() {
        try {
            Path file = Paths.get(DATA_DIR).resolve(FILE_NAME);
            try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(file))) {
                oos.writeObject(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
