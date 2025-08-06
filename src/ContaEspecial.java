class ContaEspecial extends ContaBancaria {
    private double taxaJuros;

    public ContaEspecial(int numero, Cliente cliente, double saldo, double limite, double taxaJuros) {
        super(numero, cliente, saldo, limite);
        this.taxaJuros = taxaJuros;
    }

    public double getTaxaJuros() {
        return taxaJuros;
    }

    public void setTaxaJuros(double taxaJuros) {
        this.taxaJuros = taxaJuros;
    }

    public void aplicarJuros() {
        double juros = getSaldo() * (this.taxaJuros / 100);
        depositar(juros);
        System.out.println("Juros de " + this.taxaJuros + "% aplicados: R$" + juros + " - SEJA FELIZ MEU JOVEM.");
    }
}