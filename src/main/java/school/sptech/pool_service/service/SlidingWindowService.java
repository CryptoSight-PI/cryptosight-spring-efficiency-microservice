package school.sptech.pool_service.service;

import school.sptech.pool_service.entity.EficienciaMaquina;

import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowService {
    private final Map<Long, Deque<EficienciaMaquina>> buffers = new ConcurrentHashMap<>();
    private final Long windowMs = 59_000L;
}
