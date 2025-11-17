package dao;

import pojo.Departamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import excepciones.BusinessException;
import jdbc.ConexionJdbc;

public class DaoDepartamento extends DaoGenerico<Departamento, Integer> {

	@Override
	public void grabar(Departamento d) throws BusinessException {

		// inserta en la tabla departamento
		PreparedStatement pstmt = null;
		String sql = null;
		ResultSet rs = null;
		Integer id = null;
		try {
		Connection con = ConexionJdbc.getConnection();
		sql = "insert into departamento (nombre) values (?)";
		
		pstmt=con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
		pstmt.setString(1, d.getNombre());
		pstmt.executeUpdate();
		
		rs=pstmt.getGeneratedKeys();
		if (rs.first())  {
			id=rs.getInt(1);
			d.setIddepartamento(id);
			System.out.println("El id: " + id);
		}
		
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, d.getNombre());
			pstmt.executeUpdate();

		} catch (SQLException e) {
		
			e.printStackTrace();
			throw new BusinessException("Error al insertar");
		} finally {
			ConexionJdbc.cerrar(pstmt);
		}

	}
	
	@Override
	public void borrar(Integer id) throws BusinessException {
        PreparedStatement pstmt = null;
        String sql = "DELETE FROM departamento WHERE iddepartamento = ?";
        try {
            Connection con = ConexionJdbc.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, id);
            int filas = pstmt.executeUpdate();

            if (filas == 0) {
                throw new BusinessException("No se encontró el departamento con id: " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new BusinessException("Error al borrar");
        } finally {
            ConexionJdbc.cerrar(pstmt);
        }
    }
	
	@Override
	public void actualizar(Departamento d) throws BusinessException {
        PreparedStatement pstmt = null;
        String sql = "UPDATE departamento SET nombre = ? WHERE iddepartamento = ?";
        try {
            Connection con = ConexionJdbc.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, d.getNombre());
            pstmt.setInt(2, d.getIddepartamento());
            int filas = pstmt.executeUpdate();

            if (filas == 0) {
                throw new BusinessException("No se encontró el departamento con id: " + d.getIddepartamento());
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new BusinessException("Error al modificar");
        } finally {
            ConexionJdbc.cerrar(pstmt);
        }
    }

}