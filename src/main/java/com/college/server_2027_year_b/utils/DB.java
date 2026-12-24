package com.college.server_2027_year_b.utils;

import com.college.server_2027_year_b.entities.Genre;
import com.college.server_2027_year_b.entities.Movie;
import com.college.server_2027_year_b.entities.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class DB {

    @Value("${db.url}")
    private String url;

    @Value("${db.username}")
    private String username;

    @Value("${db.password}")
    private String password;



    private Connection connection;

    @PostConstruct
    public void init() {
        try {
            connection = getConnection();
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Database connection failed", e
            );
        }
    }

    public Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver is missing", e);
        }

        return DriverManager.getConnection(
                url, username, password
        );
    }

   public boolean isUserExist(String phone ,String email){
       boolean isUserExist = false;
        String sql = "SELECT id FROM users WHERE phone=? AND email =?";
        try(PreparedStatement ps = this.connection.prepareStatement(sql)){
           ps.setString(1,phone);
           ps.setString(2,email);
           ResultSet resultSet = ps.executeQuery();
           if (resultSet.next()){
               isUserExist = true;
           }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
       System.out.print("isUserExist: ");
       System.out.println(isUserExist);
     return isUserExist;
   }

   public boolean addUser(User user){
       boolean isAdded = true;
        String sql = "INSERT INTO users(first_name,last_name,email,age,phone,password)" +
                "VALUES(?, ?, ?, ?, ?, ?)";
        try(PreparedStatement ps = this.connection.prepareStatement(sql)){
            ps.setString(1,user.getFirstname());
            ps.setString(2,user.getLastname());
            ps.setString(3,user.getEmail());
            ps.setInt(4,user.getAge());
            ps.setString(5,user.getPhone());
            ps.setString(6,user.getPassword());

            ps.executeUpdate();
        } catch (Exception e) {
            isAdded = false;
            throw new RuntimeException(e);
        }
        return isAdded;
   }

   public boolean canLogin(String email ,String password){
       System.out.println("email: " + email);
       System.out.println("password: " + password);
       System.out.println("check!!!");
       boolean canLogin = false;
        String sql = "SELECT id FROM users WHERE email=? AND password =?";
        try(PreparedStatement ps = this.connection.prepareStatement(sql)){
            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet resultSet = ps.executeQuery();
            if (resultSet.next()){
                canLogin = true;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return canLogin;
   }


   public List<Movie> getAllMovies(){
       List<Movie> movies = new ArrayList<>();
       String sql = "SELECT movies.id," +
               "movies.name," +
               "image_url," +
               "description," +
               "genre_id," +
               "genres.name," +
               "duration_minutes " +
               "    FROM movies JOIN genres ON movies.genre_id = genres.id" ;

        try(PreparedStatement ps = this.connection.prepareStatement(sql)){
            ResultSet resultSet = ps.executeQuery();
            while (resultSet.next()){
                Movie movie = new Movie(resultSet.getInt(1),
                        resultSet.getString(2),resultSet.getString(3),resultSet.getString(4)
                ,resultSet.getInt(5),resultSet.getString(6),resultSet.getInt(7));
                movies.add(movie);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return movies;
   }

   public List<Genre> getAllGenres(){
        List<Genre> genres = new ArrayList<>();
        String sql = "SELECT id, name FROM genres";
        try(PreparedStatement ps = this.connection.prepareStatement(sql)){
            ResultSet resultSet = ps.executeQuery();
            while (resultSet.next()){
                Genre genre = new Genre(resultSet.getInt("id"),resultSet.getString("name"));
                genres.add(genre);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return genres;
   }
}