package entities;

public class PessoaFisica extends Pessoa {

    private Double gastoSaude;

    public PessoaFisica(){
        super();
    }

    public PessoaFisica(String nome, Double rendaAnual, Double gastoSaude) {
        super(nome, rendaAnual);
        this.gastoSaude = gastoSaude;
    }

    public Double getGastoSaude() {
        return gastoSaude;
    }

    public void setGastoSaude(Double gastoSaude) {
        this.gastoSaude = gastoSaude;
    }


     @Override
    public double calculaImposto() {

        double resultado = 0.0;
        double desconto = gastoSaude / 2;

        if(getRendaAnual() < 20000.00){
            resultado = (getRendaAnual() * 0.15) - desconto;
        }else if ((getRendaAnual() >= 20000.00)) {
            resultado = (getRendaAnual() * 0.25) - desconto;
        }

        return resultado;
    }

     @Override
     public String toString() {
         return super.toString() + " $" + String.format("%.2f", calculaImposto());
     }

}
