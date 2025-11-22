public class RekeningTabungan extends AkunBank {

    public RekeningTabungan(String pemilik, double saldo) {
        super(pemilik, saldo);
    }

    public void infoRekening() {
        System.out.println("Pemilik: " + pemilik);
        System.out.println("Saldo: " + getSaldo());
        System.out.println("Bank: " + bank);
    }
}
