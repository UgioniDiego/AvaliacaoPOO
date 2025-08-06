public class Main {
    public static void main(String[] args) {

     Cliente cliente = new Cliente("Diego", "12345678999", "1234567890001");
     Cliente cliente1 = new Cliente("João", "12345678998", "1234567890002");
     Cliente cliente2 = new Cliente("Juninho", "12345678997", "1234567890005");

     ContaEspecial contaEspecial = new ContaEspecial(123456, cliente, 0, 1000, 0.005);
     ContaEspecial contaEspecial1 = new ContaEspecial(24567, cliente1, 0, 1000, 0.005);
     ContaEspecial contaEspecial2 = new ContaEspecial(546448, cliente2, 0, 1000, 0.005);



    }
}