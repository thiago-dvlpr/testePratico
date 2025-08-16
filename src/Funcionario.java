import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa{

   BigDecimal salario;
   String funcao;

    @Override
    public String toString() {
        return "Funcionario{" +
                "Nome=" + nome +
                ", Funcao='" + funcao + '\'' +
                ", Salário='" + salario + '\'' +
                ", Data de nascimento=" + dataNascimento +
                '}';
    }

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }


}
