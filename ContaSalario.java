import java.util.*;
import java.util.stream.Collectors;

class ContaSalario {
    private String nome;
    private String setor;
    private double salario;

    public ContaSalario(String nome, String setor, double salario) {
        this.nome = nome;
        this.setor = setor;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public String getSetor() {
        return setor;
    }

    public double getSalario() {
        return salario;
    }

    @Override
    public String toString() {
        return nome + " | " + setor + " | R$" + salario;
    }
}

public class Main {
    public static void main(String[] args) {
        List<ContaSalario> contas = new ArrayList<>();

        // Criando 15 objetos
        contas.add(new ContaSalario("Ana", "TI", 3500));
        contas.add(new ContaSalario("Bruno", "TI", 4200));
        contas.add(new ContaSalario("Carlos", "Financeiro", 2800));
        contas.add(new ContaSalario("Daniela", "Financeiro", 3100));
        contas.add(new ContaSalario("Eduardo", "RH", 2500));
        contas.add(new ContaSalario("Fernanda", "RH", 2700));
        contas.add(new ContaSalario("Gustavo", "Marketing", 3000));
        contas.add(new ContaSalario("H
