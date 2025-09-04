import java.util.ArrayList;
import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criando algumas contas
        ArrayList<Conta> contas = new ArrayList<>();
        contas.add(new ContaCorrente(101, "001", "João", 500.0));
        contas.add(new ContaPoupanca(102, "001", "Maria", 1000.0));
        contas.add(new ContaPJ(103, "002", "Empresa XYZ", 2000.0));

        System.out.println("=== Bem-vindo ao Banco ===");

        boolean sistemaAtivo = true;
        while (sistemaAtivo) {
            // Tela de login
            System.out.print("\nDigite o titular da conta (ou 'sair' para encerrar o sistema): ");
            String titularLogin = sc.nextLine();
            if (titularLogin.equalsIgnoreCase("sair")) {
                System.out.println("Encerrando o sistema. Até logo!");
                break;
            }

            System.out.print("Digite o número da conta: ");
            int numeroLogin = sc.nextInt();
            sc.nextLine(); // Consumir a quebra de linha
            System.out.print("Digite a agência da conta: ");
            String agenciaLogin = sc.nextLine();

            Conta contaAtual = null;
            for (Conta c : contas) {
                if (c.login(titularLogin, numeroLogin, agenciaLogin)) {
                    contaAtual = c;
                    break;
                }
            }

            if (contaAtual == null) {
                System.out.println("Conta não encontrada! Tente novamente.");
                continue; // Volta para o login
            }

            System.out.println("Login realizado com sucesso! Bem-vindo, " + contaAtual.titular);

            int opcao = 0;
            do {
                System.out.println("\nEscolha uma opção:");
                System.out.println("1 - Depositar");
                System.out.println("2 - Sacar");
                System.out.println("3 - Exibir saldo");
                System.out.println("4 - Mostrar tarifa mensal");
                System.out.println("0 - Sair da conta");
                System.out.print("Opção: ");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o valor para depósito: ");
                        double valorDep = sc.nextDouble();
                        contaAtual.depositar(valorDep);
                        break;
                    case 2:
                        System.out.print("Digite o valor para saque: ");
                        double valorSaq = sc.nextDouble();
                        contaAtual.sacar(valorSaq);
                        break;
                    case 3:
                        contaAtual.exibirSaldo();
                        break;
                    case 4:
                        System.out.println("Tarifa mensal: R$ " + contaAtual.calcularTarifaMensal());
                        break;
                    case 0:
                        System.out.println("Saindo da conta de " + contaAtual.titular + "...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } while (opcao != 0);

            sc.nextLine(); // Consumir a quebra de linha antes do próximo login
        }

        sc.close();
    }
}