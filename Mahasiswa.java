public class Mahasiswa {

    // Encapsulation
    private String nim;
    private String nama;
    private String jurusan;
    private int semester;
    private double ipk;

    // Constructor overloading
    public Mahasiswa() {}

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public Mahasiswa(String nim, String nama, String jurusan, int semester, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.semester = semester;
        this.ipk = ipk;
    }

    // Getter & Setter
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public double getIpk() { return ipk; }
    public void setIpk(double ipk) { this.ipk = ipk; }

    // Method overloading
    public void tampilData() {
        System.out.println(nim + " | " + nama + " | " + jurusan +
                " | Semester: " + semester + " | IPK: " + ipk);
    }

    public void tampilData(boolean header) {
        if (header) {
            System.out.println("=== DATA MAHASISWA ===");
        }
        tampilData();
    }

    public boolean isLulus() {
        return ipk >= 3.0;
    }

    public void naikSemester() {
        if (semester < 8) {
            semester++;
        }
    }
}
