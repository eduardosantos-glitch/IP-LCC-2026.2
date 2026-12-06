package br.ufpb.dcx;

public class Main {

    public static void main(String args[]) {
        SistemaReflorestamento sistema = new GerenciadorSistemaReflorestamento();
        switch(opcao) {
            case 1:
                try {
                    sistema.cadastrarProjeto(projeto);

                } catch (CadastroJaExistenteExeption e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 2:
                try {
                    sistema.cadastraVoluntario();
                } catch (CadastroJaExistenteException e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 3:
                try {
                    sistema.cadastrarEspeciesNativas();
                } catch (CadastroJaExistenteException e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 4:
                sistema.listarEspeciesNativas();
                break;
            case 5:
                sistema.listarVoluntarios();
                break;
            case 6:
                sistema.adicionarCadatro();
                break;
            case 7:
                sistema.excluirCadastro();
                break;
        }
    }
}

