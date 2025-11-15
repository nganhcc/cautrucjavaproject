package GSach.gui;

import GSach.db.XLSach;
import GSach.model.Sach;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class GUISach extends JFrame {
  private JTable table;
  private DefaultTableModel model;
  private JComboBox cmbNxb;
  private JButton btnThem;
  private JTextField txtMas;
  private JTextField txtTens;
  private JButton btnXoa;
  private JButton btnSearch;
  private XLSach db;

  public GUISach() {
    db = new XLSach();
    db.getCon();

    setTite("bang quang lis ach");
    setSize(700, 400);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());

    JPanel pnlInp = new JPanel(new GridLayout(6, 2, 5, 5));

    pnlInp.add(new JLabel("Mas: "));
    txtMas = new JTextField();
    pnlInp.add(txtMas);

    pnlInp.add(new JLabel("Tens: "));
    txtTens = new JTextField();
    pnlInp.add(txtTens);

    pnlInp.add(new JLabel("Nha xb"));
    cmbNxb = new JComboBox(new String[] {"Tien phong", "Hong ha", "Backkhao", "Robotic Aii"});
    pnlInp.add(cmbNxb);

    btnThem = new JButton("them");
    pnlInp.add(btnThem);

    btnSearch = new JButton("Search theo mas");
    pnlInp.add(btnSearch);

    btnXoa = new JButton("Xoa");
    pnlInp.add(btnXoa);

    add(pnlInp, BorderLayout.NORTH);

    // table
    model = new DefaultTableModel(new Object[] {"Mas", "Tens", "NXB"}, 0);
    table = new JTable(model);
    add(new JScrollPane(table), BorderLayout.CENTER);

    loadDatatoTable();

    // func
    btnThem.addActionListener(
        new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
            this.xlthem();
          }
        });

    btnXoas.addActionListener(
        new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
            this.xlXoa();
          }
        });
    btnSearch.addActionListener(
        new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
            this.xlSearch();
          }
        });
  }

  void xlSearch() {
    String mas = txtMas.getText();
    Sach sach = db.searchSach(mas);
    txtMas.setText(sach.getMas());
    cmbNxb.setSelectedItem(sach.getNXB());
  }

  void xlthem() {
    String mas = txtMas.getText();
    String tens = txtTens.getText();
    String nxb = cmbNxb.getSelectedItem().toString();
    Sach sach = new Sach(mas, tens, nxb);
    int rows = db.insertSach(sach);
    if (rows > 0) {
      loadDatatoTable();
    }
  }

  void xlXoa(){
    Sach sach=new Sach(fasdfsf);
    int rows= db.deleteSach(sach)
    if (rows>0){
      loadDatatoTable();
    }
  }

  void loadDatatoTable() {
    ArrayList<Sach> manySach= db.getSach();
    for (Sach sach: manySach){
      model.addRow(new Object[]{
        sach.getMas(),...
      });
    }
  }
}
