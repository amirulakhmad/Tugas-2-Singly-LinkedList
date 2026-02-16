import java.util.Scanner;

class Mahasiswa {
    String nim;
    String nama;
    Mahasiswa next;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.next = null;
    }
}

public class LinkedListMahasiswa {
    private Mahasiswa head;
    private int count;

    public LinkedListMahasiswa() {
        this.head = null;
        this.count = 0;
    }

    // 1. Insert at beginning
    public void insertAtBeginning(String nim, String nama) {
        Mahasiswa newMahasiswa = new Mahasiswa(nim, nama);
        newMahasiswa.next = head;
        head = newMahasiswa;
        count++;
        System.out.println("Data berhasil ditambahkan di awal!");
    }

    // 2. Insert at given position
    public void insertAtPosition(String nim, String nama, int position) {
        if (position < 1 || position > count + 1) {
            System.out.println("Posisi tidak valid! Posisi harus antara 1 sampai " + (count + 1));
            return;
        }

        if (position == 1) {
            insertAtBeginning(nim, nama);
            return;
        }

        Mahasiswa newMahasiswa = new Mahasiswa(nim, nama);
        Mahasiswa current = head;
        
        for (int i = 1; i < position - 1; i++) {
            current = current.next;
        }
        
        newMahasiswa.next = current.next;
        current.next = newMahasiswa;
        count++;
        System.out.println("Data berhasil ditambahkan di posisi " + position + "!");
    }

    // 3. Insert at end
    public void insertAtEnd(String nim, String nama) {
        Mahasiswa newMahasiswa = new Mahasiswa(nim, nama);
        
        if (head == null) {
            head = newMahasiswa;
        } else {
            Mahasiswa current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newMahasiswa;
        }
        count++;
        System.out.println("Data berhasil ditambahkan di akhir!");
    }

    // 4. Delete from beginning
    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("LinkedList kosong! Tidak ada data yang dihapus.");
            return;
        }
        
        Mahasiswa deleted = head;
        head = head.next;
        count--;
        System.out.println("Data dengan NIM " + deleted.nim + " berhasil dihapus dari awal!");
    }

    // 5. Delete given position
    public void deleteAtPosition(int position) {
        if (head == null) {
            System.out.println("LinkedList kosong! Tidak ada data yang dihapus.");
            return;
        }
        
        if (position < 1 || position > count) {
            System.out.println("Posisi tidak valid! Posisi harus antara 1 sampai " + count);
            return;
        }

        Mahasiswa deleted;
        if (position == 1) {
            deleted = head;
            head = head.next;
        } else {
            Mahasiswa current = head;
            for (int i = 1; i < position - 1; i++) {
                current = current.next;
            }
            deleted = current.next;
            current.next = current.next.next;
        }
        count--;
        System.out.println("Data dengan NIM " + deleted.nim + " berhasil dihapus dari posisi " + position + "!");
    }

    // 6. Delete from end
    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("LinkedList kosong! Tidak ada data yang dihapus.");
            return;
        }

        Mahasiswa deleted;
        if (head.next == null) {
            deleted = head;
            head = null;
        } else {
            Mahasiswa current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            deleted = current.next;
            current.next = null;
        }
        count--;
        System.out.println("Data dengan NIM " + deleted.nim + " berhasil dihapus dari akhir!");
    }

    // 7. Delete first occurrence by NIM
    public void deleteByNim(String nim) {
        if (head == null) {
            System.out.println("LinkedList kosong! Tidak ada data yang dihapus.");
            return;
        }

        Mahasiswa current = head;
        Mahasiswa previous = null;

        // Cek apakah data pertama yang akan dihapus
        if (current.nim.equals(nim)) {
            head = current.next;
            count--;
            System.out.println("Data dengan NIM " + nim + " berhasil dihapus!");
            return;
        }

        // Cari data dengan NIM yang sesuai
        while (current != null && !current.nim.equals(nim)) {
            previous = current;
            current = current.next;
        }

        if (current == null) {
            System.out.println("Data dengan NIM " + nim + " tidak ditemukan!");
            return;
        }

        previous.next = current.next;
        count--;
        System.out.println("Data dengan NIM " + nim + " berhasil dihapus!");
    }

    // 8. Show data
    public void showData() {
        if (head == null) {
            System.out.println("LinkedList kosong! Total data: 0");
            return;
        }

        System.out.println("\n==== DATA MAHASISWA ====");
        System.out.println("Total data: " + count);
        Mahasiswa current = head;
        int i = 1;
        while (current != null) {
            System.out.println(i + ". NIM: " + current.nim + ", Nama: " + current.nama);
            current = current.next;
            i++;
        }
        System.out.println("=======================\n");
    }

    public static void main(String[] args) {
        LinkedListMahasiswa list = new LinkedListMahasiswa();
        Scanner scanner = new Scanner(System.in);
        int choice;
        String nim, nama;
        int position;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Insert at beginning");
            System.out.println("2. Insert at given position");
            System.out.println("3. Insert at end");
            System.out.println("4. Delete from beginning");
            System.out.println("5. Delete given position");
            System.out.println("6. Delete from end");
            System.out.println("7. Delete first occurrence by NIM");
            System.out.println("8. Show data");
            System.out.println("9. Exit");
            System.out.print("Pilih menu (1-9): ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    list.insertAtBeginning(nim, nama);
                    break;

                case 2:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    System.out.print("Masukkan posisi (1 - " + (list.count + 1) + "): ");
                    position = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    list.insertAtPosition(nim, nama, position);
                    break;

                case 3:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    list.insertAtEnd(nim, nama);
                    break;

                case 4:
                    list.deleteFromBeginning();
                    break;

                case 5:
                    System.out.print("Masukkan posisi yang akan dihapus (1 - " + list.count + "): ");
                    position = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    list.deleteAtPosition(position);
                    break;

                case 6:
                    list.deleteFromEnd();
                    break;

                case 7:
                    System.out.print("Masukkan NIM yang akan dihapus: ");
                    nim = scanner.nextLine();
                    list.deleteByNim(nim);
                    break;

                case 8:
                    list.showData();
                    break;

                case 9:
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-9.");
            }
        } while (choice != 9);

        scanner.close();
    }
}