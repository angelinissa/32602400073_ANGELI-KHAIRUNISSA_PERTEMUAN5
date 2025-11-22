public class AkunBank {
    private double saldo;
    protected String pemilik;
    public String bank = "Bank Nasional";

    public AkunBank(String pemilik, double saldo) {
        this.pemilik = pemilik;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setor(double nominal) {
        saldo += nominal;
        System.out.println("Setor: " + nominal);
    }
}
