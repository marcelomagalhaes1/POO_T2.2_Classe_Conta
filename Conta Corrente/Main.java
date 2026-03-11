import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<ContaCorrente> contas = new ArrayList<ContaCorrente>();
        int opcao;

        do {
            System.out.println("\n=== MENU BANCO ===");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Saldo/extrato");
            System.out.println("3 - Sacar");
            System.out.println("4 - Depositar");
            System.out.println("5 - Transferir");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao == 1) {
                System.out.println("\n=== CRIAR NOVA CONTA ===");
                System.out.println("Dados do Titular:");
                System.out.print("Nome: ");
                String nome = entrada.nextLine();
                System.out.print("CPF: ");
                String cpf = entrada.nextLine();
                System.out.print("Telefone: ");
                String telefone = entrada.nextLine();
                System.out.print("Endereco: ");
                String endereco = entrada.nextLine();
                
                Titular titular = new Titular(nome, cpf, telefone, endereco);
                
                System.out.println("\nDados da Conta:");
                System.out.print("Numero da conta: ");
                int numeroConta = entrada.nextInt();
                entrada.nextLine();
                System.out.print("Agencia: ");
                String agencia = entrada.nextLine();
                System.out.print("Saldo inicial: R$ ");
                double saldoInicial = entrada.nextDouble();
                entrada.nextLine();
                
                ContaCorrente conta = new ContaCorrente(titular, numeroConta, agencia, saldoInicial);
                contas.add(conta);
                System.out.println("Conta criada com sucesso!");
                
            } else if (opcao == 2) {
                System.out.print("\nNumero da conta: ");
                int numeroConta = entrada.nextInt();
                
                ContaCorrente conta = buscarConta(contas, numeroConta);
                if (conta != null) {
                    conta.exibirExtrato();
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 3) {
                System.out.print("\nNumero da conta: ");
                int numeroConta = entrada.nextInt();
                System.out.print("Valor do saque: R$ ");
                double valor = entrada.nextDouble();
                
                ContaCorrente conta = buscarConta(contas, numeroConta);
                if (conta != null) {
                    boolean sucesso = conta.sacar(valor);
                    if (sucesso) {
                        System.out.println("Saque efetuado com sucesso!");
                    } else {
                        System.out.println("Saque nao efetuado. Saldo insuficiente ou valor invalido.");
                    }
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 4) {
                System.out.print("\nNumero da conta: ");
                int numeroConta = entrada.nextInt();
                System.out.print("Valor do deposito: R$ ");
                double valor = entrada.nextDouble();
                
                ContaCorrente conta = buscarConta(contas, numeroConta);
                if (conta != null) {
                    conta.depositar(valor);
                    System.out.println("Deposito realizado com sucesso!");
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 5) {
                System.out.print("\nNumero da conta de origem: ");
                int numeroOrigem = entrada.nextInt();
                System.out.print("Valor da transferencia: R$ ");
                double valor = entrada.nextDouble();
                System.out.print("Numero da conta de destino: ");
                int numeroDestino = entrada.nextInt();
                
                ContaCorrente contaOrigem = buscarConta(contas, numeroOrigem);
                ContaCorrente contaDestino = buscarConta(contas, numeroDestino);
                
                if (contaOrigem != null && contaDestino != null) {
                    boolean sucesso = contaOrigem.transferir(contaDestino, valor);
                    if (sucesso) {
                        System.out.println("Transferencia efetuada com sucesso!");
                    } else {
                        System.out.println("Transferencia nao efetuada. Saldo insuficiente ou valor invalido.");
                    }
                } else {
                    System.out.println("Conta nao encontrada.");
                }
                
            } else if (opcao == 0) {
                System.out.println("Encerrando sistema...");
            } else {
                System.out.println("Opcao invalida!");
            }
            
        } while (opcao != 0);

        entrada.close();
    }
    
    private static ContaCorrente buscarConta(ArrayList<ContaCorrente> contas, int numeroConta) {
        for (int i = 0; i < contas.size(); i++) {
            ContaCorrente conta = contas.get(i);
            if (conta.getNumeroConta() == numeroConta) {
                return conta;
            }
        }
        return null;
    }
}
