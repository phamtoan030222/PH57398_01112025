package com.example.ph57398_01112025;

public class DiemTB {

    public static String kiemTra(float diemTB) {
        if(diemTB >= 9.0) {
            return "Xuất sắc";
        } else if (diemTB >=7.0) {
            return "Giỏi";
        } else if (diemTB >= 5.0) {
            return "Trung bình";
        } else {
            return "Yếu";
        }
    }

}
