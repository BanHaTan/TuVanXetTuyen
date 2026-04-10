package model;

public class Major {
    private String tenTruong;
    private String tenNganh;
    private double diem2025;
    private double diem2024;
    private double diem2023;
    private String toHop;

    public Major(String tenTruong, String tenNganh, double diem2025, double diem2024, double diem2023, String toHop) {
        this.tenTruong = tenTruong;
        this.tenNganh = tenNganh;
        this.diem2025 = diem2025;
        this.diem2024 = diem2024;
        this.diem2023 = diem2023;
        this.toHop = toHop;
    }

    public String getTenTruong() { return tenTruong; }
    public String getTenNganh() { return tenNganh; }
    public double getDiem2025() { return diem2025; }
    public double getDiem2024() { return diem2024; }
    public double getDiem2023() { return diem2023; }
    public String getToHop() { return toHop; }
}
