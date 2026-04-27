package co.edu.uniquindio.proyecto.infrastructure.servicio;

import co.edu.uniquindio.proyecto.domain.service.GeneradorCodigoService;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class GeneradorCodigoServiceImpl implements GeneradorCodigoService {

    private final Random random = new Random();

    @Override
    public String generarCodigo() {
        StringBuilder letras = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            letras.append((char) ('A' + random.nextInt(26)));
        }
        int numero = random.nextInt(10000);
        return String.format("%s-%04d", letras.toString(), numero);
    }
}
