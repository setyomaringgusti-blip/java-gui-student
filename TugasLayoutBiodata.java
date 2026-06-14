import java.awt.*;
import java.awt.event.*;

public class TugasLayoutBiodata extends Frame {

    public TugasLayoutBiodata() {

        setTitle("Form Biodata Mahasiswa");

        /*
         * Frame utama menggunakan BorderLayout.
         */
        setLayout(new BorderLayout(10, 10));

        /*
         * Panel bagian atas menggunakan FlowLayout.
         * Berisi label judul aplikasi.
         */
        Panel panelJudul = new Panel(new FlowLayout());
        panelJudul.add(new Label("FORM BIODATA MAHASISWA"));

        /*
         * Panel bagian tengah menggunakan GridLayout.
         * 5 baris dan 2 kolom untuk form biodata.
         */
        Panel panelForm = new Panel(new GridLayout(5, 2, 5, 5));
        panelForm.add(new Label("NIM"));
        panelForm.add(new TextField(20));
        panelForm.add(new Label("Nama"));
        panelForm.add(new TextField(20));
        panelForm.add(new Label("Program Studi"));
        panelForm.add(new TextField(20));
        panelForm.add(new Label("Fakultas"));
        panelForm.add(new TextField(20));
        panelForm.add(new Label("Email"));
        panelForm.add(new TextField(20));

        /*
         * Panel bagian bawah menggunakan FlowLayout.
         * Berisi tombol aksi: Simpan, Reset, dan Keluar.
         */
        Panel panelTombol = new Panel(new FlowLayout());
        panelTombol.add(new Button("Simpan"));
        panelTombol.add(new Button("Reset"));
        panelTombol.add(new Button("Keluar"));

        /*
         * Menambahkan semua panel ke Frame utama.
         */
        add(panelJudul, BorderLayout.NORTH);
        add(panelForm, BorderLayout.CENTER);
        add(panelTombol, BorderLayout.SOUTH);

        setSize(450, 300);
        setLocationRelativeTo(null);

        /*
         * WindowAdapter digunakan agar jendela dapat ditutup.
         * Bukan fokus utama modul layout.
         */
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new TugasLayoutBiodata();
    }
}