package com.funfit.dao;

import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.funfit.util.DatabaseConnection;
import com.funfit.model.Batch;

public class BatchDAO {

    public boolean addBatch(Batch batch) {
        try(Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO Batches (batchId, batchName, startDate, endDate) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, batch.getBatchId());
            stmt.setString(2, batch.getBatchName());
            stmt.setString(3, batch.getStartDate());
            stmt.setString(4, batch.getEndDate());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Batch> getAllBatches() {
        List<Batch> batches = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM Batches";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()) {
                batches.add(new Batch(
                        rs.getString("batchId"),
                        rs.getString("batchName"),
                        rs.getString("startDate"),
                        rs.getString("endDate")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return batches;
    }

    public Batch getBatchById(String batchId) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM Batches WHERE batchId = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, batchId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Batch(rs.getString("batchId"), rs.getString("batchName"), rs.getString("startDate"), rs.getString("endDate"));
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateBatch(Batch batch) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE Batches SET batchName = ?, startDate = ?, endDate = ? WHERE batchId = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, batch.getBatchName());
            stmt.setString(2, batch.getStartDate());
            stmt.setString(3, batch.getEndDate());
            stmt.setString(4, batch.getBatchId());
            
            return stmt.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteBatch(String batchId) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "DELETE FROM Batches WHERE batchId = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, batchId);
            return stmt.executeUpdate() > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
