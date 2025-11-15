package GTS.model;

public class Thisinh {
  private String SoBD;
  private String Hoten;
  private String GT;
  private String NganhH;
  private double TongD;

  public Thisinh() {}
  ;

  public Thisinh(String SoBD, String Hoten, String GT, String NganhH, double TongD) {
    this.SoBD = SoBD;
    this.Hoten = Hoten;
    this.GT = GT;
    this.NganhH = NganhH;
    this.TongD = TongD;
  }
  ;

  public String getSoBD() {
    return this.SoBD;
  }

  public String getGT() {
    return this.GT;
  }

  public String getHoten() {
    return this.Hoten;
  }

  public String getNganhH() {
    return this.NganhH;
  }

  public double getTongD() {
    return this.TongD;
  }

  public void setSoBD(String SoBD) {
    this.SoBD = SoBD;
  }

  public void setHoten(String Hoten) {
    this.Hoten = Hoten;
  }

  public void setGT(String GT) {
    this.GT = GT;
  }

  public void setNganhH(String NganhH) {
    this.NganhH = NganhH;
  }

  public void setTongD(double TongD) {
    this.TongD = TongD;
  }

  public String Xettuyen() {
    if (this.TongD > 20) {
      return "Trung Tuyen";
    }
    return "Khong trung";
  }
}
