package br.ufpb.dcx;

public int calcularTempoTotalDeTarefasComDescricao (String descricaoTarefa) {
    int total = 0;
    for(Tarefa t: this.tarefas){
        if (t.getDescricao().equals(descricaoTarefa)){
            total += t.getTempoEmMinutos();
        }
    }
    return total;
}
