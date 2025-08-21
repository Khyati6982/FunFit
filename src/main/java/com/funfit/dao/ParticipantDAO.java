package com.funfit.dao;

import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.funfit.util.DatabaseConnection;
import com.funfit.model.Participant;

public class ParticipantDAO {
    
    public boolean addParticipant(Participant participant) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO Participants (name, age, email, batchId) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, participant.getName());
            stmt.setInt(2, participant.getAge());
            stmt.setString(3, participant.getEmail());
            stmt.setString(4, participant.getBatchId());
            return stmt.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Participant> getAllParticipants() {
        List<Participant> participants = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM Participants";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()) {
                participants.add(new Participant(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("batchId")
                ));
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return participants;
    }

    public Participant getParticipantById(int id) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM Participants WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return new Participant(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("email"), rs.getString("batchId"));
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateParticipant(Participant participant) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE Participants SET name = ?, age = ?, email = ?, batchId = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, participant.getName());
            stmt.setInt(2, participant.getAge());
            stmt.setString(3, participant.getEmail());
            stmt.setString(4, participant.getBatchId());
            stmt.setInt(5, participant.getId());
            
            return stmt.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteParticipant(int id) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "DELETE FROM Participants WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Participant> getParticipantsByQuery(String name, String batchId, Integer minAge, Integer maxAge) {
        List<Participant> participants = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection()) {
            StringBuilder sql = new StringBuilder("SELECT * FROM Participants WHERE 1=1");

            if (name != null && !name.isEmpty()) {
                sql.append(" AND name LIKE ?");
            }
            if (batchId != null && !batchId.isEmpty()) {
                sql.append(" AND batchId = ?");
            }
            if (minAge != null) {
                sql.append(" AND age >= ?");
            }
            if (maxAge != null) {
                sql.append(" AND age <= ?");
            }

            PreparedStatement stmt = conn.prepareStatement(sql.toString());

            int paramIndex = 1;
            if (name != null && !name.isEmpty()) {
                stmt.setString(paramIndex++, "%" + name + "%");
            }
            if (batchId != null && !batchId.isEmpty()) {
                stmt.setString(paramIndex++, batchId);
            }
            if (minAge != null) {
                stmt.setInt(paramIndex++, minAge);
            }
            if (maxAge != null) {
                stmt.setInt(paramIndex++, maxAge);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                participants.add(new Participant(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("batchId")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return participants;
    }
}
