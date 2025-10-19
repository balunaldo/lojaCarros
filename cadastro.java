import java.util.Scanner;
public class cadastro {
    public static void main(String args []){
        final int qtdVeiculos = 2;
        Scanner entrada = new Scanner(System.in);
        loja listaVeic[] = new loja[qtdVeiculos];

        for(int i = 0; i < qtdVeiculos; i++){
            listaVeic[i] = new loja();
            System.out.println("Veículo " + (i+1));
            System.out.println("Marca: ");
            listaVeic[i].marca = entrada.nextLine();
            System.out.println("Modelo: ");
            listaVeic[i].modelo = entrada.nextLine();
            System.out.println("Ano: ");
            listaVeic[i].ano = entrada.nextInt();
            System.out.println("Valor: ");
            listaVeic[i].valor = entrada.nextFloat();

            entrada.nextLine();
        }
        entrada.close();
        gerarLista(listaVeic);
        System.out.println("Total de vendas R$ " + somarVendas(listaVeic));
    }

    public static void gerarLista(loja[] listaVeic){
        System.out.println("\nVeículos: ");
        if(listaVeic == null) return;
        for(loja v: listaVeic){
            if(v != null){
                v.imprimeInfo();
            }
        }
    }

    public static double somarVendas(loja[] listaVeic){
        double total = 0.0;
        if(listaVeic == null) return total;
        for(loja v : listaVeic){
            if(v != null){
                total += v.valor;
            }
        }
        return total;
    }
}
