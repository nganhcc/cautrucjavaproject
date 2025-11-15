package GKH.ui;
import GKH.model.Khachhang;
import GKH.dao.XLKH;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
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

public class GUI_insertKH extends JFrame implements ActionListener {
  private JTextField txtSoTK, txtHoten, txtGT, txtSodu;
  private JComboBox<String> cboDiachi;
  private JButton btnThem;
  private JTable table;
  private DefaultTableModel model;
  private XLKH dao;

  @Override
  public void actionPerformed(ActionEvent e) {
    insertKhachhang();
  }

  public GUI_insertKH() {
    setTitle("Quan li khach hang");
    setSize(700, 400);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());

    dao = new XLKH();
    dao.getConn();

    // form input
    JPanel pnlInput = new JPanel(new GridLayout(6, 2, 5, 5));

    pnlInput.add(new JLabel("So TK: "));
    txtSoTK = new JTextField();
    pnlInput.add(txtSoTK);

    pnlInput.add(new JLabel("Ho Ten: "));
    txtHoten = new JTextField();
    pnlInput.add(txtHoten);

    pnlInput.add(new JLabel("Gioi Tinh: "));
    txtGT = new JTextField();
    pnlInput.add(txtGT);

    pnlInput.add(new JLabel("Dia chi: "));
    cboDiachi = new JComboBox(new String[] {"Ha Noi", "Hai Phong", "TP Ho Chi Minh"});
    pnlInput.add(cboDiachi);

    pnlInput.add(new JLabel("So Du: "));
    txtSodu = new JTextField();
    pnlInput.add(txtSodu);

    pnlInput.add(new JLabel());
    btnThem = new JButton("Them khach hang");
    pnlInput.add(btnThem);

    add(pnlInput, BorderLayout.NORTH);

    // table
    model =
        new DefaultTableModel(
            new Object[] {"So TK", "Ho ten", "Gioi tinh", "Dia chi", "So du", "Khuyen mai"}, 0);
    table = new JTable(model);
    add(new JScrollPane(table), BorderLayout.CENTER);

    loadDataToTable();

    // Button event
    btnThem.addActionListener(this);
  }

  private void loadDataToTable() {
    model.setRowCount(0);
    ArrayList<Khachhang> listKH = dao.getKH();
    for (Khachhang kh : listKH) {
      model.addRow(
          new Object[] {
            kh.getSoTK(), kh.getHoten(), kh.getGT(), kh.getDiachi(), kh.getSodu(), kh.Khuyenmai()
          });
    }
  }

  private void insertKhachhang() {
    try {
      Khachhang kh = new Khachhang();
      kh.setSoTK(txtSoTK.getText());
      kh.setHoten(txtHoten.getText());
      kh.setGT(txtGT.getText());
      kh.setDiachi(cboDiachi.getSelectedItem().toString());
      kh.setSodu(new BigDecimal(txtSodu.getText()));
      int results = dao.insertKH(kh);
      if (results > 0) {
        loadDataToTable();
      }
    } catch (Exception e) {
      System.out.println("Error");
    }
  }
}
