package service;

import model.Major;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class DataRepository {
    public List<Major> getAllMajors() {
        List<Major> dsNganh = new ArrayList<>();
        String fileName = "data.txt"; 

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 6) {
                    String tenTruong = parts[0].trim();
                    String tenNganh = parts[1].trim();
                    double diem2025 = Double.parseDouble(parts[2].trim());
                    double diem2024 = Double.parseDouble(parts[3].trim());
                    double diem2023 = Double.parseDouble(parts[4].trim());
                    String toHop = parts[5].trim();
                    
                    dsNganh.add(new Major(tenTruong, tenNganh, diem2025, diem2024, diem2023, toHop));
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
        return dsNganh;
    }
}
