import objeto.Escola;
import objeto.Professor;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)throws Exception {

        Professor professor1 = new Professor("Inacio", 21, "EBAC");

        professor1.setEscola("macknzie");
        professor1.setMateria("Matematica");
        professor1.setIdade(18);

        Escola escola = new Escola ("EBAC");
        escola.setCnpj("59564390769-4324");
        escola.setDiretor("João Neves");

        escola.addProfessor("Inácio");
        escola.addProfessor("João");
        escola.addProfessor("Carlos");

        String[] nomesProfessores =  escola.getNomesProfessores();

        for (int i = 0; i < nomesProfessores.length; i++){
            if (escola.getNomesProfessores()[i] != null)
                System.out.println(nomesProfessores[i]);
        }

        //System.out.println(professor1);


        Professor professor2 = new Professor("Caio", 65, "EBAC");


       // System.out.println(professor1);
      //  System.out.println(professor2);


    }
}