package com.darknesstcg.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.darknesstcg.model.Producto;
import com.darknesstcg.model.dto.ProductoCatalogoDTO;

public class ProductoDAO {
	
	public ProductoDAO(){		
	}
	
	/**
	 * Encontrar producto por su id. 
	 * @param id
	 * @return producto
	 */
	public Producto findById (Connection c, Long id) throws SQLException{
		
		String consulta = "SELECT *" +
						"FROM producto" +
						"WHERE id_producto = ?";
		
		try (PreparedStatement statement = c.prepareStatement(consulta)) {
	        statement.setLong(1, id);

	        try (ResultSet row = statement.executeQuery()) {
	            if (!row.next()) {
	                return null;
	            }

	            Producto product = new Producto();
	            product.setIdProducto(row.getLong("id_producto"));
	            product.setIdCategoria(row.getLong("id_categoria"));
	            product.setIdTipo(row.getLong("id_tipo"));
	            product.setIdExpansion(row.getObject("id_expansion", Long.class));
	            product.setIdRareza(row.getObject("id_rareza", Long.class));
	            product.setPrecio(row.getBigDecimal("precio"));
	            product.setStock(row.getInt("stock"));
	            product.setJuego(row.getString("juego"));
	            product.setEstadoConservacion(row.getString("estado_conservacion"));
	            return product;
	        }
	    }
	}
	
	
}