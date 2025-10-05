package br.com.fiap.apivitalcadastro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.*;

@Service
public class PessoaService {

    @Autowired
    private DataSource dataSource;

    public Double calcularImc(Double peso, Double altura) {
        try (Connection conn = dataSource.getConnection()) {
            CallableStatement stmt = conn.prepareCall("{? = call CALCULAR_IMC(?, ?)}");
            stmt.registerOutParameter(1, Types.NUMERIC);
            stmt.setDouble(2, peso);
            stmt.setDouble(3, altura);
            stmt.execute();
            return stmt.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }


}
