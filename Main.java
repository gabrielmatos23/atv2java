public class Main {
    public static void main(String[] args) {

        Departamento ti = new Departamento("TI");
        Departamento rh = new Departamento("RH");

        Funcionario f1 = new Funcionario("Gabriel", 5000.0, ti);
        Funcionario f2 = new Funcionario("Maria", 4500.0, ti);
        Funcionario f3 = new Funcionario("João", 4000.0, rh);

        ti.adicionarFuncionario(f1);
        ti.adicionarFuncionario(f2);
        rh.adicionarFuncionario(f3);

        ti.listarFuncionarios();
        rh.listarFuncionarios();
    }
}
