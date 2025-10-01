ALTER TABLE motos ADD COLUMN ultima_manutencao DATE;
ALTER TABLE motos ADD COLUMN proxima_manutencao DATE;
ALTER TABLE motos ADD COL quilometragem INTEGER DEFAULT 0;
