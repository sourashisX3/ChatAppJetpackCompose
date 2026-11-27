CREATE TABLE chat_rooms (
    id BINARY(16) PRIMARY KEY,
    name VARCHAR(120),
    type ENUM('DIRECT','GROUP') NOT NULL DEFAULT 'DIRECT',
    created_by BINARY(16) NOT NULL,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    FOREIGN KEY (created_by) REFERENCES users(id)
);

CREATE TABLE chat_room_members (
    id BINARY(16) PRIMARY KEY,
    room_id BINARY(16) NOT NULL,
    user_id BINARY(16) NOT NULL,
    joined_at DATETIME(6) NOT NULL,
    UNIQUE KEY uq_room_user (room_id, user_id),
    FOREIGN KEY (room_id) REFERENCES chat_rooms(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE messages (
    id BINARY(16) PRIMARY KEY,
    room_id BINARY(16) NOT NULL,
    sender_id BINARY(16),
    content TEXT NOT NULL,
    type ENUM('USER','AI') NOT NULL DEFAULT 'USER',
    created_at DATETIME(6) NOT NULL,
    read_at DATETIME(6),
    FOREIGN KEY (room_id) REFERENCES chat_rooms(id),
    FOREIGN KEY (sender_id) REFERENCES users(id)
);
