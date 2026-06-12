public class Laboratorios {
    
    private String nome;
    private int maquinas;
    private int operantes;

    public Laboratorios(String n, int m, int o){
        this.nome = n;
        this.maquinas = m;
        this.operantes = o;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMaquinas() {
        return maquinas;
    }

    public void setMaquinas(int maquinas) {
        this.maquinas = maquinas;
    }

    public int getOperantes() {
        return operantes;
    }

    public void setOperantes(int operantes) {
        this.operantes = operantes;
    }


    boolean registrarDefeito(int inoperantes) {
        if (inoperantes <= this.maquinas) {
            this.operantes = this.operantes - inoperantes;
            return true;
        }else{
            return false;
        }
    }

    boolean registrarConcerto(int inoperantes, int concerto) {
        if (concerto <= inoperantes) {
            this.operantes = this.operantes + concerto;
            return true;
        }else{
            return false;
        }
    }

    void exibirDados(){
        System.out.println("Laboratorio: "+nome);
        System.out.println("Maquinas: "+maquinas);
        System.out.println("Maquinas operantes: "+operantes);
    }



}
