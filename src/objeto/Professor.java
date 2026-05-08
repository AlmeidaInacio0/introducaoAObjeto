package objeto;

public class Professor {

    public String escola ;
    public String nome  ;
    public String materia ;
    public int idade;
    public void lecionarMateria(){

        System.out.println("O professor " + nome + " esta dando a materia " + materia + " na escola " + escola);
    }

    public void finalizarMateria(){

        System.out.println("O professor " + nome + " fenalizou a materia " + materia + " na escola " + escola);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " Escola " + escola + " Materia " + materia + " idade " + idade;
    }
}
