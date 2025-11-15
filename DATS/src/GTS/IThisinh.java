package GTS;

import GTS.model.Thisinh;
import java.util.ArrayList;

public interface IThisinh {
  void getConn();

  ArrayList<Thisinh> getTS();

  ArrayList<Thisinh> getTS(String nh);

  int insertTS(Thisinh ts);

  int deleteTS(Thisinh ts);

  int deleteTS(String nh);
}
