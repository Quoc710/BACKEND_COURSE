package day04.backend;

import day04.entity.qltv.Bao;
import day04.entity.qltv.Sach;
import day04.entity.qltv.TaiLieu;
import day04.entity.qltv.TapChi;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLySach {
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final List<TaiLieu> danhSachTaiLieu = new ArrayList<>();
    private final Scanner scanner;

    public QuanLySach(Scanner scanner) {
        this.scanner = scanner;
        danhSachTaiLieu.add(new Sach("S001", "NXB Trẻ", 1000, "Nguyễn Nhật Ánh", 320));
        danhSachTaiLieu.add(new TapChi("TC01", "NXB Khoa Học", 500, 12, 6));
        danhSachTaiLieu.add(new Bao("B001", "Báo Tuổi Trẻ", 5000, LocalDate.of(2025, 1, 15)));
    }

    public void runMenu() {
        while (true) {
            System.out.println("\n=== QUẢN LÝ THƯ VIỆN (QuanLySach) ===");
            System.out.println("1. Thêm mới tài liệu (Sách / Tạp chí / Báo)");
            System.out.println("2. Xóa tài liệu theo mã tài liệu");
            System.out.println("3. Hiển thị thông tin về tài liệu");
            System.out.println("4. Tìm kiếm tài liệu theo loại (Sách / Tạp chí / Báo)");
            System.out.println("5. Thoát chương trình QLTV");
            System.out.print("Chọn chức năng (1-5): ");

            int choice = readInt();
            switch (choice) {
                case 1 -> themMoiTaiLieu();
                case 2 -> xoaTaiLieuTheoMa();
                case 3 -> hienThiDanhSachTaiLieu();
                case 4 -> timKiemTheoLoai();
                case 5 -> {
                    System.out.println("Đã thoát chương trình QLTV.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ! Mời nhập từ 1 đến 5.");
            }
        }
    }

    public void themMoiTaiLieu() {
        System.out.println("\nChọn loại tài liệu muốn thêm:");
        System.out.println("  1. Sách");
        System.out.println("  2. Tạp chí");
        System.out.println("  3. Báo");
        System.out.print("Lựa chọn: ");
        int type = readInt();
        if (type < 1 || type > 3) {
            System.out.println("Loại tài liệu không hợp lệ!");
            return;
        }

        String ma;
        while (true) {
            System.out.print("Nhập mã tài liệu (duy nhất): ");
            ma = scanner.nextLine().trim();
            if (ma.isEmpty()) {
                System.out.println("Mã tài liệu không được để trống!");
            } else if (existsMaTaiLieu(ma)) {
                System.out.println("Mã tài liệu \"" + ma + "\" đã tồn tại! Mời nhập mã khác.");
            } else {
                break;
            }
        }

        System.out.print("Nhập tên nhà xuất bản: ");
        String nxb = scanner.nextLine().trim();
        System.out.print("Nhập số bản phát hành: ");
        int soBan = readPositiveInt();

        TaiLieu tl;
        switch (type) {
            case 1 -> {
                System.out.print("Nhập tên tác giả: ");
                String tacGia = scanner.nextLine().trim();
                System.out.print("Nhập số trang: ");
                int soTrang = readPositiveInt();
                tl = new Sach(ma, nxb, soBan, tacGia, soTrang);
            }
            case 2 -> {
                System.out.print("Nhập số phát hành: ");
                int soPhatHanh = readPositiveInt();
                int thang;
                while (true) {
                    System.out.print("Nhập tháng phát hành (1 - 12): ");
                    thang = readInt();
                    if (thang >= 1 && thang <= 12) break;
                    System.out.println("Tháng phải từ 1 đến 12!");
                }
                tl = new TapChi(ma, nxb, soBan, soPhatHanh, thang);
            }
            default -> {
                LocalDate ngay = readDate();
                tl = new Bao(ma, nxb, soBan, ngay);
            }
        }

        danhSachTaiLieu.add(tl);
        System.out.println("Đã thêm thành công: " + tl);
    }

    public void xoaTaiLieuTheoMa() {
        System.out.print("\nNhập mã tài liệu cần xóa: ");
        String ma = scanner.nextLine().trim();
        boolean removed = danhSachTaiLieu.removeIf(tl -> tl.getMaTaiLieu().equalsIgnoreCase(ma));
        if (removed) {
            System.out.println("Đã xóa tài liệu có mã \"" + ma + "\".");
        } else {
            System.out.println("Không tìm thấy tài liệu có mã \"" + ma + "\".");
        }
    }

    public void hienThiDanhSachTaiLieu() {
        System.out.println("\n--- Danh sách tài liệu (" + danhSachTaiLieu.size() + ") ---");
        if (danhSachTaiLieu.isEmpty()) {
            System.out.println("(Danh sách trống)");
            return;
        }
        for (int i = 0; i < danhSachTaiLieu.size(); i++) {
            System.out.println((i + 1) + ". " + danhSachTaiLieu.get(i));
        }
    }

    public void timKiemTheoLoai() {
        System.out.println("\nChọn loại tài liệu cần tìm:");
        System.out.println("  1. Sách");
        System.out.println("  2. Tạp chí");
        System.out.println("  3. Báo");
        System.out.print("Lựa chọn: ");
        int type = readInt();

        boolean found = false;
        for (TaiLieu tl : danhSachTaiLieu) {
            boolean match = (type == 1 && tl instanceof Sach)
                    || (type == 2 && tl instanceof TapChi)
                    || (type == 3 && tl instanceof Bao);
            if (match) {
                System.out.println("  " + tl);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy tài liệu nào thuộc loại đã chọn.");
        }
    }

    private boolean existsMaTaiLieu(String ma) {
        for (TaiLieu tl : danhSachTaiLieu) {
            if (tl.getMaTaiLieu().equalsIgnoreCase(ma)) {
                return true;
            }
        }
        return false;
    }

    private LocalDate readDate() {
        while (true) {
            System.out.print("Nhập ngày phát hành (dd/MM/yyyy): ");
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, DATE_FMT);
            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng! Ví dụ đúng: 15/08/2025.");
            }
        }
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Không phải số nguyên hợp lệ, mời nhập lại: ");
            }
        }
    }

    private int readPositiveInt() {
        while (true) {
            int n = readInt();
            if (n > 0) return n;
            System.out.print("Phải lớn hơn 0, mời nhập lại: ");
        }
    }
}

