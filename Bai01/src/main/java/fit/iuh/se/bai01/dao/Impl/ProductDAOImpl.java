package fit.iuh.se.bai01.dao.Impl;

import fit.iuh.se.bai01.dao.ProductDAO;
import fit.iuh.se.bai01.entity.Product;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {
    private final DataSource datasource;
    public ProductDAOImpl(DataSource datasource) {
        this.datasource = datasource;
    }
    @Override
    public List<Product> findAll() {
        String sql = "SELECT id, name, price, image FROM product";
        List<Product> list = new ArrayList<>();
        try (
                Connection con = (Connection) this.datasource.getConnection();
                PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                Double price = rs.getDouble("price");
                String image = rs.getString("image");
                list.add(new Product(id, name, price,image));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
