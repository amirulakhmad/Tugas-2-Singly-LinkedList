class Mahasiswa:
    def __init__(self, nim, nama):
        self.nim = nim
        self.nama = nama
        self.next = None

class LinkedListMahasiswa:
    def __init__(self):
        self.head = None
        self.count = 0

    # 1. Insert at beginning
    def insert_at_beginning(self, nim, nama):
        new_mahasiswa = Mahasiswa(nim, nama)
        new_mahasiswa.next = self.head
        self.head = new_mahasiswa
        self.count += 1
        print("Data berhasil ditambahkan di awal!")

    # 2. Insert at given position
    def insert_at_position(self, nim, nama, position):
        if position < 1 or position > self.count + 1:
            print(f"Posisi tidak valid! Posisi harus antara 1 sampai {self.count + 1}")
            return

        if position == 1:
            self.insert_at_beginning(nim, nama)
            return

        new_mahasiswa = Mahasiswa(nim, nama)
        current = self.head
        
        for i in range(1, position - 1):
            current = current.next
        
        new_mahasiswa.next = current.next
        current.next = new_mahasiswa
        self.count += 1
        print(f"Data berhasil ditambahkan di posisi {position}!")

    # 3. Insert at end
    def insert_at_end(self, nim, nama):
        new_mahasiswa = Mahasiswa(nim, nama)
        
        if self.head is None:
            self.head = new_mahasiswa
        else:
            current = self.head
            while current.next:
                current = current.next
            current.next = new_mahasiswa
        
        self.count += 1
        print("Data berhasil ditambahkan di akhir!")

    # 4. Delete from beginning
    def delete_from_beginning(self):
        if self.head is None:
            print("LinkedList kosong! Tidak ada data yang dihapus.")
            return
        
        deleted = self.head
        self.head = self.head.next
        self.count -= 1
        print(f"Data dengan NIM {deleted.nim} berhasil dihapus dari awal!")

    # 5. Delete given position
    def delete_at_position(self, position):
        if self.head is None:
            print("LinkedList kosong! Tidak ada data yang dihapus.")
            return
        
        if position < 1 or position > self.count:
            print(f"Posisi tidak valid! Posisi harus antara 1 sampai {self.count}")
            return

        if position == 1:
            deleted = self.head
            self.head = self.head.next
        else:
            current = self.head
            for i in range(1, position - 1):
                current = current.next
            deleted = current.next
            current.next = current.next.next
        
        self.count -= 1
        print(f"Data dengan NIM {deleted.nim} berhasil dihapus dari posisi {position}!")

    # 6. Delete from end
    def delete_from_end(self):
        if self.head is None:
            print("LinkedList kosong! Tidak ada data yang dihapus.")
            return

        if self.head.next is None:
            deleted = self.head
            self.head = None
        else:
            current = self.head
            while current.next.next:
                current = current.next
            deleted = current.next
            current.next = None
        
        self.count -= 1
        print(f"Data dengan NIM {deleted.nim} berhasil dihapus dari akhir!")

    # 7. Delete first occurrence by NIM
    def delete_by_nim(self, nim):
        if self.head is None:
            print("LinkedList kosong! Tidak ada data yang dihapus.")
            return

        current = self.head
        previous = None

        # Cek apakah data pertama yang akan dihapus
        if current.nim == nim:
            self.head = current.next
            self.count -= 1
            print(f"Data dengan NIM {nim} berhasil dihapus!")
            return

        # Cari data dengan NIM yang sesuai
        while current and current.nim != nim:
            previous = current
            current = current.next

        if current is None:
            print(f"Data dengan NIM {nim} tidak ditemukan!")
            return

        previous.next = current.next
        self.count -= 1
        print(f"Data dengan NIM {nim} berhasil dihapus!")

    # 8. Show data
    def show_data(self):
        if self.head is None:
            print("LinkedList kosong! Total data: 0")
            return

        print("\n=== DATA MAHASISWA ===")
        print(f"Total data: {self.count}")
        current = self.head
        i = 1
        while current:
            print(f"{i}. NIM: {current.nim}, Nama: {current.nama}")
            current = current.next
            i += 1
        print("=======================\n")

def main():
    list_mhs = LinkedListMahasiswa()
    
    while True:
        print("\n==== MENU ====")
        print("1. Insert at beginning")
        print("2. Insert at given position")
        print("3. Insert at end")
        print("4. Delete from beginning")
        print("5. Delete given position")
        print("6. Delete from end")
        print("7. Delete first occurrence by NIM")
        print("8. Show data")
        print("9. Exit")
        
        try:
            choice = int(input("Pilih menu (1-9): "))
        except ValueError:
            print("Input harus angka!")
            continue

        if choice == 1:
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            list_mhs.insert_at_beginning(nim, nama)
        
        elif choice == 2:
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            try:
                position = int(input(f"Masukkan posisi (1 - {list_mhs.count + 1}): "))
                list_mhs.insert_at_position(nim, nama, position)
            except ValueError:
                print("Posisi harus angka!")
        
        elif choice == 3:
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            list_mhs.insert_at_end(nim, nama)
        
        elif choice == 4:
            list_mhs.delete_from_beginning()
        
        elif choice == 5:
            try:
                position = int(input(f"Masukkan posisi yang akan dihapus (1 - {list_mhs.count}): "))
                list_mhs.delete_at_position(position)
            except ValueError:
                print("Posisi harus angka!")
        
        elif choice == 6:
            list_mhs.delete_from_end()
        
        elif choice == 7:
            nim = input("Masukkan NIM yang akan dihapus: ")
            list_mhs.delete_by_nim(nim)
        
        elif choice == 8:
            list_mhs.show_data()
        
        elif choice == 9:
            print("Terima kasih! Program selesai.")
            break
        
        else:
            print("Pilihan tidak valid! Silakan pilih 1-9.")

if __name__ == "__main__":
    main()