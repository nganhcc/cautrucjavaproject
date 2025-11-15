package GSach.model;

import java.math.BigDecimal;

public class Sach {
  private String mas;
  private String tens;
  private String nhaxb;
  private String ngayxb;
  private BigDecimal gia;
  private bool avail;

  Sach() {}
  ;

  Sach(String mas, String tens, String nhaxb, String ngayxb, BigDecimal gia, bool avail) {
    this.mas = mas;
    this.tens = tens;
    this.nhaxb = nhaxb;
    this.ngayxb = ngayxb;
    this.gia = gia;
    this.avail = avail;
  }
}
