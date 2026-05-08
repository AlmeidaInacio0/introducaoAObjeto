import objeto.Professor;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Professor professor1 = new Professor();

        professor1.nome = "Inácio";
        professor1.escola = "EBAC";
        professor1.idade = 21;
        professor1.materia = "Java";



        Professor professor2 = new Professor();

        professor2.nome = "Caio";
        professor2.escola = "EBAC";
        professor2.idade = 65;
        professor2.materia = "kotin";

        System.out.println(professor1);
        System.out.println(professor2);


    }
}