CREATE TABLE IF NOT EXISTS payment_events (
                                event_id VARCHAR(255) PRIMARY KEY,
                                event_type VARCHAR(255) NOT NULL,
                                status VARCHAR(50) NOT NULL,
                                received_at TIMESTAMP WITH TIME ZONE NOT NULL,
                                processed_at TIMESTAMP WITH TIME ZONE,
                                payload TEXT NOT NULL
);