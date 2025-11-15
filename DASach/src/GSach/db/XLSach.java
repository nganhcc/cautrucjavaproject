package GSach.db;

import GSach.iface.ISach;
import GSach.model.Sach;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class XLSach implements ISach {
  private Connection con;

  @Override
  public void getCon() {
    try {
      String url =
          "jdbc:sqlserver://localhost:1433;databasename=DLS;integratedSecurity=True;encrypt=False;";
      con = DriverManager.getConnection(url);
      System.out.println("Connected to database server!");
    } catch (SQLException e) {
      System.out.println("Failed to connect to database server: " + e.getMessage());
    }
  }

  @Override
  public ArrayList<Sach> getSach() {
    ArrayList<Sach> manySach = new ArrayList();
    try {
      String sql = "Selct * from tbSach;";
      PreparedStatement stmt = con.prepareStatement(sql);
      ResultSet rs = stmt.executeQuery();
      while (rs.next()) {
        Sach newsach = new Sach();
        newsach.setMas(rs.getString("mas"));
        // ..
        manySach.add(newsach);
      }
      return manySach;
    } catch (SQLException e) {

    }
  }

  @Override
  public int insertSach(Sach sach) {
    try {
      String sql = "insert into tbsach(mas, tens,....) values (?,?,?,..);";
      PreparedStatement stmt = con.prepareStatement(sql);
      stmt.setString(1, sach.getmas());
      // ....
      int rows = stmt.executeUpdate();
      if (rows >= 0) {
        return rows;
      } else {
        return -1;
      }
    } catch (SQLException e) {
      return -1;
    }
  }
}
