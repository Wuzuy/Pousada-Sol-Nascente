Aluno: Lucas Matheus Lima Sandin
Data: 19/02/2026
Curso: Técnico Desenvolvimento de Sistemas
Unidade: SENAI Caxias
Instrutora: Ana Carla Menezes

Desenvolvido na Versão 21 Java.

Para executar o arquivo: Basta executar o app PousadaGestão.jar ou executar o TelaLogin.java por meio de um compilador.

Login: 

O login padrão para teste é:

Usuário: admin
Senha: admin

Caso queira fazer cadastro no futuro, você pode realizar fazendo uma inserção dentro do próprio MySQL.

SQL:
INSERT INTO usuarios (login, senha) VALUES ('seuLogin', 'suaSenha');

Validações:

Os dados unitários não podem se sobrepor (como o CPF e ID).
Dados para alterações só podem ser preenchidos por meio de consulta.
A Consulta só pode ser feita por dados unitários que não seja o ID.
Para a inserção de usuários, deve ser feito no próprio MySQL.
A reserva tem validação por data.
Ao passar da data, é necessário liberar o quarto (Fazer a liberação confirmando que o quarto está livre).

Banco de Dados:

Caso queira criar o seu próprio banco de dados para o projeto, basta executar o código que se encontra no arquivo SQL.
O arquivo para inserir os dados do banco de dados fica em database/ConexaoDB.java
As datas da reserva ficam em modelo americano dentro do banco de dados (AAAA-MM-DD)

Biblioteca:

Para a importação mais rápida de dependências do projeto, o Connector está em lib na pasta resources do projeto.
Para as imagens, está em images na pasta de resources do projeto.