import java.util.Scanner;

public class Variable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Assalamu'alaikum");
        System.out.println("Izinkan saya memperkenalkan diri");

        System.out.print("Nama Lengkap : ");
        String nama = sc.nextLine();
        System.out.print("Tempat & Tanggal Lahir : ");
        String ttg = sc.nextLine();
        System.out.print("Jenis Kelamin : ");
        String jk = sc.nextLine();
        System.out.print("Alamat Lengkap : ");
        String alamat = sc.nextLine();
        System.out.print("No HP : ");
        int no = sc.nextInt();
        System.out.print("Penghasilan Sebulan : ");
        int penghasilan = sc.nextInt();

        sc.close();
    }
}