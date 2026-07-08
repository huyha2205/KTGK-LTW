package dao;

import model.Product;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public List<Product> getAll() {

        List<Product> list = new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "select * from products";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()){

                Product p = new Product();

                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));

                list.add(p);
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    public void insert(Product p){

        try{

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "insert into products(name,price) values(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,p.getName());
            ps.setDouble(2,p.getPrice());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void delete(int id){

        try{

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "delete from products where id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public Product findById(int id){

        Product p = null;

        try{

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "select * from products where id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                p = new Product();

                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return p;
    }

    public void update(Product p){

        try{

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "update products set name=?,price=? where id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,p.getName());
            ps.setDouble(2,p.getPrice());
            ps.setInt(3,p.getId());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}