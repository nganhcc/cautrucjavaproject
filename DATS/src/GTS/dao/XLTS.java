package GTS.dao;

import GTS.IThisinh;
import GTS.model.Thisinh;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class XLTS implements IThisinh {
  private Connection conn;

  @Override
  public void getConn() {
    try {
      String url =
          "jdbc:sqlserver://localhost:1433;databaseName=DLTS;integratedSecurity=true;encrypt=false;";
      conn = DriverManager.getConnection(url);
      System.out.println("Success");
    } catch (SQLException ex) {
      System.out.println("Failed: " + ex.getMessage());
    }
  }

  @Override
  public ArrayList<Thisinh> getTS() {
    try {
      Statement stmt = conn.createStatement();
      ResultSet rs = stmt.executeQuery("Select * from tbThisinh;");
      ArrayList<Thisinh> ts = new ArrayList<Thisinh>();
      while (rs.next()) {
        Thisinh nts =
            new Thisinh(
                rs.getString("SoBD"),
                rs.getString("Hoten"),
                rs.getString("GT"),
                rs.getString("NganhH"),
                rs.getDouble("TongD"));
        ts.add(nts);
      }
      System.out.println("Success");
      return ts;
    } catch (SQLException ex) {
      System.out.println("Fail " + ex.getMessage());
      return null;
    }
  }

  @Override
  public int deleteTS(Thisinh ts) {
    try {
      PreparedStatement stmt = conn.prepareStatement("Delete from tbThisinh where SoBD=?");
      stmt.setString(1, ts.getSoBD());
      int rows = stmt.executeUpdate();
      if (rows > 0) {
        System.out.println(("Sucess"));
        return rows;
      } else {
        System.out.println("Fail");
        return 0;
      }
    } catch (SQLException ex) {
      System.out.println("Fail " + ex.getMessage());
      return 0;
    }
  }

  @Override
  public int deleteTS(String nh) {
    try {
      PreparedStatement stmt = conn.prepareStatement("Delete from tbThisinh where NganhH=?");
      stmt.setString(1, nh);
      int rows = stmt.executeUpdate();
      if (rows > 0) {
        System.out.println(("Sucess"));
        return rows;
      } else {
        System.out.println("Fail");
        return 0;
      }
    } catch (SQLException ex) {
      System.out.println("Fail " + ex.getMessage());
      return 0;
    }
  }

  @Override
  public ArrayList<Thisinh> getTS(String nh) {
    try {
      Statement stmt = conn.createStatement();
      ResultSet rs = stmt.executeQuery("select * from tbThisinh where NganhH= " + nh);
      ArrayList<Thisinh> ts = new ArrayList<Thisinh>();
      while (rs.next()) {
        Thisinh nts =
            new Thisinh(
                rs.getString("SoBD"),
                rs.getString("Hoten"),
                rs.getString("GT"),
                rs.getString("NganhH"),
                rs.getDouble("TongD"));
        ts.add(nts);
      }
      System.out.println("Success");
      return ts;
    } catch (SQLException ex) {
      System.out.println("fail" + ex.getMessage());
      return null;
    }
  }

  @Override
  public int insertTS(Thisinh ts) {
    try {
      PreparedStatement stmt =
          conn.prepareStatement(
              "Insert into tbThisinh (SoBD, Hoten, GT, NganhH, TongD) values (?,?,?,?,?);");
      stmt.setString(1, ts.getSoBD());
      stmt.setString(2, ts.getHoten());
      stmt.setString(3, ts.getGT());
      stmt.setString(4, ts.getNganhH());
      stmt.setDouble(5, ts.getTongD());
      int rows = stmt.executeUpdate();
      if (rows > 0) {
        System.out.println(("Sucess"));
        return rows;
      } else {
        System.out.println("Fail");
        return 0;
      }
    } catch (SQLException ex) {
      System.out.println("Fail " + ex.getMessage());
      return 0;
    }
  }
}
