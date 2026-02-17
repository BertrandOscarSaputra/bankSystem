# 📄 Dokumentasi Sistem Bank (Bank System)

## Daftar Isi

1. [Gambaran Umum](#1-gambaran-umum)
2. [Struktur Proyek](#2-struktur-proyek)
3. [Diagram Kelas (Class Diagram)](#3-diagram-kelas-class-diagram)
4. [Penjelasan Setiap File](#4-penjelasan-setiap-file)
5. [Konsep OOP yang Digunakan](#5-konsep-oop-yang-digunakan)
6. [Alur Kerja Program](#6-alur-kerja-program)
7. [Cara Menjalankan Program](#7-cara-menjalankan-program)

---

## 1. Gambaran Umum

**Bank System** adalah aplikasi berbasis konsol (CLI) yang ditulis dalam bahasa **Java**. Sistem ini mensimulasikan operasi perbankan sederhana seperti membuat akun, menyetor uang (deposit), menarik uang (withdraw), dan memeriksa saldo.

Proyek ini mendemonstrasikan penerapan **4 pilar utama Object-Oriented Programming (OOP)**:

| Pilar OOP        | Penerapan dalam Proyek                                         |
| ---------------- | -------------------------------------------------------------- |
| **Encapsulation** | Field `protected`/`private` dengan getter/setter              |
| **Inheritance**   | `SavingsAccount` dan `CheckingAccount` mewarisi `Account`     |
| **Polymorphism**  | Override method `withdraw()` di setiap subclass               |
| **Abstraction**   | `Account` sebagai abstract class, `Transaction` sebagai interface |

---

## 2. Struktur Proyek

```
bankSystem/
├── Transaction.java       # Interface - kontrak untuk operasi transaksi
├── Account.java           # Abstract Class - blueprint dasar akun
├── SavingsAccount.java    # Concrete Class - akun tabungan
├── CheckingAccount.java   # Concrete Class - akun giro (dengan overdraft)
├── Bank.java              # Class pengelola daftar akun
├── Main.java              # Entry point - menu interaktif CLI
└── DOKUMENTASI.md         # File dokumentasi ini
```

---

## 3. Diagram Kelas (Class Diagram)

```
┌──────────────────────────┐
│    «interface»           │
│    Transaction           │
├──────────────────────────┤
│ + deposit(amount: double)│
│ + withdraw(amount: double)│
└────────────┬─────────────┘
             │ implements
             ▼
┌──────────────────────────────┐
│    «abstract»                │
│    Account                   │
├──────────────────────────────┤
│ # accountNumber: String      │
│ # balance: double            │
├──────────────────────────────┤
│ + Account(accNum, balance)   │
│ + getAccountNumber(): String │
│ + getBalance(): double       │
│ + deposit(amount: double)    │  ← implementasi dari Transaction
│ + withdraw(amount: double)   │  ← abstract (belum diimplementasi)
└──────────┬───────────────────┘
           │ extends
     ┌─────┴──────┐
     ▼            ▼
┌──────────────┐  ┌───────────────────────┐
│SavingsAccount│  │  CheckingAccount      │
├──────────────┤  ├───────────────────────┤
│-MINIMUM_     │  │- overdraftLimit:double│
│ BALANCE:50.0 │  ├───────────────────────┤
├──────────────┤  │+ CheckingAccount(     │
│+SavingsAccount│ │    accNum, bal, limit) │
│  (accNum,bal)│  │+ getOverdraftLimit()  │
│+withdraw()   │  │+ setOverdraftLimit()  │
└──────────────┘  │+ withdraw()           │
                  └───────────────────────┘

┌──────────────────────────────┐
│         Bank                 │
├──────────────────────────────┤
│ - accounts: ArrayList<Account>│
├──────────────────────────────┤
│ + Bank()                     │
│ + addAccount(acc: Account)   │
│ + findAccount(accNum): Account│
│ + showAllAccounts()          │
└──────────────────────────────┘

┌──────────────────────────────┐
│         Main                 │
├──────────────────────────────┤
│ + main(args: String[])       │  ← Entry point program
└──────────────────────────────┘
```

---

## 4. Penjelasan Setiap File

### 4.1. `Transaction.java` — Interface

```java
public interface Transaction {
    void deposit(double amount);
    void withdraw(double amount);
}
```

**Fungsi:** Mendefinisikan **kontrak** (contract) yang harus dipatuhi oleh setiap kelas yang mengimplementasikannya. Setiap kelas yang `implements Transaction` **wajib** menyediakan implementasi method `deposit()` dan `withdraw()`.

**Konsep OOP:** **Abstraction** — menyembunyikan detail implementasi dan hanya menampilkan "apa yang bisa dilakukan" (what), bukan "bagaimana melakukannya" (how).

---

### 4.2. `Account.java` — Abstract Class

```java
public abstract class Account implements Transaction {
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) { ... }
    public String getAccountNumber() { ... }
    public double getBalance() { ... }

    @Override
    public void deposit(double amount) { ... }   // sudah diimplementasi

    @Override
    public abstract void withdraw(double amount); // belum diimplementasi
}
```

**Fungsi:** Menjadi **blueprint (cetak biru)** untuk semua jenis akun. Kelas ini:

- **Mengimplementasi** interface `Transaction`
- **Menyediakan implementasi** untuk `deposit()` (karena logikanya sama untuk semua jenis akun)
- **Mendeklarasikan `withdraw()` sebagai abstract** (karena setiap jenis akun memiliki aturan penarikan yang berbeda)

**Konsep OOP:**

- **Encapsulation** — field `accountNumber` dan `balance` menggunakan access modifier `protected`, hanya bisa diakses oleh kelas itu sendiri dan subclass-nya.
- **Abstraction** — method `withdraw()` dideklarasikan abstract sehingga subclass **wajib** mengimplementasikannya sendiri.

---

### 4.3. `SavingsAccount.java` — Concrete Class (Akun Tabungan)

```java
public class SavingsAccount extends Account {
    private static final double MINIMUM_BALANCE = 50.0;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        // Logika: saldo setelah penarikan tidak boleh kurang dari 50.0
    }
}
```

**Fungsi:** Merepresentasikan **akun tabungan** dengan aturan saldo minimum sebesar `50.0`. Nasabah tidak boleh menarik uang jika saldo setelah penarikan akan turun di bawah batas minimum.

**Konsep OOP:**

- **Inheritance** — mewarisi semua properti dan method dari `Account` menggunakan kata kunci `extends`.
- **Polymorphism** — meng-override method `withdraw()` dengan logika spesifik akun tabungan.
- **Encapsulation** — `MINIMUM_BALANCE` bersifat `private static final`, hanya bisa diakses di dalam kelas ini.

**Aturan bisnis:**
- Jika `(balance - amount) < 50.0` → penarikan **ditolak**
- Jika `amount <= 0` → jumlah **tidak valid**

---

### 4.4. `CheckingAccount.java` — Concrete Class (Akun Giro)

```java
public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        // Logika: boleh menarik melebihi saldo, selama masih dalam batas overdraft
    }
}
```

**Fungsi:** Merepresentasikan **akun giro** yang memiliki fitur **overdraft** (cerukan). Nasabah diperbolehkan menarik melebihi saldo yang tersedia, selama total penarikan tidak melebihi `(balance + overdraftLimit)`.

**Konsep OOP:**

- **Inheritance** — mewarisi dari `Account`.
- **Polymorphism** — meng-override `withdraw()` dengan logika overdraft yang berbeda dari `SavingsAccount`.
- **Encapsulation** — `overdraftLimit` bersifat `private` dengan getter dan setter yang memvalidasi input.

**Aturan bisnis:**
- Jika `amount > (balance + overdraftLimit)` → penarikan **ditolak**
- Jika saldo menjadi negatif setelah penarikan → tampilkan **peringatan overdraft**

---

### 4.5. `Bank.java` — Class Pengelola

```java
public class Bank {
    private ArrayList<Account> accounts;

    public Bank() { ... }
    public void addAccount(Account account) { ... }
    public Account findAccount(String accountNumber) { ... }
    public void showAllAccounts() { ... }
}
```

**Fungsi:** Bertindak sebagai **pengelola (manager)** yang menyimpan dan mengelola koleksi akun menggunakan `ArrayList<Account>`. Kelas ini menyediakan operasi:

| Method            | Deskripsi                                    |
| ----------------- | -------------------------------------------- |
| `addAccount()`    | Menambah akun baru ke daftar                 |
| `findAccount()`   | Mencari akun berdasarkan nomor rekening      |
| `showAllAccounts()`| Menampilkan semua akun yang terdaftar       |

**Konsep OOP:**

- **Encapsulation** — `accounts` bersifat `private`, hanya bisa dimanipulasi melalui method publik.
- **Polymorphism** — parameter `addAccount()` bertipe `Account` (abstract), sehingga bisa menerima objek `SavingsAccount` **maupun** `CheckingAccount`. Ini adalah contoh **polimorfisme pada parameter** (parameter polymorphism).

---

### 4.6. `Main.java` — Entry Point

```java
public class Main {
    public static void main(String[] args) {
        // Menu interaktif do-while loop
        // Pilihan: Create Account, Deposit, Withdraw, Check Balance, Show Accounts, Exit
    }
}
```

**Fungsi:** Menyediakan **antarmuka pengguna berbasis teks** (CLI) dengan menu loop `do-while`. Pengguna berinteraksi melalui input `Scanner`.

**Fitur menu:**

| Pilihan | Aksi                       |
| ------- | -------------------------- |
| 1       | Buat akun baru (Savings)   |
| 2       | Setor uang (Deposit)       |
| 3       | Tarik uang (Withdraw)      |
| 4       | Cek saldo (Check Balance)  |
| 5       | Lihat semua akun           |
| 0       | Keluar dari program        |

---

## 5. Konsep OOP yang Digunakan

### 5.1. 🔒 Encapsulation (Enkapsulasi)

**Definisi:** Menyembunyikan data internal objek dan hanya mengizinkan akses melalui method publik (getter/setter).

**Penerapan dalam kode:**

```java
// Account.java
protected String accountNumber;  // hanya bisa diakses oleh subclass
protected double balance;

public String getAccountNumber() { return accountNumber; }  // getter
public double getBalance() { return balance; }               // getter
```

```java
// Bank.java
private ArrayList<Account> accounts;  // tidak bisa diakses dari luar

// Manipulasi hanya melalui method publik:
public void addAccount(Account account) { accounts.add(account); }
```

```java
// CheckingAccount.java
private double overdraftLimit;

public double getOverdraftLimit() { return overdraftLimit; }  // getter
public void setOverdraftLimit(double limit) {                 // setter dengan validasi
    if (limit >= 0) this.overdraftLimit = limit;
}
```

**Mengapa penting?** Mencegah perubahan data secara tidak sengaja dari luar kelas dan memastikan data selalu valid (misalnya overdraft limit tidak boleh negatif).

---

### 5.2. 🧬 Inheritance (Pewarisan)

**Definisi:** Mekanisme di mana sebuah kelas (subclass) mewarisi properti dan method dari kelas lain (superclass).

**Penerapan dalam kode:**

```
Transaction (interface)
    └── Account (abstract class) ← implements Transaction
            ├── SavingsAccount   ← extends Account
            └── CheckingAccount  ← extends Account
```

```java
// SavingsAccount.java
public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);  // memanggil constructor parent
    }
}
```

**Apa yang diwariskan?**

| Dari `Account`      | Ke `SavingsAccount` & `CheckingAccount` |
| ------------------- | --------------------------------------- |
| `accountNumber`     | ✅ Diwariskan (protected)               |
| `balance`           | ✅ Diwariskan (protected)               |
| `getAccountNumber()`| ✅ Diwariskan                           |
| `getBalance()`      | ✅ Diwariskan                           |
| `deposit()`         | ✅ Diwariskan (sudah diimplementasi)    |
| `withdraw()`        | ❌ Harus diimplementasi sendiri (abstract)|

**Mengapa penting?** Menghindari duplikasi kode. Method `deposit()` dan field `accountNumber`, `balance` hanya ditulis **sekali** di `Account`, lalu diwarisi oleh semua subclass.

---

### 5.3. 🎭 Polymorphism (Polimorfisme)

**Definisi:** Kemampuan satu method/objek untuk memiliki banyak bentuk. Satu nama method yang sama bisa memiliki perilaku berbeda di kelas yang berbeda.

**Penerapan dalam kode — Runtime Polymorphism (Method Overriding):**

```java
// SavingsAccount — withdraw dengan aturan saldo minimum
@Override
public void withdraw(double amount) {
    if ((balance - amount) < MINIMUM_BALANCE) {
        System.out.println("Withdrawal denied! Minimum balance must be maintained.");
    } else {
        balance -= amount;
    }
}

// CheckingAccount — withdraw dengan aturan overdraft
@Override
public void withdraw(double amount) {
    if (amount > (balance + overdraftLimit)) {
        System.out.println("Withdrawal denied! Exceeds balance + overdraft.");
    } else {
        balance -= amount;
    }
}
```

**Penerapan — Polymorphism pada tipe variabel:**

```java
// Bank.java - parameter bertipe Account (abstract)
private ArrayList<Account> accounts;  // bisa menampung SavingsAccount DAN CheckingAccount

public void addAccount(Account account) {  // menerima semua subclass Account
    accounts.add(account);
}
```

```java
// Main.java - saat memanggil withdraw(), Java otomatis memanggil versi yang benar
Account acc = bank.findAccount(accNum);  // acc bisa SavingsAccount atau CheckingAccount
acc.withdraw(wd);  // Java memilih withdraw() yang tepat berdasarkan tipe objek sebenarnya
```

**Mengapa penting?** Memungkinkan penulisan kode yang **fleksibel** dan **extensible**. Kita bisa menambahkan jenis akun baru (misal `BusinessAccount`) tanpa mengubah kode di `Bank.java` atau `Main.java`.

---

### 5.4. 🧊 Abstraction (Abstraksi)

**Definisi:** Menyembunyikan detail implementasi dan hanya menampilkan fungsionalitas yang relevan kepada pengguna.

**Penerapan — Interface (`Transaction`):**

```java
public interface Transaction {
    void deposit(double amount);
    void withdraw(double amount);
}
```

Interface `Transaction` mendefinisikan **APA** yang bisa dilakukan (deposit dan withdraw), tapi **TIDAK** mendefinisikan **BAGAIMANA** caranya. Detail implementasi diserahkan ke kelas yang mengimplementasikannya.

**Penerapan — Abstract Class (`Account`):**

```java
public abstract class Account implements Transaction {
    // ...
    public abstract void withdraw(double amount);  // "apa" tanpa "bagaimana"
}
```

Method `withdraw()` dideklarasikan abstract di `Account` karena setiap jenis akun punya aturan penarikan yang berbeda. `Account` hanya menyatakan bahwa "setiap akun **harus bisa** melakukan penarikan", tapi detailnya diserahkan ke masing-masing subclass.

**Perbandingan Interface vs Abstract Class dalam proyek ini:**

| Aspek              | `Transaction` (Interface)           | `Account` (Abstract Class)            |
| ------------------ | ----------------------------------- | ------------------------------------- |
| **Tujuan**         | Kontrak murni (100% abstraksi)      | Blueprint parsial (sebagian konkret)  |
| **Method**         | Semua abstract                      | Campuran abstract & konkret           |
| **Field**          | Tidak ada                           | Ada (`accountNumber`, `balance`)      |
| **Constructor**    | Tidak ada                           | Ada                                   |
| **Implementasi**   | Tidak ada method body               | `deposit()` sudah ada implementasinya |

---

## 6. Alur Kerja Program

```
Program dimulai (Main.main)
        │
        ▼
┌─── Tampilkan Menu ◄──────────────────┐
│       │                              │
│       ▼                              │
│   Input pilihan user                 │
│       │                              │
│   ┌───┴───────────────────────┐      │
│   │                           │      │
│   ▼                           ▼      │
│ Pilihan 1:                 Pilihan 2-4:
│ Buat SavingsAccount       Cari akun via
│ → bank.addAccount()       findAccount()
│                              │
│                         ┌────┴────┐
│                         │         │
│                     Ditemukan   Tidak
│                         │     ditemukan
│                         ▼         │
│                   Lakukan         ▼
│                   operasi    "Account
│                   (deposit/   not found!"
│                   withdraw/
│                   cek saldo)
│                         │
│                         │
└─────────────────────────┘
        │
   Pilihan 0 → "Thank You" → Program selesai
```

---

## 7. Cara Menjalankan Program

### Prasyarat
- **Java JDK** versi 8 atau lebih baru sudah terinstal
- Terminal / Command Prompt

### Langkah-langkah

```bash
# 1. Masuk ke direktori proyek
cd c:\Codes\bankSystem

# 2. Compile semua file Java
javac *.java

# 3. Jalankan program
java Main
```

### Contoh Penggunaan

```
=== BANK SYSTEM ===
1. Create Account
2. Deposit
3. Withdraw
4. Check Balance
5. Show Accounts
0. Exit
Pilih menu: 1
Account Number: ACC001
Initial Balance: 1000
Account Successfully Added!

Pilih menu: 2
Account Number: ACC001
Amount: 500
Deposit successful!

Pilih menu: 4
Account Number: ACC001
Balance: 1500.0

Pilih menu: 3
Account Number: ACC001
Amount: 1500
Withdrawal denied! Minimum balance of 50.0 must be maintained.
Maximum you can withdraw: 1450.0
```

---

## Ringkasan Relasi Antar Kelas

| Hubungan                         | Keterangan                                                   |
| -------------------------------- | ------------------------------------------------------------ |
| `Account` ── implements ──▶ `Transaction` | Account mengimplementasikan kontrak interface Transaction |
| `SavingsAccount` ── extends ──▶ `Account` | SavingsAccount mewarisi dari Account                    |
| `CheckingAccount` ── extends ──▶ `Account`| CheckingAccount mewarisi dari Account                   |
| `Bank` ── has-a ──▶ `ArrayList<Account>`  | Bank memiliki koleksi objek Account (Composition)       |
| `Main` ── uses ──▶ `Bank`                 | Main menggunakan Bank untuk menjalankan operasi         |

---

> 📌 **Catatan:** Saat ini, menu **Create Account** pada `Main.java` hanya membuat `SavingsAccount`. Untuk membuat `CheckingAccount`, pengguna perlu menambahkan opsi tambahan pada menu agar user bisa memilih jenis akun (Savings atau Checking) beserta parameter `overdraftLimit`.
