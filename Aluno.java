Public class Aluno{
    private String nome;
    private tring matricula;
    private tring curso;


public Aluno (String nome, int matricula, String curso){
    this.nome = nome;
    this.matricula = matricula;
    this.curso = curso;
}

public String getNome(){
    return nome;
}

public String getMatricula(){
    return matricula;
}

public String getCurso(){
    return curso;
}

public void setNome(String nome){
    this.nome = nome;
}

public void setMatricula(String matricula){
    this.matricula = matricula;
}

public void setCurso(String curso){
    this.curso = curso
}

@Override
public String toString() {
    return nome + "(" + matricula + ") - " + curso;
}
}

public class Main{
    public static void Main(String[] args) {

        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("Gabriel", "010108", "Engenharia de Software"));
        alunos.add(new Aluno("Mauricio", "010209", "Medicina Veterinaria"));
        alunos.add(new Aluno("Amanda", "020310", "Nutrição"));
    
    
    for (Aluno a : alunos) {
        System.out.println(a);
    }
    
    }

}
