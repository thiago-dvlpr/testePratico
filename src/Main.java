import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        String nome, funcao;
        int dia, mes, ano;
        BigDecimal salario;

        int numeroFuncionarios = 0;
        int opcao = 0;
        LocalDate MIN = LocalDate.of(Year.MIN_VALUE, 1, 1);
        List<Funcionario> funcionarios = new ArrayList<>();

        Scanner sc = new Scanner (System.in);

        System.out.println("MENU");
        System.out.println("1 - INSERIR FUNCIONÁRIOS");
        System.out.println("2 - REMOVER FUNCIONÁRIO");
        System.out.println("3 - IMPRIMIR TODOS OS FUNCIONÁRIOS");
        System.out.println("4 - AUMENTO DE 10% PARA FUNCIONÁRIOS");
        System.out.println("5 - AGRUPAR FUNCIONÁRIO POR FUNÇÃO EM UM MAP");
        System.out.println("6 - IMPRIMIR FUNCIONÁRIOS, AGRUPADOS POR FUNÇÃO");
        System.out.println("7 - IMPRIMIR FUNCIONÁRIOS QUE FAZEM ANIVERSÁRIO NO MÊS 10 E 12");
        System.out.println("8 - IMPRIMIR FUNCIONÁRIO COM MAIOR IDADE");
        System.out.println("9 - IMPRIMIR A LISTA DE FUNCIONÁRIOS, POR ORDEM ALFABÉTICA");
        System.out.println("10 - IMPRIMIR O TOTAL DOS SALÁRIOS DOS FUNCIONÁRIOS");
        System.out.println("11 - IMPRIMIR QUANTOS SALÁRIOS MÍNIMOS GANHA CADA FUNCIONÁRIO");
        System.out.println("Digite a opção desejada: ");
        opcao = sc.nextInt();
        do{
            switch (opcao) {
                case 1: {
                    System.out.println("Quantos funcionários deseja inserir? ");
                    numeroFuncionarios = sc.nextInt();

                    for (int y = 0; y < numeroFuncionarios; y++ ){
                        System.out.println(funcionarios.size()+1 + "º funcionário. ");
                        System.out.println("Nome do funcionário: ");
                        nome = sc.next();
                        System.out.println("Vamos inserir a data de nascimento.");
                        System.out.println("Dia de nascimento: ");
                        dia = sc.nextInt();
                        System.out.println("Mês de nascimento: ");
                        mes = sc.nextInt();
                        System.out.println("Ano de nascimento: ");
                        ano = sc.nextInt();
                        System.out.println("Salário: ");
                        salario = sc.nextBigDecimal();
                        System.out.println("Função: ");
                        funcao = sc.next();

                        Funcionario funcionario = new Funcionario(nome, LocalDate.of(ano, mes, dia), salario, funcao);
                        funcionarios.add(funcionarios.size(), funcionario);



                        System.out.println("Funcionário registrado!");
                    }
                }
                break;

                case 2:{
                    for (int y = 0; y < funcionarios.size(); y++ ){
                        if (funcionarios.get(y).nome.equals("João")){
                            funcionarios.remove(y);
                            System.out.println("Funcionário removido!");
                        }

                    }
                }
                break;

                case 3:{
                    System.out.println("LISTA DE FUNCIONÁRIOS");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    for (int y = 0; y < funcionarios.size(); y++ ){
                        System.out.println(y+1 + "º FUNCIONÁRIO: ");
                        System.out.println("Nome: " + funcionarios.get(y).nome);
                        System.out.println("Função: " + funcionarios.get(y).funcao);
                        //Não soube desenvolver formatação de salário.
                        System.out.println("Salário: " + funcionarios.get(y).salario);
                        LocalDate data = funcionarios.get(y).dataNascimento;
                        System.out.println("Data de nascimento: " + data.format(formatter));
                    }


                }
                break;

                case 4:{
                    funcionarios.forEach(funcionario -> {
                        double salarioAnterior = funcionario.salario.doubleValue();
                        funcionario.salario = (BigDecimal.valueOf(salarioAnterior * 1.10));
                        System.out.println("Salários atualizados!");
                    });

                }
                break;

                case 5:{
                    //Não soube desenvolver
                }
                break;

                case 6:{
                    //Não soube desenvolver

                }
                break;

                case 7:{
                    funcionarios.forEach(funcionario -> {
                        if (funcionario.dataNascimento.getMonthValue() == 10 || funcionario.dataNascimento.getMonthValue() == 12){
                            System.out.println(funcionario);


                        }
                    });


                }
                break;

                case 8: {
                    int funcionarioMaisVelho = calcularFuncionarioMaisVelho(MIN, funcionarios);

                    System.out.print("O funcionário mais velho é: ");
                    System.out.print(funcionarios.get(funcionarioMaisVelho).nome);
                    System.out.println(" com "+ LocalDate.now().compareTo(funcionarios.get(funcionarioMaisVelho).dataNascimento) + " anos");
                }
                break;

                case 9: {

                }
                break;
                case 10: {
                    double totalSalarios = 0.0;
                    for (Funcionario funcionario : funcionarios) {
                        double salarioFuncionario = funcionario.salario.doubleValue();
                        totalSalarios = totalSalarios + salarioFuncionario;
                    }
                    System.out.println("Total dos salários: R$" + totalSalarios);

                }
                break;
                case 11: {
                    double qtdSalarios = 0;
                    for (Funcionario funcionario : funcionarios) {
                        qtdSalarios = funcionario.salario.doubleValue() / 1212.00;
                        System.out.println(funcionario.nome + " recebe " + qtdSalarios + " salários mínimos.");
                    }

                }
                break;



            }


            System.out.println("1 - INSERIR FUNCIONÁRIOS");
            System.out.println("2 - REMOVER FUNCIONÁRIO");
            System.out.println("3 - IMPRIMIR TODOS OS FUNCIONÁRIOS");
            System.out.println("4 - AUMENTO DE 10% PARA FUNCIONÁRIOS");
            System.out.println("5 - AGRUPAR FUNCIONÁRIO POR FUNÇÃO EM UM MAP");
            System.out.println("6 - IMPRIMIR FUNCIONÁRIOS, AGRUPADOS POR FUNÇÃO");
            System.out.println("7 - IMPRIMIR FUNCIONÁRIOS QUE FAZEM ANIVERSÁRIO NO MÊS 10 E 12");
            System.out.println("8 - IMPRIMIR FUNCIONÁRIO COM MAIOR IDADE");
            System.out.println("9 - IMPRIMIR A LISTA DE FUNCIONÁRIOS, POR ORDEM ALFABÉTICA");
            System.out.println("10 - IMPRIMIR O TOTAL DOS SALÁRIOS DOS FUNCIONÁRIOS");
            System.out.println("11 - IMPRIMIR QUANTOS SALÁRIOS MÍNIMOS GANHA CADA FUNCIONÁRIO");
            System.out.println("Digite a opção desejada (Digite 0 para sair): ");
            opcao = sc.nextInt();
        } while (opcao != 0);

    }

    private static int calcularFuncionarioMaisVelho(LocalDate MIN, List<Funcionario> funcionarios) {
        LocalDate menorData = MIN;
        int funcionarioMaisVelho = 0;
        for (int y = 0; y < funcionarios.size(); y++) {
            if (y == 0) {
                menorData = funcionarios.get(y).dataNascimento;
            } else if (funcionarios.get(y).dataNascimento.isBefore(menorData)) {
                menorData = funcionarios.get(y).dataNascimento;
                funcionarioMaisVelho = y;
            }
        }
        return funcionarioMaisVelho;
    }
}