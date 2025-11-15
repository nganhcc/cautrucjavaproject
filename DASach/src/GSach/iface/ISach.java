package GSach.iface;

import GSach.model.Sach;
import java.util.ArrayList;

public interface ISach {
  void getCon();

  ArrayList<Sach> getSach();

  void deleteSach(Sach sach);

  void insertSach(Sach sach);

  void updateSach(Sach sach);

  Sach getSachByNXB(String nxb);
}
