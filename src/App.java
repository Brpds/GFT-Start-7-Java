import java.time.LocalDate;

import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Developer;
import br.com.dio.desafio.dominio.Mentoria;
import br.com.dio.desafio.dominio.Bootcamp;

public class App {
    public static void main(String[] args) {
        
        Curso curso1 = new Curso();

        curso1.setTitulo("GFT Java #7");
        curso1.setDescricao("Aprenda Java com uma multinacional");
        curso1.setCargaHoraria(60);

        Curso curso2 = new Curso();

        curso2.setTitulo("Javascript e Typescript");
        curso2.setDescricao("Curso de Javascript e Typescript combo");
        curso2.setCargaHoraria(40);

        Mentoria mentoria1 = new Mentoria();

        mentoria1.setTitulo("Mentoria #1: Introdução");
        mentoria1.setDescricao("Apresentação do curso para você");
        mentoria1.setData(LocalDate.now());
        //System.out.println(mentoria1);

        Bootcamp bootcamp1 = new Bootcamp();

        bootcamp1.setNome("Bootcamp Java Developer");
        bootcamp1.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp1.getConteudos().add(curso1);
        bootcamp1.getConteudos().add(curso2);
        bootcamp1.getConteudos().add(mentoria1);


        Developer developer1 = new Developer();

        /*
         * Adição da função de progresso atual do Developer.
         * Cada linha abaixo quando descomentada fará com que getProgressoAtual() retorne o estado atual
         * do developer no curso, retornando uma mensagem personalizada de acordo.
        */

        developer1.setNome("John Doe");
        //developer1.inscreverBootcamp(bootcamp1);
        //developer1.progredir();
        //developer1.progredir();
        //developer1.progredir();
        developer1.getProgressoAtual();

        /*
        System.out.println(developer1.getNome() + " está cursando: " + developer1.getConteudosInscritos());
        System.out.println(developer1.getNome() + " concluiu: " + developer1.getConteudosConcluidos());
        System.out.println("XP: " + developer1.calcularXp());
         */
        /*
        Developer developer2 = new Developer();
        developer2.setNome("Maria Hill");
        developer2.progredir();
        System.out.println(developer2.getNome() + " está cursando: " + developer2.getConteudosInscritos());
        System.out.println(developer2.getNome() + " concluiu: " + developer2.getConteudosConcluidos());
        System.out.println("XP: " + developer2.calcularXp());
         */
    }
}
