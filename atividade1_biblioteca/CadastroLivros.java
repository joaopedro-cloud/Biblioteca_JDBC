package JDBC_1Pratica.atividade1_biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement; // Mudamos para o Statement simples
import java.util.Scanner;

public class CadastroLivros {

    private static final String URL = "jdbc:mysql://localhost:3306/java_tarde_jdbc";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1. Lendo os dados do teclado
        System.out.println("=== CADASTRO DE LIVROS ===");

        System.out.print("Digite o título do livro: ");
        String titulo = teclado.nextLine();

        System.out.print("Digite o ano de publicação: ");
        int anoPublicacao = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Digite o ISBN (13 dígitos): ");
        String isbn = teclado.nextLine();

        System.out.print("Digite o ID do Autor deste livro: ");
        int autorId = teclado.nextInt();

        // Criamos as variáveis do JDBC aqui fora para poder fechar no 'finally' depois
        Connection conn = null;
        Statement stmt = null;

        try {
            // 2. Abrindo a conexão do jeito tradicional
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // 3. Criando o objeto que envia comandos SQL
            stmt = conn.createStatement();

            // 4. Montando a Query SQL juntando (concatenando) as variáveis
            // Atenção: Textos (titulo e isbn) precisam de aspas simples ' no banco!
            String sql = "INSERT INTO Livros (titulo, ano_publicacao, isbn, autor_id) VALUES ("
                    + "'" + titulo + "', "
                    + anoPublicacao + ", "
                    + "'" + isbn + "', "
                    + autorId + ")";

            // 5. Executando o comando no banco
            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("\n Sucesso: O livro '" + titulo + "' foi salvo no banco!");
            }

        } catch (SQLException e) {
            System.err.println("\n Erro no banco de dados: " + e.getMessage());
        } finally {
            // 6. Fechando tudo manualmente no final, bem passo a passo
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexões: " + e.getMessage());
            }
            teclado.close();
        }
    }
}