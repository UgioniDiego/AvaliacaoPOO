class ContaBancaria {

    private int numero;
    private Cliente cliente;
    private double saldo;
    private double limite;

    public ContaBancaria(int numero, Cliente cliente, double saldo, double limite) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this.limite = limite;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");

        } else {

            System.out.println("ERRO, valor errado ou digitou algo errado CABAÇO.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && (this.saldo + this.limite) >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
            return true;
        } else {
            System.out.println("Saque não realizado. Sem saldo ou algo deu errado na conta.");
            return false;
        }
    }

    public void exibirSaldo() {
        System.out.println("Saldo da conta " + this.numero + ": R$" + this.saldo);
    }
}