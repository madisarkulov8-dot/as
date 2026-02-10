package org.example.abobus.dao;

import org.example.abobus.DB;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;
import Player.Player;

@Repository
public class Playerdao {



    public int insertPlayer(Player m) throws SQLException {
        String sql = "INSERT INTO players(name, age, sport) VALUES (?, ?, ?) RETURNING id";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setInt(2, m.getAge());
            ps.setString(3, m.getSport());

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                int id = rs.getInt(1);
                m.setId(id);
                return id;
            }
        }
    }

    public void PlayersaddColumn(String name) throws SQLException{
        String sql = "ALTER TABLE players ADD COLUMN " + name + " VARCHAR(320)";

        try (Connection con = DB.getConnection();
             Statement abob = con.createStatement()) {
            abob.execute(sql);
        }
    }

    public List<Player> getAllPlayers() throws SQLException {
        String sql = "SELECT id, name, age, sport FROM players ORDER BY id";
        List<Player> list = new ArrayList<>();

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Player(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("sport")
                ));
            }
        }
        return list;
    }

    public boolean updatePlayerYear(int id, int newAge) throws SQLException {
        String sql = "UPDATE players SET age = ? WHERE id = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, newAge);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean updatePLayerName(int id, String newName) throws SQLException{
        String sql = "UPDATE players SET name = ? WHERE id = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newName);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean updatePlayerSport(int id, String newSport) throws SQLException{
        String sql = "UPDATE players SET sport = ? WHERE id = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, newSport);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean deletePlayer(int id) throws SQLException {
        String sql = "DELETE FROM players WHERE id = ?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}
