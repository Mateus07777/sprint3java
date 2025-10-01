CREATE TABLE alugueis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    moto_id BIGINT NOT NULL,
    usuario_id BIGINT NOT NULL,
    data_inicio TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_fim TIMESTAMP,
    status VARCHAR(20) NOT NULL DEFAULT 'ATIVO',
    FOREIGN KEY (moto_id) REFERENCES motos(id),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);
