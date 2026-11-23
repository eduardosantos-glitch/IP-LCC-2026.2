package br.ufpb.dcx.banco;

import java.util.List;
import java.util.LinkedList;

public class BancoList implements SistemaBanco {
    private String nome;
    private String cnpj;
    private List<Conta> contas;

    public BancoList(String nome, String cnpj,
                     List<Conta> contas) {
        this.setNome(nome);
        this.setCnpj(cnpj);
        this.contas = contas;
    }

    @Override
    public List<Conta> pesquisarContasComSaldoNegativo() {
        LinkedList<Conta> contasNeg = new LinkedList<>();
        for (Conta c : this.contas) {
            if (c.getSaldo() < 0) {
                contasNeg.add(c);
            }
        }
        return contasNeg;
    }

    @Override
    public boolean abrirConta(Conta novaConta) {
        for (Conta c : this.contas) {
            if (c.equals(novaConta)) {
                return false;
            }
        }
        this.contas.add(novaConta);
        return true;
    }

    @Override
    public void transferir(String numContaO, String numAgenciaO, String numContaD, String numAgenciaD, double valor) {
        Conta contaO = null;
        Conta contaD = null;
        for (Conta c : this.contas) {
            if (c.getNumeroAgencia().equals(numAgenciaO) && c.getNumeroConta().equals(numContaO)) {
                contaO = c;
            }
            if (c.getNumeroAgencia().equals(numAgenciaD) && c.getNumeroConta().equals(numContaD)) {
                contaD = c;
            }
        }
        if (contaO != null && contaD != null) {
            contaO.debitar(valor);
            contaD.creditar(valor);
        }

    }

    @Override
    public List<Conta> pesquisarContasDoCliente(String cpfCliente) {
        List<Conta> contasCliente = new LinkedList<>();
        for (Conta c : this.contas) {
            if (c.getCpfTitular().equals(cpfCliente)) {
                contasCliente.add(c);
            }
        }
        return contasCliente;
    }

    @Override
    public double consultarSaldoDisponivelDeConta(String numConta, String numAgencia) {
        double saldoDisp = 0.0;
        for (Conta c : this.contas) {
            if (c.getNumeroConta().equals(numConta) && c.getNumeroAgencia().equals(numAgencia)) {
                saldoDisp = c.getSaldoDisponivel();
            }
        }
        return saldoDisp;
    }

    @Override
    public double consultarSaldoDeConta(String numConta, String numAgencia) {
        double saldo = 0;
        for (Conta c : this.contas) {
            if (c.getNumeroConta().equals(numConta)
                    && c.getNumeroAgencia().equals(numAgencia)) {
                saldo = c.getSaldo();
            }
        }
        return saldo;
    }

    @Override
    public boolean sacarDeConta(String numConta, String numAgencia, double valor) {
        for (Conta c : this.contas) {
            if (c.getNumeroAgencia().equals(numAgencia) && c.getNumeroConta().equals(numConta)) {
                c.debitar(valor);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean depositarEmConta(String numConta, String numAgencia, double valor) {
        for (Conta c : this.contas) {
            if (c.getNumeroAgencia().equals(numAgencia) && c.getNumeroConta().equals(numConta)) {
                c.creditar(valor);
                return true;
            }
        }
        return false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}

public class ContaEspecial extends Conta {
    private double credito;

    public ContaEspecial(String cpf, String numC, String numAg, double saldo, double credito) {
        super(cpf, numC, numAg, saldo);
        this.credito = credito;
    }

    @Override
    public double getSaldoDisponivel() {
        return super.getSaldo() + this.credito;
    }

    public double getCredito() {
        return credito;
    }

    public void setCredito(double credito) {
        this.credito = credito;
    }
}


public class ProgramaBanco {
    public static void main(String[] args) {
        SistemaBanco banco = new BancoList("Banco UFPB", "12.345.678/0001-99", new LinkedList<>());

        Conta conta1 = new ContaSimples("434454-74", "333-9", "44-3", 300.0);
        banco.abrirConta(conta1);

        if (conta1.getSaldoDisponivel() == 300.0) {
            System.out.println("Saldo disponível verificado: R$ " + conta1.getSaldoDisponivel());
        } else {
            System.out.println("Saldo disponível diferente de 300: R$ " + conta1.getSaldoDisponivel());
        }

        Conta conta2 = new ContaEspecial("434454-74", "444-5", "44-3", 0.0, 1000.0);
        banco.abrirConta(conta2);

        banco.sacarDeConta("444-5", "44-3", 10.0);
        System.out.println("Saldo disponível da conta 444-5 após saque: R$ " + conta2.getSaldoDisponivel());

        List<Conta> contasDoCliente = banco.pesquisarContasDoCliente("434454-74");
        System.out.println("Quantidade de contas encontradas: " + contasDoCliente.size());
    }
}