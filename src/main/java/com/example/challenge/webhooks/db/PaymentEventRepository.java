package com.example.challenge.webhooks.db;

import com.example.challenge.webhooks.EventData;
import com.example.challenge.webhooks.EventStatus;
import com.example.challenge.webhooks.PaymentEvent;
import com.example.challenge.webhooks.PaymentEventResponse;
import com.example.challenge.webhooks.PaymentEventRow;
import org.springframework.boot.json.JsonParseException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PaymentEventRepository {
    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public PaymentEventRepository(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    public List<PaymentEventRow> findEntries() {
        String sql = "SELECT * FROM payment_events";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            try {
                return new PaymentEventRow(
                        rs.getString("event_id"),
                        rs.getString("event_type"),
                        rs.getObject("received_at", LocalDateTime.class),
                        objectMapper.readValue(rs.getString("payload"), EventData.class),
                        EventStatus.valueOf(rs.getString("status"))
                );
            } catch (JsonParseException e) {
                throw new IllegalStateException("Could not deserialize event payload", e);
            }
        });
    }

    public Optional<PaymentEventRow> findEntryById(String eventId) {
        String sql = "SELECT * FROM payment_events WHERE event_id = ?";

        try {
            var result = jdbcTemplate.queryForObject(sql, new Object[]{eventId}, (rs, rowNum) ->
                    new PaymentEventRow(
                            rs.getString("event_id"),
                            rs.getString("event_type"),
                            rs.getTimestamp("received_at").toLocalDateTime(),
                            objectMapper.readValue(rs.getString("payload"), EventData.class),
                            EventStatus.valueOf(rs.getString("status").toUpperCase())
                    ));
            return Optional.of(result);
        } catch (DataAccessException e) {
            return Optional.empty();
        }
    }

    public void createEntry(PaymentEvent event) {
        String sql = "INSERT INTO payment_events (event_id, event_type, status, received_at, payload)"+
                "VALUES (?, ?, ?, ?, ?)";

        try {
            jdbcTemplate.update(sql, event.eventId(), event.type(), EventStatus.PENDING.name(), LocalDateTime.now(), objectMapper.writeValueAsString(event.data()));
        } catch (DuplicateKeyException ex) {
            // do nothing but log
        }
    }

}
