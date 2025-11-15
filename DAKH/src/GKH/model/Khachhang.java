package GKH.model;

import java.math.BigDecimal;

public class Khachhang extends Person {
  private String Diachi;
  private BigDecimal Sodu;

  public Khachhang() {
    super();
  }
  ;

  public Khachhang(String SoTK, String Hoten, String GT, String Diachi, BigDecimal Sodu) {
    super(SoTK, Hoten, GT);
    this.Diachi = Diachi;
    this.Sodu = Sodu;
  }
  ;

  public String getDiachi() {
    return this.Diachi;
  }

  public BigDecimal getSodu() {
    return this.Sodu;
  }

  public void setDiachi(String Diachi) {
    this.Diachi = Diachi;
  }

  public void setSodu(BigDecimal Sodu) {
    this.Sodu = Sodu;
  }

  @Override
  public String Khuyenmai() {
    String tmp = "";
    if (this.getGT() == "Nữ") {
      tmp = "Khuyen mai";
    }
    return tmp;
  }
}
