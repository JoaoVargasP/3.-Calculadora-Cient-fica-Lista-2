public class Exponenciacao extends Operacao {
    
    @Override
    public void executar(double a, double b){
        System.out.println(a + " ^ " + b + " = " + Math.pow(a, b));
    }
}
