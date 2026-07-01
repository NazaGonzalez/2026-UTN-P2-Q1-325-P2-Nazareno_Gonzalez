package bibliotecasp;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public interface Exportable {
    void exportarTxT(String nombreArvhivo) throws IOException;
    
}
