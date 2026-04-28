import java.util.InputMismatchException;
import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- DADOS DO BANCO ---
        Cliente cliente1 = new Cliente("Clark Kent", "111.222.333-44");
        Conta conta1 = new ContaCorrente(cliente1);
        conta1.depositar(1500.0);

        Cliente cliente2 = new Cliente("Bruce Wayne", "888.999.000-11");
        Conta conta2 = new ContaPoupanca(cliente2);
        conta2.depositar(100000.0);

        Conta[] contasDoBanco = {conta1, conta2};
        Conta contaAtiva = contasDoBanco[0];

        int opcao = 0;

        do {
            try {
                System.out.println("\n=== ZZ BANK - MENU ===");
                System.out.println("Conta Ativa: " + contaAtiva.getNumero() + " (" + contaAtiva.getNomeTitular() + ")");
                System.out.println("1 - Exibir Dados");
                System.out.println("2 - Depositar");
                System.out.println("3 - Sacar");
                System.out.println("4 - Transferir");
                System.out.println("5 - Trocar de Conta (Login)");
                System.out.println("6 - Cobrar Taxa (C. Corrente)");
                System.out.println("7 - Render Juros (C. Poupança)");
                System.out.println("8 - Sair");
                System.out.print("Escolha uma opção: ");
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        contaAtiva.exibirDados();
                        break;
                    case 2:
                        System.out.print("Digite o valor para depositar: ");
                        contaAtiva.depositar(scanner.nextDouble());
                        break;
                    case 3:
                        System.out.print("Digite o valor para sacar: ");
                        contaAtiva.sacar(scanner.nextDouble());
                        break;
                    case 4:
                        System.out.print("Digite o número da conta destino: ");
                        int numContaDestino = scanner.nextInt();
                        Conta contaDestino = null;
                        for (Conta c : contasDoBanco) {
                            if (c.getNumero() == numContaDestino) {
                                contaDestino = c;
                            }
                        }

                        if (contaDestino != null && contaDestino != contaAtiva) {
                            System.out.print("Digite o valor para transferir: ");
                            contaAtiva.transferir(contaDestino, scanner.nextDouble());
                        } else {
                            System.out.println("Conta destino inválida ou igual à origem.");
                        }
                        break;
                    case 5:
                        System.out.println("\n--- CONTAS DISPONÍVEIS ---");
                        for (Conta c : contasDoBanco) {
                            System.out.println("Nº " + c.getNumero() + " - " + c.getClass().getSimpleName() + " - " + c.getNomeTitular());
                        }
                        System.out.print("Digite o número da conta desejada: ");
                        int numContaLogin = scanner.nextInt();
                        boolean encontrada = false;
                        for (Conta c : contasDoBanco) {
                            if (c.getNumero() == numContaLogin) {
                                contaAtiva = c;
                                encontrada = true;
                                break;
                            }
                        }
                        if (encontrada) System.out.println("Login efetuado com sucesso!");
                        else System.out.println("Conta não encontrada.");
                        break;
                    case 6:
                        if (contaAtiva instanceof ContaCorrente) {
                            ((ContaCorrente) contaAtiva).cobrarTaxa();
                        } else {
                            System.out.println("Opção válida apenas para Contas Correntes.");
                        }
                        break;
                    case 7:
                        if (contaAtiva instanceof ContaPoupanca) {
                            ((ContaPoupanca) contaAtiva).renderJuros();
                        } else {
                            System.out.println("Opção válida apenas para Contas Poupança.");
                        }
                        break;
                    case 8:
                        System.out.println("\nObrigado por usar o ZZ Bank. Volte sempre!");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite apenas números.");
                scanner.next(); // Limpa o buffer
            }
        } while (opcao != 8);

        scanner.close();
    }
}