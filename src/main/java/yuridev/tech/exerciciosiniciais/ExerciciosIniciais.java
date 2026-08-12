package yuridev.tech.exerciciosiniciais;
import java.util.Scanner;

public class ExerciciosIniciais {
    public static Scanner grava = new Scanner(System.in);

    public static void main(String[] args) {
        int menu, exercicio;
        
        do{
            System.out.println("\n===== MENU ATIVIDADE INICIAL =====\n");
            
            System.out.println(" 1 - Calculadora de Descontos\n 2 - Calculadora de Salarios Minimos\n 3 - Calculo de Media\n 4 - Conversão de Centigrados para Fahrenheit\n 5 - Calculadora de Volume\n 6 - Exibir Enunciado\n");
            
            System.out.print("Insira o número do Exercicio desejado: ");
            menu = grava.nextInt();
            
            switch (menu){
                case 0:
                    System.out.println("===Encerrando o Sistema===");
                    System.exit(0);
                    break;
                case 1:
                    System.out.println("===Calculadora de Descontos===\n");
                    exercicio01();
                    break;
                case 2:
                    System.out.println("===Calculadora de Salarios Minimos===\n");
                    exercicio02();
                    break;
                case 3:
                    System.out.println("===Calculo de Media===\n");
                    exercicio03();
                    break;
                case 4:
                    System.out.println("===Conversão de Centigrados para Fahrenheit===\n");
                    exercicio04();
                    break;
                case 5:
                    System.out.println("===Calculadora de Volume===\n");
                    exercicio05();
                    break;
                case 6:
                    System.out.println("===Exibindo Enunciados===\n");
                    System.out.print("Insira o número correspondendo ao exercicio: ");
                    exercicio = grava.nextInt();
                    exibirQuestao(exercicio);
                    break;
                default:
                    System.out.println("Insira um valor valido.");
            }
        }while(menu != 0);
    }
    
    
    public static void exercicio01(){
        String nomeProduto;
        double precoProduto;
        
        
        System.out.println("Insira o nome do produto");
        nomeProduto = grava.next();
        
        System.out.println("Insira o valor do produto");
        precoProduto = grava.nextDouble();
        
        System.out.printf("O produto '%s' está custando %.2f na promoção \n", nomeProduto, precoProduto * 0.9);
    }
    
    public static void exercicio02(){
        float salarioMinimo, salario;
        System.out.println("Insira o valor do Salario Minimo atual: ");
        salarioMinimo = grava.nextFloat();
        System.out.println("Insira o seu salario: ");
        salario = grava.nextFloat();
        
        System.out.printf("O seu salario corresponde a %.2f salarios minimos\n", (salario / salarioMinimo));
        
    }
    
    public static void exercicio03(){
        float valor1, valor2;
        System.out.println("Insira o primeiro valor");
        valor1 = grava.nextFloat();
        System.out.println("Insira o srgundo valor");
        valor2 = grava.nextFloat();
        System.out.printf("A média entre os dois valores é: %.2f\n", (valor1 + valor2) / 2);
    }
    
    public static void exercicio04(){
        float celsius;
        System.out.println("Insira a temperatura em graus Centigrados");
        celsius = grava.nextFloat();
        System.out.printf("%.2f °C é igual a %.2f °F\n", celsius, (9 * celsius + 160) / 5);
    }
    
    public static void exercicio05(){
        float altura, raio;
        System.out.println("Insira a altura da lata em centimetros");
        altura = grava.nextFloat();
        System.out.println("Insira o raio da lata");
        raio = grava.nextFloat();
        System.out.printf("O volume da lata é: %.2f\n", (3.14159 * (raio * raio)) * altura);
    }
    
    public static void exibirQuestao(int numero){
        switch(numero){
            case 1:
                System.out.println("1 - Em época de pouco dinheiro, os comerciantes estão procurando aumentar suas \n" +
                "vendas oferecendo desconto.  Faça um programa que possa entrar com o nome \n" +
                "de um produto e seu  valor unitário e calcular e exibir  um novo valor com um \n" +
                "desconto de 9%.\n");
                break;
            case 2:
                System.out.println("2 - Para vários tributos, a base de cálculo é o salário mínimo.  Fazer um programa \n" +
                "que leia o valor do salário mínimo e o valor do salário de uma pessoa.  Calcular \n" +
                "e mostrar quantos salários mínimos ela ganha.\n ");
                break;
            case 3:
                System.out.println("3 - Faça um programa que leia dois valores e informe a média entre eles. (use float \n" +
                "como tipo de dado)\n. ");
                break;
            case 4:
                System.out.println("4 - Faça um programa que leia  uma temperatura em graus Centígrados e \n" +
                                    "apresente-a convertida em graus Fahrenheit.  A fórmula de conversão é:  F = (9 * C + 160) / 5 onde F é a temperatura em Fahrenheit\n" + 
                                    "e C em graus Centígrados\n");
                break;
            case 5:
                System.out.println("5 - Calcular  e apresentar o valor do volume de uma lata de óleo, utilizando a \n" +
                "fórmula: VOLUME = 3.14159 * R2 * ALTURA\n");
                break;
            default:
                System.out.println("Valor Incorreto!\n");
        }
    }
}


