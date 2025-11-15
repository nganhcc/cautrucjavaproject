package GKH.model;

public abstract class Person {
  private String SoTK;
  private String Hoten;
  private String GT;

  public Person() {}
  ;

  public Person(String SoTK, String Hoten, String GT) {
    this.SoTK = SoTK;
    this.Hoten = Hoten;
    this.GT = GT;
  }
  ;

  public String getSoTK() {
    return this.SoTK;
  }

  public String getHoten() {
    return this.Hoten;
  }

  public String getGT() {
    return this.GT;
  }

  public void setSoTK(String SoTK) {
    this.SoTK = SoTK;
  }

  public void setHoten(String Hoten) {
    this.Hoten = Hoten;
  }

  public void setGT(String GT) {
    this.GT = GT;
  }

  public abstract String Khuyenmai();
}
