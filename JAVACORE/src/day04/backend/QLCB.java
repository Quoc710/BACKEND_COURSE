package day04.backend;

import day04.entity.qlcb.CanBo;
import day04.entity.qlcb.CongNhan;
import day04.entity.qlcb.Gender;
import day04.entity.qlcb.KySu;
import day04.entity.qlcb.NhanVien;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class QLCB {
    private final List<CanBo> danhSachCanBo = new ArrayList<>();
    private final Scanner scanner;

    public QLCB(Scanner scanner) {
        this.scanner = scanner;
        danhSachCanBo.add(new CongNhan("Nguyễn Văn Công", 28, Gender.NAM, "Hà Nội", 5));
        danhSachCanBo.add(new KySu("Trần Thị Kỹ", 30, Gender.NU, "Đà Nẵng", "Công nghệ thông tin"));
        danhSachCanBo.add(new NhanVien("Lê Văn Nhân", 25, Gender.NAM, "TP.HCM", "Hành chính nhân sự"));
    }

    public void runMenu() {
        while (true) {
            System.out.println("\n=== QUẢN LÝ CÁN BỘ (QLCB) ===");
            System.out.println("1. Thêm mới cán bộ");
            System.out.println("2. Tìm kiếm theo họ tên");
            System.out.println("3. Hiển thị thông tin danh sách cán bộ");
            System.out.println("4. Xóa cán bộ theo tên");
            System.out.println("5. Thoát chương trình QLCB");
            System.out.print("Chọn chức năng (1-5): ");

            int choice = readInt();
            switch (choice) {
                case 1 -> themMoiCanBo();
                case 2 -> timKiemTheoHoTen();
                case 3 -> hienThiDanhSachCanBo();
                case 4 -> xoaCanBoTheoTen();
                case 5 -> {
                    System.out.println("Đã thoát chương trình QLCB.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ! Mời nhập từ 1 đến 5.");
            }
        }
    }

    public void themMoiCanBo() {
        System.out.println("\nChọn loại cán bộ muốn thêm:");
        System.out.println("  1. Công nhân");
        System.out.println("  2. Kỹ sư");
        System.out.println("  3. Nhân viên");
        System.out.print("Lựa chọn: ");
        int type = readInt();
        if (type < 1 || type > 3) {
            System.out.println("Loại cán bộ không hợp lệ!");
            return;
        }

        System.out.print("Nhập họ tên: ");
        String hoTen = scanner.nextLine().trim();
        System.out.print("Nhập tuổi: ");
        int tuoi = readPositiveInt();
        Gender gioiTinh = readGender();
        System.out.print("Nhập địa chỉ: ");
        String diaChi = scanner.nextLine().trim();

        CanBo canBo;
        switch (type) {
            case 1 -> {
                int bac;
                while (true) {
                    System.out.print("Nhập bậc công nhân (1 - 10): ");
                    bac = readInt();
                    if (bac >= 1 && bac <= 10) break;
                    System.out.println("Bậc phải từ 1 đến 10!");
                }
                canBo = new CongNhan(hoTen, tuoi, gioiTinh, diaChi, bac);
            }
            case 2 -> {
                System.out.print("Nhập ngành đào tạo: ");
                String nganh = scanner.nextLine().trim();
                canBo = new KySu(hoTen, tuoi, gioiTinh, diaChi, nganh);
            }
            default -> {
                System.out.print("Nhập công việc: ");
                String congViec = scanner.nextLine().trim();
                canBo = new NhanVien(hoTen, tuoi, gioiTinh, diaChi, congViec);
            }
        }

        danhSachCanBo.add(canBo);
        System.out.println("Đã thêm thành công: " + canBo);
    }

    public void timKiemTheoHoTen() {
        System.out.print("\nNhập họ tên cần tìm: ");
        String keyword = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for (CanBo cb : danhSachCanBo) {
            if (cb.getHoTen().toLowerCase().contains(keyword)) {
                System.out.println("  " + cb);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy cán bộ nào có tên chứa \"" + keyword + "\".");
        }
    }

    public void hienThiDanhSachCanBo() {
        System.out.println("\n--- Danh sách cán bộ (" + danhSachCanBo.size() + ") ---");
        if (danhSachCanBo.isEmpty()) {
            System.out.println("(Danh sách trống)");
            return;
        }
        for (int i = 0; i < danhSachCanBo.size(); i++) {
            System.out.println((i + 1) + ". " + danhSachCanBo.get(i));
        }
    }

    public void xoaCanBoTheoTen() {
        System.out.print("\nNhập họ tên cán bộ cần xóa: ");
        String targetName = scanner.nextLine().trim();
        int removed = 0;
        Iterator<CanBo> it = danhSachCanBo.iterator();
        while (it.hasNext()) {
            if (it.next().getHoTen().equalsIgnoreCase(targetName)) {
                it.remove();
                removed++;
            }
        }
        if (removed > 0) {
            System.out.println("Đã xóa " + removed + " cán bộ có tên \"" + targetName + "\".");
        } else {
            System.out.println("Không tìm thấy cán bộ nào có tên \"" + targetName + "\".");
        }
    }

    private Gender readGender() {
        while (true) {
            System.out.print("Chọn giới tính (1: Nam, 2: Nữ, 3: Khác): ");
            int g = readInt();
            switch (g) {
                case 1 -> { return Gender.NAM; }
                case 2 -> { return Gender.NU; }
                case 3 -> { return Gender.KHAC; }
                default -> System.out.println("Vui lòng chọn 1, 2 hoặc 3!");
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

