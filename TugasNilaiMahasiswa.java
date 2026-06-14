import java.awt.*;
import java.awt.event.*;

public class TugasNilaiMahasiswa extends Frame {

    /*
     * Deklarasi komponen sebagai field class
     * agar dapat diakses dari dalam event handler.
     */
    private TextField tfNIM, tfNama, tfTugas, tfUTS, tfUAS;
    private Label lblHasil;

    public TugasNilaiMahasiswa() {

        setTitle("Aplikasi Nilai Mahasiswa");

        /*
         * Frame utama menggunakan BorderLayout.
         */
        setLayout(new BorderLayout(10, 10));

        /*
         * Panel bagian atas menggunakan FlowLayout.
         * Berisi label judul aplikasi.
         */
        Panel panelJudul = new Panel(new FlowLayout());
        panelJudul.add(new Label("APLIKASI NILAI MAHASISWA"));

        /*
         * Panel bagian tengah menggunakan GridLayout.
         * 5 baris dan 2 kolom untuk form input nilai.
         */
        Panel panelForm = new Panel(new GridLayout(5, 2, 5, 5));
        panelForm.add(new Label("NIM"));
        tfNIM = new TextField(20);
        panelForm.add(tfNIM);
        panelForm.add(new Label("Nama"));
        tfNama = new TextField(20);
        panelForm.add(tfNama);
        panelForm.add(new Label("Nilai Tugas"));
        tfTugas = new TextField(20);
        panelForm.add(tfTugas);
        panelForm.add(new Label("Nilai UTS"));
        tfUTS = new TextField(20);
        panelForm.add(tfUTS);
        panelForm.add(new Label("Nilai UAS"));
        tfUAS = new TextField(20);
        panelForm.add(tfUAS);

        /*
         * Panel bagian bawah menggunakan FlowLayout.
         * Berisi tombol aksi dan label hasil perhitungan.
         */
        Panel panelSouth = new Panel(new FlowLayout());
        Button btnHitung = new Button("Hitung");
        Button btnReset = new Button("Reset");
        Button btnKeluar = new Button("Keluar");
        lblHasil = new Label("Hasil: -");
        panelSouth.add(btnHitung);
        panelSouth.add(btnReset);
        panelSouth.add(btnKeluar);
        panelSouth.add(lblHasil);

        /*
         * ActionListener tombol Hitung.
         * Mengambil input, memvalidasi, menghitung nilai akhir,
         * dan menentukan grade mahasiswa.
         */
        btnHitung.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String tugas = tfTugas.getText().trim();
                String uts   = tfUTS.getText().trim();
                String uas   = tfUAS.getText().trim();

                /*
                 * Validasi input: tidak boleh kosong.
                 */
                if (tugas.isEmpty() || uts.isEmpty() || uas.isEmpty()) {
                    lblHasil.setText("Hasil: nilai tidak boleh kosong!");
                    return;
                }

                /*
                 * Mengubah input menjadi double dan menghitung nilai akhir.
                 * Rumus: 0.30 x Tugas + 0.30 x UTS + 0.40 x UAS
                 */
                double nilaiTugas = Double.parseDouble(tugas);
                double nilaiUTS   = Double.parseDouble(uts);
                double nilaiUAS   = Double.parseDouble(uas);
                double nilaiAkhir = (0.30 * nilaiTugas) + (0.30 * nilaiUTS) + (0.40 * nilaiUAS);

                /*
                 * Menentukan grade berdasarkan interval nilai akhir.
                 */
                String grade;
                if (nilaiAkhir >= 85) {
                    grade = "A";
                } else if (nilaiAkhir >= 75) {
                    grade = "B";
                } else if (nilaiAkhir >= 65) {
                    grade = "C";
                } else if (nilaiAkhir >= 50) {
                    grade = "D";
                } else {
                    grade = "E";
                }

                lblHasil.setText("Nilai Akhir: " + nilaiAkhir + " | Grade: " + grade);
            }
        });

        /*
         * ActionListener tombol Reset.
         * Mengosongkan semua TextField dan mengembalikan label hasil ke kondisi awal.
         */
        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tfNIM.setText("");
                tfNama.setText("");
                tfTugas.setText("");
                tfUTS.setText("");
                tfUAS.setText("");
                lblHasil.setText("Hasil: -");
            }
        });

        /*
         * ActionListener tombol Keluar.
         * Menutup aplikasi.
         */
        btnKeluar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        /*
         * Menambahkan semua panel ke Frame utama.
         */
        add(panelJudul, BorderLayout.NORTH);
        add(panelForm, BorderLayout.CENTER);
        add(panelSouth, BorderLayout.SOUTH);

        setSize(500, 320);
        setLocationRelativeTo(null);

        /*
         * WindowAdapter digunakan agar jendela dapat ditutup.
         */
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new TugasNilaiMahasiswa();
    }
}