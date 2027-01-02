package day04.entity.qlcb;

public class KySu extends CanBo {
    private String nganhDaoTao;

    public KySu(String hoTen, int tuoi, Gender gioiTinh, String diaChi, String nganhDaoTao) {
        super(hoTen, tuoi, gioiTinh, diaChi);
        this.nganhDaoTao = nganhDaoTao;
    }

    public String getNganhDaoTao() {
        return nganhDaoTao;
    }

    public void setNganhDaoTao(String nganhDaoTao) {
        this.nganhDaoTao = nganhDaoTao;
    }

    @Override
    public String toString() {
        return "KySu{" + super.toString() + ", nganhDaoTao='" + nganhDaoTao + '\'' + '}';
    }
}

