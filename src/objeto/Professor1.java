/*
package objeto;

public class Professor1 {
    protected String escola ;
    public String nome  ;
    public String materia ;
    public int idade;


    **APENAS UM CODIGO REALIZADO PARA ESTUDO**
    **APENAS UM CODIGO REALIZADO PARA ESTUDO**
    **APENAS UM CODIGO REALIZADO PARA ESTUDO**


    public Professor(String nome, int idade, String escola)throws Exception{
        this.nome = nome;
        validaIdade(idade);
        this.escola = escola;
    }

    public  Professor(String nome, int idade) throws Exception{

        this.nome = nome;
        validaIdade(idade);
    }

    public void lecionarMateria(){

        System.out.println("O professor " + nome + " esta dando a materia " + materia + " na escola " + escola);
    }

    public void finalizarMateria(){

        System.out.println("O professor " + nome + " fenalizou a materia " + materia + " na escola " + escola);
    }

    public void finalizarMateria(String saudacao){

        System.out.println(saudacao + " Materia " + materia + " finalizada ");
    }



    @Override
    public String toString() {
        return "Nome: " + nome + " Escola: " + escola + " Materia: " + materia + " idade: " + idade;
    }

    public void validaIdade(int idade) throws  Exception{
        if(idade < 18){
            throw new Exception("A idade de " + idade + "anos é invalida");
        }
        this.idade = idade;
    }
}
}
*/