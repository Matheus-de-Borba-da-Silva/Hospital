package org.example.DAO;

import org.example.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class PacienteDAO {

    public void cadastrarPaciente(String nome, String cpf, LocalDate dataNascimento, String cidade, String estado) throws SQLException {
        String sql = """
                INSERT into paciente (nome, cpf, data_nascimento, cidade, estado) VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, cpf);
            stmt.setDate(3, java.sql.Date.valueOf(dataNascimento));
            stmt.setString(4, cidade);
            stmt.setString(5, estado);

            stmt.executeUpdate();
        }
    }
}

