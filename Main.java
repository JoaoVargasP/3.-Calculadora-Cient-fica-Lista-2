public class Main {
    
    public static void main(String[] args) {
        
        Operacao soma = new Soma();
        Operacao divisao = new Divisao();
        Operacao elevacao = new Exponenciacao();

        soma.executar(10, 2);
        divisao.executar(10, 2);
        elevacao.executar(10, 2);
    }
}
