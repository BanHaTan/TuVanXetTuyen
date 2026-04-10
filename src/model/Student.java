package model;

import java.util.HashMap;
import java.util.Map;

public class Student {
   
    private Map<String, Double> diemHocBa;

    public Student() {
        this.diemHocBa = new HashMap<>();
    }
    public void setDiem(String tenMon, double diem) {
        this.diemHocBa.put(tenMon, diem);
    }
    public double getDiem(String tenMon) {
        return this.diemHocBa.getOrDefault(tenMon, 0.0);
    }

    public Map<String, Double> getBangDiem() {
        return this.diemHocBa;
    }
    public double tinhTongDiemToHop(String mon1, String mon2, String mon3) {
        return getDiem(mon1) + getDiem(mon2) + getDiem(mon3);
    }
}
