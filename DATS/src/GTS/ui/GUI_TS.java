package GTS.ui;

import GTS.dao.XLTS;
import GTS.model.Thisinh;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class GUI_TS extends JFrame implements ActionListener {
  private JComboBox cboNganhH;
  private JButton btnXoa;
  private JTable table;
  private DefaultTableModel model;
  private XLTS dao;

  @Override
  public void actionPerformed(ActionEvent e) {
    deleteTS();
  }

  public GUI_TS() {
    setTitle("Quan li sinh vien");
    setSize(700, 400);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());

    dao = new XLTS();
    dao.getConn();

    // input to delete
    JPanel pnlInput = new JPanel();
    pnlInput.add(new JLabel("Nganh Hoc: "));
    cboNganhH = new JComboBox(new String[] {"HTTT", "TTNT", "KTPM", "CNTT"});
    pnlInput.add(cboNganhH);

    pnlInput.add(new JLabel());
    btnXoa = new JButton("Xoa cac hoc sinh");
    pnlInput.add(btnXoa);
    add(pnlInput, BorderLayout.NORTH);

    // table
    model =
        new DefaultTableModel(
            new Object[] {"SoBD", "Hoten", "GT", "NganhH", "TongD", "XetTuyen"}, 0);
    table = new JTable(model);
    add(table, BorderLayout.CENTER);
    loadDataToTable();
    btnXoa.addActionListener(this);
  }

  public void deleteTS() {
    String nh = cboNganhH.getSelectedItem().toString();
    int rows = dao.deleteTS(nh);
    if (rows > 0) {
      loadDataToTable();
    } else {
      System.out.println("fail");
    }
  }

  public void loadDataToTable() {
    model.setRowCount(0);
    ArrayList<Thisinh> ts = dao.getTS();
    for (Thisinh ots : ts) {
      model.addRow(
          new Object[] {
            ots.getSoBD(),
            ots.getHoten(),
            ots.getGT(),
            ots.getNganhH(),
            ots.getTongD(),
            ots.Xettuyen()
          });
    }
  }
}
