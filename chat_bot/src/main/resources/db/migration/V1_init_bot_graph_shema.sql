CREATE TABLE bots(
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    created_at TIMESTAMP with time zone DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE bot_nodes(
    id VARCHAR(100) PRIMARY KEY,
    bot_id UUID not null,
    type VARCHAR(50) not null,
    position_x DOUBLE PRECISION not null,
    position_y DOUBLE PRECISION not null,
    data JSONB not null DEFAULT '{}'::jsonb,
    CONSTRAINT fk_bot_nodes_bot FOREIGN KEY(bot_id) REFERENCES bots(id) ON DELETE CASCADE
);

CREATE INDEX idx_bot_nodes_bot_id ON bot_nodes(bot_id);

CREATE TABLE bot_edges(
    id VARCHAR(100) PRIMARY KEY,
    bot_id UUID not null,
    source_node_id VARCHAR(100)  not null,
    target_node_id VARCHAR(100)  not null,
    source_handle VARCHAR(100),
    condition_label VARCHAR(255),
    CONSTRAINT fk_bot_edges_bot FOREIGN KEY(bot_id) REFERENCES bots(id) ON DELETE CASCADE,
    CONSTRAINT fk_bot_nodes_source FOREIGN KEY(source_node_id) REFERENCES bot_nodes(id) ON DELETE CASCADE,
    CONSTRAINT fk_bot_nodes_target FOREIGN KEY(target_node_id) REFERENCES bot_nodes(id) ON DELETE CASCADE
);

CREATE INDEX idx_bot_edges_bot_id ON bot_edges(bot_id);