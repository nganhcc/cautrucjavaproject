package GSach.gui;

import GSach.db.XLSach;
import GSach.model.Sach;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class GUI_SA extends JFrame {
  private XLSach db;

  private DefaultTableModel model;
  private JTable table;

  private JComboBox cmbNxb;
  private JLabel lbMas;
  private JLabel lbTens;
  private JLabel lbNxb;
  private JLabel lbNamxb;
  private JLabel lbGia;

  private JTextField txtMas;
  private JTextField txtTens;
  private JTextField txtNxb;
  private JTextField txtNamxb;
  private JTextField txtGia;

  private JButton btnEdit;

  public GUI_SA() {
    db = new XLSach();
    db.getCon();

    setTitle("Quan li sach");
    setSize(700, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());

    // input
    JPanel pnlInp = new JPanel(new GridLayout(6, 2, 5, 5));

    lbMas = new JLabel("Ma sach: ");
    pnlInp.add(lbMas);
    txtMas = new JTextField();
    pnlInp.add(txtMas);

    lbTens = new JLabel("Ten sach: ");
    pnlInp.add(lbTens);
    txtTens = new JTextField();
    pnlInp.add(txtTens);

    lbNxb = new JLabel("Nha Xuat ban: ");
    pnlInp.add(lbMas);
    cmbNxb = new JComboBox(new String[] {"Kim Đồng", "Giáo dục", "Sư phạm", "Thanh niên"});
    cmbNxb.setSelectedIndex(-1);
    pnlInp.add(cmbNxb);

    lbNamxb = new JLabel("Nam Xuat Ban: ");
    pnlInp.add(lbNamxb);
    txtNamxb = new JTextField();
    pnlInp.add(txtNamxb);

    lbGia = new JLabel("Gia: ");
    pnlInp.add(lbGia);
    txtGia = new JTextField();
    pnlInp.add(txtGia);

    pnlInp.add(new JLabel());
    btnEdit = new JButton("Edit");
    pnlInp.add(btnEdit);

    add(pnlInp, BorderLayout.NORTH);

    // table
    model =
        new DefaultTableModel(
            new Object[] {"MaS", "TenS", "NhaXB", "NamXB", "Gia", "Khuyenmai"}, 0);
    table = new JTable(model);
    add(new JScrollPane(table), BorderLayout.CENTER);

    loadDataToTable();

    btnEdit.addActionListener(
        new ActionListener() {
          public void actionPerformed(ActionEvent e) {
            xlEdit();
          }
        });
  }

  void loadDataToTable() {
    ArrayList<Sach> manySach = db.getSA();
    model.setRowCount(0);
    for (Sach sach : manySach) {
      model.addRow(
          new Object[] {
            sach.getMas(),
            sach.getTens(),
            sach.getNxb(),
            sach.getNamxb(),
            sach.getGia(),
            sach.Khuyenmai()
          });
    }
  }

  void xlEdit() {
    Sach sach = new Sach();
    sach.setMas(this.txtMas.getText());
    sach.setTens(this.txtTens.getText());
    sach.setNxb(this.cmbNxb.getSelectedItem().toString());
    sach.setNamxb(Integer.parseInt(this.txtNamxb.getText()));
    sach.setGia(Double.parseDouble(this.txtGia.getText()));
    int rows = db.editSach(sach);
    if (rows > 0) {
      loadDataToTable();
    }
  }
}
