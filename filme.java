public class filme {

    public static void main(String[] args) {
        System.out.println("Bem vindos ao TecFlix");
        System.out.println("Filme: Homem-Aranha 2");

        int anoDeLancamento = 2004;
        System.out.println("Ano de lançamento " + anoDeLancamento);
        boolean incluidoNoPlano = true;
        double notaDoFilme = 7.5;
        // Média calculada pelas notas do Henrique, Welliton e Leo.
        double media = (10 + 8.0 + 10) / 3;
        System.out.println("A Média que os Meus Amigos deram " + media);

        String sinopse;
        sinopse = """
                Filme do Homem-Aranha melhor avaliado
                Estrelado por Tobey Maguire
                O filme tem nota muito alta
                e foi lançado em
                """ + anoDeLancamento;

        System.out.println(sinopse);
    }
}