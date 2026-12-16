package br.ufpb.dcx;

public int pesquisarMaiorIdadeDosAtletas() {
    int maiorIdade = 0;
    for(Atleta a : tis.atletas) {
        if(a.getIdade() > maiorIdade) {
            maiorIdade = a.getIdade();
        }
    }
    return maiorIdade;
}
