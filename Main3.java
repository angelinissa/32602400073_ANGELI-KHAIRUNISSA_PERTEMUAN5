public class Main3 {
    public static void main(String[] args) {
        RekeningTabungan rt = new RekeningTabungan("Andi", 1500000);

        rt.infoRekening();
        rt.setor(500000);

        System.out.println("Saldo sekarang: " + rt.getSaldo());
    }
}
