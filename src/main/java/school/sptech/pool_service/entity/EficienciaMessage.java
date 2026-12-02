package school.sptech.pool_service.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class EficienciaMessage {
    private String from;
    private EficienciaMaquina eficienciaMaquina;
    private LocalDateTime timestamp;

    public EficienciaMessage(String from, EficienciaMaquina eficienciaMaquina, LocalDateTime timestamp) {
        this.from = from;
        this.eficienciaMaquina = eficienciaMaquina;
        this.timestamp = timestamp;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public EficienciaMaquina getEficienciaMaquina() {
        return eficienciaMaquina;
    }

    public void setEficienciaMaquina(EficienciaMaquina eficienciaMaquina) {
        this.eficienciaMaquina = eficienciaMaquina;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
