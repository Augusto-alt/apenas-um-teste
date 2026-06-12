public class Principal {
    public static void main(String[] args){

        Laboratorios[] lab = new Laboratorios[5];
        
        Laboratorios a1 = new Laboratorios("LAB I",38,35);
        Laboratorios a2 = new Laboratorios("LAB II", 32, 32);
        Laboratorios a3 = new Laboratorios("LAB III", 35, 32);
        Laboratorios a4 = new Laboratorios("LAB IV", 30,26);
        Laboratorios a5 = new Laboratorios("LAB V", 40, 38);

        lab[0]= a1;
        lab[1]= a2;
        lab[2]= a3;
        lab[3]= a4;
        lab[4]= a5;

        Laboratorios melhor = lab[0];

        a2.registrarDefeito(3);
        a3.registrarConcerto(3,2);


        for(int i = 0; i<lab.length; i++){
            lab[i].exibirDados();
            System.out.println("\n");
        }

        int totInoperantes = 0;
        for(int i =0; i<lab.length;i++){
            totInoperantes+= (lab[i].getMaquinas() - lab[i].getOperantes());
        }

        System.out.println("Total de maquinas inoperantes: "+totInoperantes);


        for(int i = 0; i<lab.length; i++){
            if(melhor.getOperantes() < lab[i].getOperantes()){
                melhor = lab[i];
            }
        }

        System.out.println("O melhor laboratorio é: "+melhor.getNome());

    }
    
}
