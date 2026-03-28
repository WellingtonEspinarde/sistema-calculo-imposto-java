package entities;

public class PessoaJuridica extends Pessoa {

    private Integer numeroFuncionario;

    public PessoaJuridica(){
        super();
    }

    public PessoaJuridica(String nome, Double rendaAnual, Integer numeroFuncionario) {
        super(nome, rendaAnual);
        this.numeroFuncionario = numeroFuncionario;
    }

    public Integer getNumeroFuncionario() {
        return numeroFuncionario;
    }

    public void setNumeroFuncionario(Integer numeroFuncionario) {
        this.numeroFuncionario = numeroFuncionario;
    }

    @Override
    public double calculaImposto() {

       double resultado = 0.0;

       if (numeroFuncionario > 10) {
             resultado = (getRendaAnual() * 0.14);
       }else{
             resultado = (getRendaAnual() * 0.16);
       }

       return resultado;
    }

    @Override
     public String toString() {
         return super.toString() + " $" +  String.format("%.2f", calculaImposto());
     }
}
