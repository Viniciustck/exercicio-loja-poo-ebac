import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Locale;

public class Loja {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        List<Produto> catalogo = new ArrayList<>();
        catalogo.add(new Produto("Televisão", 2500.00));
        catalogo.add(new Produto("Rádio", 300.00));
        catalogo.add(new Produto("Videogame", 1800.00));
        catalogo.add(new Produto("Tablet", 1200.00));
        catalogo.add(new Produto("Celular", 2200.00));

        List<Produto> carrinho = new ArrayList<>();

        System.out.println("======================================");
        System.out.println("Bem-vindo à Loja Digital EBAC!");
        System.out.println("======================================");

        int opcao;
        do {
            System.out.println("\nNOSSOS PRODUTOS:");
            for (int i = 0; i < catalogo.size(); i++) {
                Produto p = catalogo.get(i);
                System.out.printf("%d - %s (R$ %.2f)\n", (i + 1), p.getNome(), p.getPreco());
            }
            System.out.println("0 - Finalizar compra");
            System.out.print("Digite o número do produto que deseja comprar (ou 0 para sair): ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite apenas um número.");
                opcao = -1;
                continue;
            }

            if (opcao == 0) {
                break;
            } else if (opcao > 0 && opcao <= catalogo.size()) {
                Produto produtoEscolhido = catalogo.get(opcao - 1);

                int quantidade = 0;
                while (quantidade <= 0) {
                    System.out.print("Quantas unidades de " + produtoEscolhido.getNome() + " você deseja? ");
                    try {
                        quantidade = Integer.parseInt(scanner.nextLine());
                        if (quantidade <= 0) {
                            System.out.println("Quantidade deve ser positiva.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Quantidade inválida.");
                    }
                }

                for (int i = 0; i < quantidade; i++) {
                    carrinho.add(produtoEscolhido);
                }

                System.out.println(">> " + quantidade + "x " + produtoEscolhido.getNome() + " adicionado(s) ao carrinho!");

            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }

        } while (true);

        System.out.println("\n======================================");
        System.out.println("FINALIZANDO A COMPRA...");
        System.out.println("======================================");

        if (carrinho.isEmpty()) {
            System.out.println("Você não comprou nada. Obrigado pela visita!");
        } else {
            System.out.println("Seu carrinho de compras:");

            double precoFinal = 0.0;

            Map<String, Integer> contagemProdutos = new HashMap<>();

            for (Produto p : carrinho) {
                precoFinal += p.getPreco();
                contagemProdutos.put(p.getNome(), contagemProdutos.getOrDefault(p.getNome(), 0) + 1);
            }

            for (Map.Entry<String, Integer> entry : contagemProdutos.entrySet()) {
                System.out.println("- " + entry.getKey() + " (Quantidade: " + entry.getValue() + ")");
            }

            System.out.printf("\nVALOR TOTAL DA COMPRA: R$ %.2f\n", precoFinal);
            System.out.println("Obrigado por comprar na Loja Digital EBAC!");
        }

        scanner.close();
    }
}
