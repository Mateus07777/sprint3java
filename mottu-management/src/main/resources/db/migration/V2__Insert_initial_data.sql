-- Inserir usuários iniciais
INSERT INTO usuarios (nome, email, senha) VALUES 
('Operador Patio', 'operador@mottu.com', '$2a$10$ABCDE12345'), -- senha: operador123
('Gerente Regional', 'gerente@mottu.com', '$2a$10$FGHIJ67890'); -- senha: gerente123

INSERT INTO usuario_perfis (usuario_id, perfis) VALUES 
(1, 'OPERADOR'),
(2, 'GERENTE');

-- Inserir motos iniciais
INSERT INTO motos (placa, modelo, cor, ano, status, localizacao, bateria) VALUES 
('ABC1D23', 'Honda CG 160', 'Vermelha', 2023, 'DISPONIVEL', 'PATIO_CENTRAL', 85.5),
('XYZ4E56', 'Yamaha Factor 150', 'Azul', 2023, 'ALUGADA', 'EM_TRANSITO', 45.0),
('DEF7G89', 'Honda Biz 125', 'Branca', 2022, 'MANUTENCAO', 'PATIO_NORTE', 20.0),
('GHI0J12', 'Suzuki Yes 125', 'Preta', 2023, 'DISPONIVEL', 'PATIO_SUL', 95.0);
