package com.sprinsec.pulse_api.store;

import java.time.Instant;
import java.util.List;
import java.util.Set;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DeadlineStore {
    private static final String KEY = "pulse:deadlines";
    private final StringRedisTemplate redis;
    private static final DefaultRedisScript<List> CLAIM = new DefaultRedisScript<>("""
        local ids = redis.call('ZRANGEBYSCORE', KEYS[1], 0, ARGV[1], 'LIMIT', 0, 100)
        if #ids > 0 then
            redis.call('ZREM', KEYS[1], unpack(ids))
        end
        return ids
        """, List.class);

public List<String> claimOverdue() {
    List<?> result = redis.execute(CLAIM, List.of(KEY),
            String.valueOf(Instant.now().toEpochMilli()));
    return result == null ? List.of() : result.stream().map(Object::toString).toList();
}

    public void schedule(Long monitorId, Instant deadline) {
        redis.opsForZSet().add(KEY, monitorId.toString(), deadline.toEpochMilli());

    }

    // public Set<String> findOverdue(){
    //     return redis.opsForZSet().rangeByScore(KEY, 0, Instant.now().toEpochMilli());
    // }

    // public void remove(String monitorId) {
    //     redis.opsForZSet().remove(KEY, monitorId);
    // }

}
