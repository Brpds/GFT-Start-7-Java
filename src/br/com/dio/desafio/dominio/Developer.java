package br.com.dio.desafio.dominio;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Developer {

    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos =  new LinkedHashSet<>();

    public void inscreverBootcamp(Bootcamp bootcamp){

        this.conteudosInscritos.addAll(bootcamp.getConteudos());
    

    }

    public void progredir(){
        Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
        if(conteudo.isPresent()){
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosInscritos.remove(conteudo.get());
        }else{
            System.err.println("Você não está matriculado em nenhum bootcamp. Inscreva-se!");
        }
    }

    public void getProgressoAtual(){
        if(this.conteudosInscritos.isEmpty() && this.conteudosConcluidos.isEmpty()){
            System.out.printf("%s não está inscrito nem concluiu nenhum curso!",this.getNome());
        }
        else if(!this.conteudosInscritos.isEmpty() && !this.conteudosConcluidos.isEmpty()){
            System.out.printf("%s está cursando: %s", this.getNome(), this.getConteudosInscritos());
            System.out.printf("\n%s concluiu: %s", this.getNome(), this.getConteudosConcluidos());
        }
        else if(this.conteudosInscritos.isEmpty() && !this.conteudosConcluidos.isEmpty()){
            System.out.printf("%s concluiu: %s", this.getNome(), this.getConteudosConcluidos());
        }
        else{
            System.out.printf("%s está cursando: %s", this.getNome(), this.getConteudosInscritos());
        }
    }

    public double calcularXp(){

        return this.conteudosConcluidos.stream().mapToDouble(conteudo -> conteudo.calcularXp()).sum();
    }

    public String getNome() {
        return nome;
    }

    public Set<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public Set<Conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setConteudosConcluidos(Set<Conteudo> conteudosConcluidos) {
        this.conteudosConcluidos = conteudosConcluidos;
    }

    public void setConteudosInscritos(Set<Conteudo> conteudosInscritos) {
        this.conteudosInscritos = conteudosInscritos;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Developer dev = (Developer) obj;
        return Objects.equals(nome, dev.nome) && Objects.equals(conteudosInscritos, dev.conteudosInscritos) && Objects.equals(conteudosConcluidos, dev.conteudosConcluidos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, conteudosConcluidos, conteudosInscritos);
    }
}
