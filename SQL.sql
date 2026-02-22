USE s2724_wuzuy;
CREATE TABLE usuarios (
	id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(64) NOT NULL UNIQUE,
    senha VARCHAR(32) NOT NULL
);

CREATE TABLE hospedes (
	id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(128) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20)
);

CREATE TABLE quartos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero INT NOT NULL UNIQUE,
    tipo VARCHAR(50),
    valor_diaria DECIMAL(10,2),
    status ENUM('disponível', 'ocupado', 'manutenção') DEFAULT 'disponível'
);

CREATE TABLE reservas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    hospede_id INT,
    quarto_id INT,
    data_entrada DATE,
    data_saida DATE,
    FOREIGN KEY (hospede_id) REFERENCES hospedes(id),
    FOREIGN KEY (quarto_id) REFERENCES quartos(id)
);

INSERT INTO usuarios (login, senha) VALUES ('admin', 'admin');