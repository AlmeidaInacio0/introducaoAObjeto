package objeto;

public class Professor {

    private String escola ;
    private String nome  ;
    private String materia ;
    private int idade;

        //POJO


        public Professor(String nome, int idade, String escola)throws Exception{
            this.nome = nome;
            this.escola = escola;
        }

       public  Professor(String nome, int idade) throws Exception{

          this.nome = nome;
          this.idade = validaIdade(idade);

        }




    @Override
    public String toString() {
        return "Nome: " + nome + " Escola: " + escola + " Materia: " + materia + " idade: " + idade;
    }

    private int validaIdade(int idade) throws  Exception{
        if(idade < 18){
            throw new Exception("A idade de " + idade + "anos é invalida");
        }
        return idade;
    }
        //get devolver o valor atual contido no atributo
    public String getEscola(){
            return escola;
    }
        //set atribuir valor a um atributo
    public void setEscola(String escola){
            this.escola = escola;
    }

    public String getNome() {
        return nome;
    }

    public String getMateria(String materia) {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) throws Exception {
        this.idade = validaIdade(idade);
    }
}
