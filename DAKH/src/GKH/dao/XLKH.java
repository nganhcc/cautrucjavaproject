package GKH.dao;

import GKH.IKhachhang;
import GKH.model.Khachhang;
import java.sql.*;
import java.util.*;

public class XLKH implements IKhachhang {
  private Connection conn;

  @Override
  public void getConn() {
    try {
      String url =
          "jdbc:sqlserver://localhost:1433;databaseName=DLKH;integratedSecurity=true;encrypt=false;";
      conn = DriverManager.getConnection(url);
      System.out.println("Success");
    } catch (Exception e) {
      System.out.println("Failed" + e.getMessage());
    }
  }

  @Override
  public ArrayList<Khachhang> getKH() {
    try {
      Statement stmt = conn.createStatement();
      ResultSet rs = stmt.executeQuery("SELECT * FROM tbKhachhang");

      ArrayList<Khachhang> kh = new ArrayList();
      while (rs.next()) {
        Khachhang nkh = new Khachhang();
        nkh.setSoTK(rs.getString("SoTK"));
        nkh.setHoten(rs.getString("Hoten"));
        nkh.setGT(rs.getString("GT"));
        nkh.setDiachi(rs.getString("Diachi"));
        nkh.setSodu(rs.getBigDecimal("Sodu"));
        kh.add(nkh);
        System.out.println(
            rs.getString("SoTK") + " - " + rs.getString("Hoten") + " - " + rs.getString("GT"));
      }
      return kh;
    } catch (SQLException ex) {
      System.out.println("Failed" + ex.getMessage());
      return null;
    }
  }

  @Override
  public int deleteKH(Khachhang kh) {
    try {
      String query = "DELETE FROM tbKhachhang WHERE SoTK = ?";

      PreparedStatement stmt = conn.prepareStatement(query);
      stmt.setString(1, kh.getSoTK());
      int rows = stmt.executeUpdate();
      if (rows > 0) {
        System.out.println("success");
      } else {
        System.out.println("failed");
      }
      return rows;
    } catch (SQLException ex) {
      System.out.println("Failed" + ex.getMessage());
      return 0;
    }
  }

  @Override
  public int insertKH(Khachhang kh) {
    try {
      String query = "Insert into tbKhachhang(SoTK, Hoten, GT, Diachi, Sodu) values (?,?,?,?,?);";
      PreparedStatement stmt = conn.prepareStatement(query);
      stmt.setString(1, kh.getSoTK());
      stmt.setString(2, kh.getHoten());
      stmt.setString(3, kh.getGT());
      stmt.setString(4, kh.getDiachi());
      stmt.setBigDecimal(5, kh.getSodu());
      int rows = stmt.executeUpdate();
      if (rows > 0) {
        System.out.println("success");
      } else {
        System.out.println("failed");
      }
      return rows;
    } catch (SQLException ex) {
      System.out.println("Failed" + ex.getMessage());
      return 0;
    }
  }
}
