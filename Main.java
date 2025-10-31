public class Main {
    static class Dugum {
        public int veri;
        public Dugum kuyruk;

        public void yazdir() {
            System.out.print(" " + veri);
        }
    }

    static class BListe {
        private Dugum ilk;

        public BListe() {
            ilk = null;
        }

        public void basaEkle(int data) {
            Dugum yeni = new Dugum();
            yeni.veri = data;
            yeni.kuyruk = ilk;
            ilk = yeni;
        }

        public void yazdir() {
            Dugum temp = ilk;
            while (temp != null) {
                temp.yazdir();
                temp = temp.kuyruk;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        BListe liste = new BListe();
        liste.basaEkle(50);
        liste.basaEkle(30);
        liste.basaEkle(10);
        liste.basaEkle(100);

        System.out.print("Listedeki elemanlar:");
        liste.yazdir();
    }
}
