package co.istad.jdbc.dao;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.model.Items;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// Concrete class implements interface (super class)
public class ItemDaoImpl implements ItemDao {

    private final Connection conn;

    public ItemDaoImpl() {
        conn = DbConfig.getInstance();
    }

    @Override
    public List<Items> findAll() {
        try {
            // Step 4: Create statement object
            Statement stmt = conn.createStatement();

            // Step 5: Start executing SQL Query
            final String sql = """
                    SELECT *
                    FROM items
                    """;

            // Step 6: Handle ResultSet
            ResultSet rs = stmt.executeQuery(sql);

            List<Items> products = new ArrayList<>();
            // Multiple rows
            while(rs.next()) {
                Items product = new Items();
                product.setId(rs.getInt("id"));
                product.setCode(rs.getString("code"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setQty(rs.getInt("qty"));
                product.setDeleted(rs.getBoolean("is_deleted"));
                products.add(product);
            }

            return products;

        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

}
