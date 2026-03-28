package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Pessoa;
import entities.PessoaFisica;
import entities.PessoaJuridica;

public class App {
    public static void main(String[] args) throws Exception {
        
        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);

        List<Pessoa> list = new ArrayList<>();

        System.out.print("Digite o numero de contribuintes: ");
        int n = scan.nextInt();
        scan.nextLine();
        System.out.println();

        for(int i=0; i<n; i++){

            System.out.println("Dados do contribuinte n " + (i+1) + ":");
            System.out.print("Pessoa física ou jurídica (f/j)?");
            char c = scan.next().charAt(0);
            scan.nextLine();

            if(c == 'f'){
                System.out.print("Digite o nome:");
                String nome = scan.nextLine();
                System.out.print("Digite a renda anual: ");
                double renda = scan.nextDouble();
                scan.nextLine();
                System.out.print("Digite o gasto com saude:");
                double saude = scan.nextDouble();

                list.add(new PessoaFisica(nome, renda, saude));
            }else if (c == 'j') {
                System.out.print("Digite o nome:");
                String nome = scan.nextLine();
                System.out.print("Digite a renda anual: ");
                double renda = scan.nextDouble();
                scan.nextLine();
                System.out.print("Digite o numero de funcionarios:");
                int funcionarios = scan.nextInt();
                scan.nextLine();

                list.add(new PessoaJuridica(nome, renda, funcionarios));  
            }
        }

        System.out.println();
        System.out.println("Impostos Pagos:");

        double totalImposto = 0.0;

        for (Pessoa p : list) {

            totalImposto += p.calculaImposto();
            System.out.println(p.toString());
        }

        System.out.println("TOTAL DE IMPOSTOS: $" + String.format("%.2f", totalImposto));

        scan.close();
    }
}
