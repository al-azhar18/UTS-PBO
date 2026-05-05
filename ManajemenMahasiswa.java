import java.util.Scanner;

public class ManajemenMahasiswa {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Mahasiswa[] daftar = new Mahasiswa[10];
        int jumlah = 0;
        int pilih;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tampilkan Semua");
            System.out.println("3. Cari Mahasiswa (NIM)");
            System.out.println("4. Tampilkan yang Lulus");
            System.out.println("5. Naikkan Semester Semua");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    if (jumlah < 10) {

                        System.out.print("NIM: ");
                        String nim = input.nextLine();

                        if (nim.isEmpty()) {
                            System.out.println("NIM tidak boleh kosong!");
                            break;
                        }

                        System.out.print("Nama: ");
                        String nama = input.nextLine();

                        System.out.print("Jurusan: ");
                        String jurusan = input.nextLine();

                        System.out.print("Semester (1-8): ");
                        int semester = input.nextInt();

                        if (semester < 1 || semester > 8) {
                            System.out.println("Semester tidak valid!");
                            break;
                        }

                        System.out.print("IPK (0-4): ");
                        double ipk = input.nextDouble();

                        if (ipk < 0 || ipk > 4) {
                            System.out.println("IPK tidak valid!");
                            break;
                        }

                        daftar[jumlah] = new Mahasiswa(nim, nama, jurusan, semester, ipk);
                        jumlah++;

                        System.out.println("Data berhasil ditambahkan!");
                    } else {
                        System.out.println("Data penuh!");
                    }
                    break;

                case 2:
                    if (jumlah == 0) {
                        System.out.println("Belum ada data.");
                    } else {
                        for (int i = 0; i < jumlah; i++) {
                            daftar[i].tampilData(i == 0);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Masukkan NIM: ");
                    String cari = input.nextLine();
                    boolean ketemu = false;

                    for (int i = 0; i < jumlah; i++) {
                        if (daftar[i].getNim().equals(cari)) {
                            daftar[i].tampilData(true);
                            ketemu = true;
                            break;
                        }
                    }

                    if (!ketemu) {
                        System.out.println("Data tidak ditemukan.");
                    }
                    break;

                case 4:
                    boolean ada = false;

                    for (int i = 0; i < jumlah; i++) {
                        if (daftar[i].isLulus()) {
                            daftar[i].tampilData(!ada);
                            ada = true;
                        }
                    }

                    if (!ada) {
                        System.out.println("Tidak ada yang lulus.");
                    }
                    break;

                case 5:
                    for (int i = 0; i < jumlah; i++) {
                        daftar[i].naikSemester();
                    }
                    System.out.println("Semua mahasiswa naik semester!");
                    break;

                case 6:
                    System.out.println("Keluar program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 6);

        input.close();
    }
}
