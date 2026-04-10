package service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class AdmissionCalculator {

    //NHẬN DIỆN TỔ HỢP
    public String nhanDienToHop(String mon1, String mon2, String mon3) {
        List<String> dsMon = Arrays.asList(mon1, mon2, mon3);
        
        if (dsMon.contains("Toán") && dsMon.contains("Vật lý") && dsMon.contains("Hóa học")) return "A00";
        if (dsMon.contains("Toán") && dsMon.contains("Vật lý") && dsMon.contains("Tiếng Anh")) return "A01";
        if (dsMon.contains("Toán") && dsMon.contains("Hóa học") && dsMon.contains("Sinh học")) return "B00";
        if (dsMon.contains("Ngữ văn") && dsMon.contains("Lịch sử") && dsMon.contains("Địa lý")) return "C00";
        if (dsMon.contains("Ngữ văn") && dsMon.contains("Toán") && dsMon.contains("Vật lý")) return "C01";
        if (dsMon.contains("Toán") && dsMon.contains("Ngữ văn") && dsMon.contains("Tiếng Anh")) return "D01";
        if (dsMon.contains("Toán") && dsMon.contains("Hóa học") && dsMon.contains("Tiếng Anh")) return "D07";
        if (dsMon.contains("Toán") && dsMon.contains("Ngữ văn") && dsMon.contains("Tiếng Trung")) return "D04";
        if (dsMon.contains("Toán") && dsMon.contains("Ngữ văn") && dsMon.contains("Tiếng Nhật")) return "D06";
        
        if (dsMon.contains("Ngữ văn") && dsMon.contains("Tiếng Anh") && 
           (dsMon.contains("Lịch sử") || dsMon.contains("Địa lý") || dsMon.contains("Giáo dục KT&PL"))) 
            return "D78";

        if (dsMon.contains("Toán") && dsMon.contains("Ngữ văn") && 
           (dsMon.contains("Lịch sử") || dsMon.contains("Địa lý") || dsMon.contains("Giáo dục KT&PL"))) 
            return "C15";

        if (dsMon.contains("Toán") && dsMon.contains("Tiếng Anh") && 
           (dsMon.contains("Vật lý") || dsMon.contains("Hóa học") || dsMon.contains("Sinh học"))) 
            return "D90";

        if (dsMon.contains("Toán") && dsMon.contains("Vật lý") && dsMon.contains("Năng khiếu")) return "V00";
        if (dsMon.contains("Ngữ văn") && dsMon.contains("Năng khiếu")) return "H00"; 
        
        return "KHONG_HOP_LE"; 
    }

    //TÍNH ĐIỂM ƯU TIÊN
    public double getDiemUuTienKhuVuc(int index) {
        switch(index) {
            case 0: return 0;      // KV3
            case 1: return 0.25;   // KV2
            case 2: return 0.5;    // KV2-NT
            case 3: return 0.75;   // KV1
            default: return 0;
        }
    }

    public double getDiemUuTienDoiTuong(int index) {
        switch(index) {
            case 0: return 0;    // Không thuộc diện
            case 1: return 2.0;  // Đối tượng 1-4
            case 2: return 1.0;  // Đối tượng 5-7
            default: return 0;
        }
    }

    public double tinhDiemUuTienThucTe(double tongDiemThucTe, double diemUuTienToiDa) {
        if (tongDiemThucTe >= 30) return 0;
        if (tongDiemThucTe <= 22.5) return diemUuTienToiDa;
        
        double heSoGiam = (30.0 - tongDiemThucTe) / 7.5;
        return Math.round(heSoGiam * diemUuTienToiDa * 100.0) / 100.0;
    }

    //GỢI Ý TỔ HỢP TỪ CLASS STUDENT
    public String goiYToHopTheoHocBa(model.Student hs) {
        List<Map.Entry<String, Double>> listDiem = new ArrayList<>(hs.getBangDiem().entrySet());
        
        listDiem.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        String mon1 = listDiem.get(0).getKey(); double d1 = listDiem.get(0).getValue();
        String mon2 = listDiem.get(1).getKey(); double d2 = listDiem.get(1).getValue();
        String mon3 = listDiem.get(2).getKey(); double d3 = listDiem.get(2).getValue();

        String toHop = nhanDienToHop(mon1, mon2, mon3);
        
  
        StringBuilder result = new StringBuilder();
        result.append("<html><body style='text-align: center; font-family: Arial; color: #333;'>");
        
        result.append("<h3 style='color: #006666; margin-bottom: 5px;'>🎯 GỢI Ý TỔ HỢP THEO HỌC BẠ</h3>");
        result.append("<hr style='width: 50%; color: #ccc;'>");
        
        result.append("<p style='margin: 10px 0;'><b>📊 Top 3 môn điểm cao nhất:</b></p>");
        result.append("<table style='margin: 0 auto; border-collapse: collapse;'>");
        result.append("<tr><td style='text-align: right; padding: 2px;'>🥇 1.</td><td style='text-align: left; padding-left: 10px;'><b>").append(mon1).append("</b>: ").append(String.format("%.1f", d1)).append(" điểm</td></tr>");
        result.append("<tr><td style='text-align: right; padding: 2px;'>🥈 2.</td><td style='text-align: left; padding-left: 10px;'><b>").append(mon2).append("</b>: ").append(String.format("%.1f", d2)).append(" điểm</td></tr>");
        result.append("<tr><td style='text-align: right; padding: 2px;'>🥉 3.</td><td style='text-align: left; padding-left: 10px;'><b>").append(mon3).append("</b>: ").append(String.format("%.1f", d3)).append(" điểm</td></tr>");
        result.append("</table>");
        
        if (!toHop.equals("KHONG_HOP_LE")) {
            // Nếu hợp lệ
            result.append("<div style='margin-top: 15px; padding: 10px; background-color: #e6fffa; border-radius: 5px; border: 1px solid #009966;'>");
            result.append("<span style='font-size: 18px; color: #009966;'><b>✅ TỔ HỢP GỢI Ý: ").append(toHop).append("</b></span><br>");
            result.append("<span style='color: #555;'>(").append(mon1).append(" + ").append(mon2).append(" + ").append(mon3).append(")</span><br>");
            result.append("<span style='color: #0066cc;'><b>Tổng điểm dự kiến: ").append(String.format("%.1f", d1 + d2 + d3)).append("</b></span>");
            result.append("</div>");
        } else {
            // Nếu không hợp lệ
            result.append("<div style='margin-top: 15px; padding: 10px; background-color: #fff3cd; border-radius: 5px; border: 1px solid #ffcc00;'>");
            result.append("<span style='color: #cc6600;'><b>⚠️ 3 môn này không tạo thành tổ hợp chuẩn.</b></span><br>");
            result.append("<span style='color: #666;'>Hãy xem xét các tổ hợp khác dưới đây!</span>");
            result.append("</div>");
            
            // Gọi gợi ý phụ, truyền trực tiếp đối tượng Student xuống
            result.append(goiYPhuToHop(hs));
        }
        
        result.append("</body></html>");
        return result.toString();
    }

    //GỢI Ý PHỤ
    private String goiYPhuToHop(model.Student hs) {
        StringBuilder sb = new StringBuilder();
        sb.append("<div style='margin-top: 15px; text-align: left;'>");
        sb.append("<p style='text-align: center; color: #0066cc;'><b>💡 CÁC TỔ HỢP KHÁC BẠN CÓ THỂ XÉT:</b></p>");
        
        boolean coGoiY = false;
        
        double dToan = hs.getDiem("Toán");
        double dVan = hs.getDiem("Ngữ văn");
        double dAnh = hs.getDiem("Tiếng Anh");
        double dLy = hs.getDiem("Vật lý");
        double dHoa = hs.getDiem("Hóa học");
        double dSinh = hs.getDiem("Sinh học");
        double dSu = hs.getDiem("Lịch sử");
        double dDia = hs.getDiem("Địa lý");

        if (dToan >= 6 && dLy >= 6 && dHoa >= 6) {
            sb.append(String.format("<div style='margin-left: 20px;'>✓ <b>A00</b> (Toán-Lý-Hóa): %.1f điểm</div>", dToan + dLy + dHoa));
            coGoiY = true;
        }
        if (dToan >= 6 && dHoa >= 6 && dSinh >= 6) {
            sb.append(String.format("<div style='margin-left: 20px;'>✓ <b>B00</b> (Toán-Hóa-Sinh): %.1f điểm</div>", dToan + dHoa + dSinh));
            coGoiY = true;
        }
        if (dToan >= 6 && dVan >= 6 && dAnh >= 6) {
            sb.append(String.format("<div style='margin-left: 20px;'>✓ <b>D01</b> (Toán-Văn-Anh): %.1f điểm</div>", dToan + dVan + dAnh));
            coGoiY = true;
        }
        if (dVan >= 6 && dSu >= 6 && dDia >= 6) {
            sb.append(String.format("<div style='margin-left: 20px;'>✓ <b>C00</b> (Văn-Sử-Địa): %.1f điểm</div>", dVan + dSu + dDia));
            coGoiY = true;
        }
        if (dToan >= 6 && dLy >= 6 && dAnh >= 6) {
            sb.append(String.format("<div style='margin-left: 20px;'>✓ <b>A01</b> (Toán-Lý-Anh): %.1f điểm</div>", dToan + dLy + dAnh));
            coGoiY = true;
        }
        
        if (!coGoiY) {
            sb.append("<div style='margin-left: 20px; color: #cc0000;'>Không có tổ hợp nào đạt điểm >= 6.0</div>");
        }
        
        sb.append("</div>");
        return sb.toString();
    }

    public double tinhTongDiem(double d1, double d2, double d3, double ut) {
        return Math.round((d1 + d2 + d3 + ut) * 100.0) / 100.0;
    }
}