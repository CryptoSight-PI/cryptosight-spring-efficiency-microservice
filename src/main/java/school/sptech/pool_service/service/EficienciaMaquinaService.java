package school.sptech.pool_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import school.sptech.pool_service.controller.EficienciaMaquinaController;
import school.sptech.pool_service.entity.EficienciaMaquina;
import school.sptech.pool_service.enums.Status;
import school.sptech.pool_service.repository.EficienciaMaquinaRepository;

import java.time.LocalDateTime;

@Service
public class EficienciaMaquinaService {
    @Autowired
    private EficienciaMaquinaRepository eficienciaMaquinaRepository;

    public EficienciaMaquinaService() {
    }

    private EficienciaMaquina generateRandomEficiencyData() {
        int statusBinario = (Math.random() < 0.90) ? 1 : 0;
        int hashrate = 0;
        int sharesAceitos = 0;
        int sharesRejeitados = 0;
        int sharesStale = 0;

        if (statusBinario == 1) {
            hashrate = (Math.random() < 0.75)
                    ? (int) (Math.random() * 61) + 140
                    : (int) (Math.random() * 110) + 30;

            sharesAceitos = (Math.random() < 0.95) ? 1 : 0;
            sharesRejeitados = (Math.random() < 0.05) ? 1 : 0;
            sharesStale = (Math.random() < 0.03) ? 1 : 0;
        }

        Status status = Status.fromCodigo(statusBinario);
        return new EficienciaMaquina(
                1L,
                status,
                hashrate,
                sharesAceitos,
                sharesRejeitados,
                sharesStale
        );
    }


    @Scheduled(fixedRate = 60000)
    public EficienciaMaquina inserirEficienciaMaquina() {
        System.out.println("Executando inserirEficienciaMaquina... " + LocalDateTime.now());
        return eficienciaMaquinaRepository.save(generateRandomEficiencyData());
    }
}
