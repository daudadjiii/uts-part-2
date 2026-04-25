# Deskripsi Tugas

Nama : DAUD ADJI LAKSONO

NPM : 25161562092

Kelas : 2A Informatika

![alt text](DAUD.jpeg-1.jpeg)

---

## Fungsi Rekursif

Fungsi rekursif adalah teknik pemrograman di mana sebuah fungsi memanggil dirinya sendiri secara langsung maupun tidak langsung untuk menyelesaikan masalah. Fungsi ini memecah masalah kompleks menjadi sub-masalah yang lebih kecil, hingga mencapai kondisi berhenti (*base case*).

Pada tugas ini, dibuat program untuk menampilkan deret Fibonacci menggunakan pendekatan rekursif.

---

## Deskripsi Tugas

Barisan Fibonacci:
0, 1, 1, 2, 3, 5, 8, 13, 21, ...

![Rumus Fibonacci](https://github.com/user-attachments/assets/157b1bbe-a247-4c29-93f2-9c8ac7edd53e)

Buat sebuah program Java yang dapat mencetak deret Fibonacci hingga suku ke-n menggunakan metode rekursif.

---

## Code

```java
package UTS;
import java.util.Scanner;

public class FibonacciRekursif {

    //fungsi rekursif
    static int fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan n: ");
        int n = input.nextInt();

        System.out.print("Deret Fibonacci: ");
        for (int i = 0; i <= n; i++) {
            System.out.print(fib(i) + " ");
        }

        input.close();
    }
 
}
```

---

## Output

### Jika user memasukkan n = 7

!![alt text](pakrozi1.png)

### Jika user memasukkan n = 11

!![alt text](pakrozi2.png)

### Jika user memasukkan n = 15

!![alt text](pakrozi3.png)