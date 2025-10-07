import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Product> produto = new ArrayList<>();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("==================");
            System.out.println("MERCADO DO TIÃO");
            System.out.println("==================");
            System.out.print("MENU\n1.Cadastrar produto\n2.Listar produtos\n3.Consultar produto\n" +
                    "4.Alterar preço\n5.Alterar quantidade\n6.Excluir produto\n7.Valor total em estoque\n8.Sair\n");
            System.out.println("==================");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            System.out.println("==================");

            switch (opcao){
                case 1:
                    Cadastrar_produto();
                    break;
                case 2:
                    Listar_produtos();
                    break;
                case 3:
                    Consultar_produto();
                    break;
                case 4:
                    Alteracao_preco();
                    break;
                case 5:
                    Alterar_quantidade();
                    break;
                case 6:
                    Excluir_produto();
                    break;
                case 7:
                    Valor_total_estoque();
                    break;
                case 8:
                    System.out.print("Saindo... ");
                    break;
                default:
                    System.out.print("Opcão inválida!");
            }
        }while(opcao != 8);
    }
    public static void Cadastrar_produto(){
        System.out.print("ID do produto: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nome do produto: ");
        String name = sc.nextLine();
        System.out.print("Preço: R$ ");
        double price = sc.nextDouble();
        System.out.print("Quantidade no estoque: ");
        int quantity = sc.nextInt();
        produto.add(new Product(id, name, price, quantity));
        System.out.println("Produto cadastrado com sucesso!");
    }

    public static void Listar_produtos(){
        for(Product x : produto){
            System.out.println(x.getName());
        }
    }

    public static void Consultar_produto(){
        System.out.print("Qual produto deseja consultar? ");
        int id = sc.nextInt();
        for(Product p : produto){
            if (p.getId() == id){
                System.out.println(p.getName());
            }else {
                System.out.print("Produto não encontrado... Tente outro ID: ");
                id = sc.nextInt();
                if(p.getId() == id){
                    System.out.println(p.getName());
                }
            }
        }
    }

    public static void Alteracao_preco(){
        System.out.print("Qual produto deseja alterar o preço? ");
        int id = sc.nextInt();
        for(Product x : produto){
            if(x.getId() == id) {
                System.out.print("Novo preço: ");
                double price = sc.nextDouble();
                x.setPrice(price);
            }
        }
        System.out.print("Preço atualizado com sucesso!\n");
    }

    public static void Alterar_quantidade(){
        System.out.print("Qual produto deseja alterar o estoque?");
        int id = sc.nextInt();
        for(Product p : produto){
            if(p.getId() == id){
                System.out.print("Nova quantidade: ");
                int quantity = sc.nextInt();
                p.setQuantity(quantity);
            }
        }
        System.out.println("Quantidade do produto alterada com sucesso!\n");
    }

    public static void Excluir_produto(){
        System.out.print("Qual ID deseja excluir? ");
        int id = sc.nextInt();

        for(Product p : produto){
            if (p.getId() == id){
                produto.remove(p);
                System.out.print("Produto removido com sucesso!\n");
                return;
            }
        }
        System.out.println("ID do produto não encontrado!\n");
    }

    public static void Valor_total_estoque(){
        double total = 0;
        for(Product p : produto){
            total += p.getPrice() * p.getQuantity();
        }
        System.out.printf("Valor total em estoque: R$ %.2f%n", total);
    }

}
