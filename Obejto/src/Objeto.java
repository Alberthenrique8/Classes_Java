public class Objeto {
    public static void main(String[] args) {
        Metragem metragem = new Metragem();
        System.out.println(metragem.nomeGeladeira());
        System.out.println(metragem.getAltura());
        System.out.println(metragem.getLargura());
        System.out.println(metragem.getProfundidade());
        System.out.println(metragem.valorTotal());
    }
}