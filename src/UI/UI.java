package UI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import model.Major;
import service.AdmissionCalculator;
import service.DataRepository;

public class UI extends JFrame {
    private AdmissionCalculator calculator = new AdmissionCalculator();
    private DataRepository repository = new DataRepository(); 

    //PHẦN 1: XÉT TUYỂN ĐẠI HỌC
    private JComboBox<String> cbMon1, cbMon2, cbMon3;
    private JTextField txtDiem1, txtDiem2, txtDiem3;
    private JComboBox<String> cbKhuVuc, cbDoiTuong;
    
    private JTable tblResult;
    private DefaultTableModel tableModel;
    
    //PHẦN 2: GỢI Ý TỔ HỢP
    private JTextField[] txtDiemMonLop12 = new JTextField[11];
    private JLabel lblGoiYToHop;

    public UI() {
        setTitle("Hệ Thống Tư Vấn Tuyển Sinh Thông Minh 2.0");
        setSize(1000, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20)); 

        //PHẦN 1: XÉT TUYỂN ĐẠI HỌC
        JLabel lblHeader1 = new JLabel("PHẦN 1: TÍNH ĐIỂM XÉT TUYỂN ĐẠI HỌC");
        lblHeader1.setFont(new Font("Arial", Font.BOLD, 20));
        lblHeader1.setForeground(new Color(0, 102, 204));
        lblHeader1.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblHeader1);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Panel nhập môn và điểm
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
            "Thông tin môn thi và điểm số",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14), new Color(0, 102, 204)
        ));
        
        String[] dsMon = {"Toán", "Ngữ văn", "Tiếng Anh", "Tiếng Trung", "Tiếng Nhật", 
                          "Vật lý", "Hóa học", "Sinh học", "Lịch sử", "Địa lý", 
                          "Giáo dục KT&PL", "Năng khiếu"};
        
        cbMon1 = new JComboBox<>(dsMon); cbMon1.setSelectedIndex(0);
        cbMon2 = new JComboBox<>(dsMon); cbMon2.setSelectedIndex(1);
        cbMon3 = new JComboBox<>(dsMon); cbMon3.setSelectedIndex(2);
        
        txtDiem1 = new JTextField(); formatInput(txtDiem1);
        txtDiem2 = new JTextField(); formatInput(txtDiem2);
        txtDiem3 = new JTextField(); formatInput(txtDiem3);

        JPanel pnlM1 = new JPanel(new BorderLayout(10, 0)); 
        pnlM1.add(cbMon1, BorderLayout.WEST); 
        pnlM1.add(txtDiem1, BorderLayout.CENTER);
        
        JPanel pnlM2 = new JPanel(new BorderLayout(10, 0)); 
        pnlM2.add(cbMon2, BorderLayout.WEST); 
        pnlM2.add(txtDiem2, BorderLayout.CENTER);
        
        JPanel pnlM3 = new JPanel(new BorderLayout(10, 0)); 
        pnlM3.add(cbMon3, BorderLayout.WEST); 
        pnlM3.add(txtDiem3, BorderLayout.CENTER);

        inputPanel.add(new JLabel("Môn 1:")); inputPanel.add(pnlM1);
        inputPanel.add(new JLabel("Môn 2:")); inputPanel.add(pnlM2);
        inputPanel.add(new JLabel("Môn 3:")); inputPanel.add(pnlM3);

        //THÊM KHU VỰC VÀ ĐỐI TƯỢNG
        String[] dsKhuVuc = {"KV3 (Không ưu tiên)", "KV2 (+0.25đ)", "KV2-NT (+0.5đ)", "KV1 (+0.75đ)"};
        String[] dsDoiTuong = {"Không thuộc diện ưu tiên", 
                               "ĐT1 (+2.0đ - Dân tộc thiểu số KV1, Con liệt sĩ...)", 
                               "ĐT2 (+1.0đ - Dân tộc thiểu số, Con thương binh...)"};
        
        cbKhuVuc = new JComboBox<>(dsKhuVuc);
        cbDoiTuong = new JComboBox<>(dsDoiTuong);
        
        inputPanel.add(new JLabel("Khu vực:")); inputPanel.add(cbKhuVuc);
        inputPanel.add(new JLabel("Đối tượng:")); inputPanel.add(cbDoiTuong);

        mainPanel.add(inputPanel);
        setupArrowNavigation(txtDiem1, txtDiem2, txtDiem3);

        // Buttons Phần 1
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        JButton btnTinh = createStyledButton("TÍNH ĐIỂM & GỢI Ý", new Color(51, 153, 255));
        JButton btnReset = createStyledButton("LÀM MỚI", new Color(180, 180, 180));
        
        buttonPanel.add(btnTinh);
        buttonPanel.add(btnReset);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        mainPanel.add(buttonPanel);

        // Bảng kết quả Phần 1
        String[] columnNames = {"Tên Trường", "Tên Ngành", "Điểm 2025", "Điểm 2024", "Điểm 2023", "Tổ Hợp"};
        tableModel = new DefaultTableModel(columnNames, 0);
        tblResult = new JTable(tableModel);
        
        tblResult.getColumnModel().getColumn(0).setPreferredWidth(180); 
        tblResult.getColumnModel().getColumn(1).setPreferredWidth(180); 
        tblResult.getColumnModel().getColumn(2).setPreferredWidth(70); 
        tblResult.getColumnModel().getColumn(3).setPreferredWidth(70); 
        tblResult.getColumnModel().getColumn(4).setPreferredWidth(70); 
        tblResult.getColumnModel().getColumn(5).setPreferredWidth(120); 
        tblResult.setRowHeight(25); 
        
        JScrollPane tableScroll = new JScrollPane(tblResult);
        tableScroll.setPreferredSize(new Dimension(900, 200));
        
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        JLabel lblDanhSach = new JLabel("Danh sách trường/ngành đủ điểm (theo mức 2025):");
        lblDanhSach.setFont(new Font("Arial", Font.BOLD, 13));
        lblDanhSach.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblDanhSach);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        mainPanel.add(tableScroll);

        //PHẦN 2: GỢI Ý TỔ HỢP DỰA VÀO ĐIỂM LỚP 12
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(950, 2));
        mainPanel.add(sep);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JLabel lblHeader2 = new JLabel("PHẦN 2: GỢI Ý TỔ HỢP THEO ĐIỂM TRUNG BÌNH LỚP 12");
        lblHeader2.setFont(new Font("Arial", Font.BOLD, 20));
        lblHeader2.setForeground(new Color(255, 102, 0));
        lblHeader2.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblHeader2);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JPanel inputPanel2 = new JPanel(new GridLayout(6, 4, 8, 10));
        inputPanel2.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(255, 102, 0), 2),
            "Nhập điểm trung bình các môn học lớp 12",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14), new Color(255, 102, 0)
        ));

        // Tên hiển thị trên giao diện
        String[] tenMon12_UI = {"Toán", "Ngữ văn", "Tiếng Anh", "Vật lí", "Hóa học", "Sinh học", 
                                "Lịch sử", "Địa lí", "GDCD", "Công nghệ", "Tin học"};
        
        for (int i = 0; i < 11; i++) {
            inputPanel2.add(new JLabel(tenMon12_UI[i] + ":"));
            txtDiemMonLop12[i] = new JTextField();
            formatInput(txtDiemMonLop12[i]);
            inputPanel2.add(txtDiemMonLop12[i]);
        }
        
        // Thêm 1 ô trống để cân đối layout 6x4
        inputPanel2.add(new JLabel(""));
        
        mainPanel.add(inputPanel2);

        // Buttons Phần 2
        JPanel buttonPanel2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnGoiY = createStyledButton("GỢI Ý TỔ HỢP", new Color(0, 153, 102));
        JButton btnResetP2 = createStyledButton("XÓA DỮ LIỆU", new Color(180, 180, 180));
        
        buttonPanel2.add(btnGoiY);
        buttonPanel2.add(btnResetP2);
        mainPanel.add(buttonPanel2);

        //HIỂN THỊ KẾT QUẢ GỢI Ý
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 153, 102), 3),
            new EmptyBorder(15, 15, 15, 15)
        ));
        resultPanel.setBackground(new Color(240, 255, 250)); // Màu xanh nhạt
        resultPanel.setMaximumSize(new Dimension(900, 300));
        
        lblGoiYToHop = new JLabel("<html><div style='text-align: center; padding: 20px;'>"
            + " GỢI Ý SẼ HIỆN Ở ĐÂY SAU KHI BẠN NHẬP ĐIỂM VÀ BẤM NÚT"
            + "</div></html>");
        lblGoiYToHop.setFont(new Font("Arial", Font.PLAIN, 14));
        lblGoiYToHop.setForeground(new Color(0, 102, 68));
        lblGoiYToHop.setHorizontalAlignment(SwingConstants.CENTER);
        lblGoiYToHop.setVerticalAlignment(SwingConstants.CENTER);
        
        resultPanel.add(lblGoiYToHop, BorderLayout.CENTER);
        
        JLabel lblTieuDe = new JLabel("KẾT QUẢ GỢI Ý");
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 15));
        lblTieuDe.setForeground(new Color(0, 153, 102));
        lblTieuDe.setHorizontalAlignment(SwingConstants.CENTER);
        lblTieuDe.setBorder(new EmptyBorder(0, 0, 10, 0));
        resultPanel.add(lblTieuDe, BorderLayout.NORTH);
        
        mainPanel.add(resultPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        //SỰ KIỆN
        btnTinh.addActionListener(e -> actionCalculate());
        btnReset.addActionListener(e -> {
            txtDiem1.setText(""); txtDiem2.setText(""); txtDiem3.setText("");
            cbKhuVuc.setSelectedIndex(0);
            cbDoiTuong.setSelectedIndex(0);
            tableModel.setRowCount(0); 
            txtDiem1.requestFocus();
        });

        btnGoiY.addActionListener(e -> actionSuggestCombination());
        btnResetP2.addActionListener(e -> {
            for (JTextField txt : txtDiemMonLop12) txt.setText("");
            lblGoiYToHop.setText("<html><div style='text-align: center; padding: 20px;'>"
            + " GỢI Ý SẼ HIỆN Ở ĐÂY SAU KHI BẠN NHẬP ĐIỂM VÀ BẤM NÚT"
            + "</div></html>");
            txtDiemMonLop12[0].requestFocus();
        });

        JScrollPane scrollMain = new JScrollPane(mainPanel);
        scrollMain.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollMain);
    }

    //PHẦN 1: TÍNH ĐIỂM XÉT TUYỂN
    private void actionCalculate() {
        try {
            tableModel.setRowCount(0);

            String mon1 = cbMon1.getSelectedItem().toString();
            String mon2 = cbMon2.getSelectedItem().toString();
            String mon3 = cbMon3.getSelectedItem().toString();

            if (mon1.equals(mon2) || mon1.equals(mon3) || mon2.equals(mon3)) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn 3 môn khác nhau!", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String toHop = calculator.nhanDienToHop(mon1, mon2, mon3);
            if (toHop.equals("KHONG_HOP_LE")) {
                JOptionPane.showMessageDialog(this, 
                    "3 môn bạn chọn không tạo thành tổ hợp xét tuyển hợp lệ!", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double d1 = Double.parseDouble(txtDiem1.getText());
            double d2 = Double.parseDouble(txtDiem2.getText());
            double d3 = Double.parseDouble(txtDiem3.getText());

            if (d1 < 0 || d1 > 10 || d2 < 0 || d2 > 10 || d3 < 0 || d3 > 10) {
                JOptionPane.showMessageDialog(this, "Điểm phải từ 0 đến 10!", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double tongDiemThucTe = d1 + d2 + d3;

            //TÍNH ĐIỂM ƯU TIÊN
            double diemUuTienKhuVuc = calculator.getDiemUuTienKhuVuc(cbKhuVuc.getSelectedIndex());
            double diemUuTienDoiTuong = calculator.getDiemUuTienDoiTuong(cbDoiTuong.getSelectedIndex());
            
            double diemUuTienToiDa = diemUuTienKhuVuc + diemUuTienDoiTuong;
            double diemUuTienThucTe = calculator.tinhDiemUuTienThucTe(tongDiemThucTe, diemUuTienToiDa);
            
            double tongDiemXetTuyen = Math.round((tongDiemThucTe + diemUuTienThucTe) * 100.0) / 100.0;

            
            List<Major> allMajors = repository.getAllMajors(); 
            for (Major m : allMajors) {
                if (m.getToHop().contains(toHop) && tongDiemXetTuyen >= m.getDiem2025()) {
                    tableModel.addRow(new Object[]{
                        m.getTenTruong(), m.getTenNganh(), 
                        m.getDiem2025(), m.getDiem2024(), m.getDiem2023(), m.getToHop()
                    });
                }
            }

            String thongBao = String.format(
                "Tổ hợp: %s\n" +
                "Tổng điểm 3 môn: %.2f\n" +
                "Điểm ưu tiên khu vực: %.2f\n" +
                "Điểm ưu tiên đối tượng: %.2f\n" +
                "Điểm ưu tiên thực tế: %.2f\n" +
                "━━━━━━━━━━━━━━━━━━━━\n" +
                "TỔNG ĐIỂM XÉT TUYỂN: %.2f\n" +
                "Tìm thấy %d lựa chọn!",
                toHop, tongDiemThucTe, diemUuTienKhuVuc, diemUuTienDoiTuong,
                diemUuTienThucTe, tongDiemXetTuyen, tableModel.getRowCount()
            );

            if (tableModel.getRowCount() == 0) {
                tableModel.addRow(new Object[]{"(Không có)", "(Điểm chưa đủ)", "-", "-", "-", "-"});
                JOptionPane.showMessageDialog(this, thongBao.replace("Tìm thấy 0 lựa chọn!", 
                    "Điểm chưa đủ đỗ ngành nào trong dữ liệu."), 
                    "Kết quả", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, thongBao, "Kết quả", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số (VD: 8.5)!");
        }
    }

    //PHẦN 2: GỢI Ý TỔ HỢP DÙNG ĐỐI TƯỢNG STUDENT
    private void actionSuggestCombination() {
        try {
           
            model.Student hs = new model.Student();
            
            
            String[] tenMonChuan = {"Toán", "Ngữ văn", "Tiếng Anh", "Vật lý", "Hóa học", "Sinh học", 
                                    "Lịch sử", "Địa lý", "Giáo dục KT&PL", "Công nghệ", "Tin học"};

            for (int i = 0; i < 11; i++) {
                String txt = txtDiemMonLop12[i].getText().trim();
                
                
                if (txt.isEmpty()) {
                    JOptionPane.showMessageDialog(this, 
                        "Vui lòng nhập đủ điểm 11 môn!", "Thiếu dữ liệu", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                double diem = Double.parseDouble(txt);
                if (diem < 0 || diem > 10) {
                    JOptionPane.showMessageDialog(this, "Điểm phải từ 0 đến 10!", 
                        "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                
                hs.setDiem(tenMonChuan[i], diem);
            }

        
            String ketQua = calculator.goiYToHopTheoHocBa(hs);
            
            
            lblGoiYToHop.setText(ketQua);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số (VD: 8.5)!");
        }
    }

    //HELPER METHODS
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(200, 40)); 
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false); 
        btn.setContentAreaFilled(false); //sửa lỗi mờ nút
        btn.setOpaque(true);
        return btn;
    }

    private void formatInput(JComponent c) {
        c.setPreferredSize(new Dimension(80, 30)); 
        c.setFont(new Font("Arial", Font.PLAIN, 13));
    }

    private void setupArrowNavigation(JComponent... fields) {
        for (int i = 0; i < fields.length; i++) {
            final int index = i;
            fields[i].addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_DOWN && index < fields.length - 1) 
                        fields[index + 1].requestFocus();
                    else if (e.getKeyCode() == KeyEvent.VK_UP && index > 0) 
                        fields[index - 1].requestFocus();
                }
            });
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } 
        catch (Exception e) {}
        SwingUtilities.invokeLater(() -> new UI().setVisible(true));
    }
}