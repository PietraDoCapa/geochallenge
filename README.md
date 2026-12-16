GeoChallenge
1. Descrição do projeto

O GeoChallenge é uma API REST desenvolvida como projeto integrador. O sistema tem como objetivo oferecer um jogo de conhecimentos geográficos, permitindo que os usuários respondam perguntas sobre países, capitais e bandeiras.

2. Tecnologias utilizadas:
Java 25,
Spring Boot,
Spring Data JPA,
Spring Security,
JWT (autenticação),
MySQL 8,
Maven,
Swagger / OpenAPI.

3. Funcionalidades:
   
Cadastro de usuários.
Login com autenticação JWT.
Gerenciamento de categorias.
Consulta de perguntas.
Gerenciamento de países.
Início de partidas.
Armazenamento de informações no banco de dados.
Controle de acesso por perfil de usuário.

4. Requisitos para execução:
   
Para executar o projeto, é necessário ter instalado:
Java JDK 25.
MySQL 8.
IntelliJ IDEA ou outra IDE compatível com Java
Maven.

5. Configuração do banco de dados:
   
Crie um banco de dados no MySQL com o seguinte comando:
sql
CREATE DATABASE geochallenge:
Configure as informações de conexão com o banco de dados no arquivo application.properties, localizado em src/main/resources.
Utilize suas próprias credenciais do MySQL.

6. Como executar o projeto:
   
Baixe o código-fonte do repositório.
Abra o projeto no IntelliJ IDEA.
Configure a conexão com o banco de dados MySQL.
Aguarde o carregamento das dependências do Maven.
Execute a classe GeochallengeApplication.
Aguarde a inicialização do servidor.

7. Documentação da API:
   
Após iniciar a aplicação, a documentação dos endpoints pode ser acessada pelo Swagger:
http://localhost:8080/swagger-ui/index.html

8. Banco de dados:
   
O sistema utiliza o MySQL para persistência dos dados e Spring Data JPA para comunicação entre a aplicação e o banco de dados.

9. Projeto acadêmico:
    
Projeto desenvolvido para a disciplina de Projeto Integrador.
