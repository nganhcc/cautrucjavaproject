package GKH;

import GKH.model.Khachhang;
import java.util.ArrayList;

public interface IKhachhang {
  void getConn();

  ArrayList<Khachhang> getKH();

  int deleteKH(Khachhang kh);

  int insertKH(Khachhang kh);
}
