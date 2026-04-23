import model.Cliente;
import model.Hamburgueria;
import model.Pedido;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> ingredienteList  = new ArrayList<String>();

        ingredienteList.add("Pão");
        ingredienteList.add("Carne");
        ingredienteList.add("Queijo");
        ingredienteList.add("Salada");

        Hamburgueria hamburgueria = new Hamburgueria(ingredienteList, 19);

        System.out.println("Antes de tirar" + hamburgueria.getIngredientes());
        hamburgueria.tirarIngredientes("Queijo");
        System.out.println("Depois de tirar" + hamburgueria.getIngredientes());

        //Varrer lista (COM WHILE
        //Integer cont = 0;
        //Integer cont_ing = 0;
        //while (cont < 6){
        //  cont_ing += 1;
        //    System.out.println(ingredientesList.get(cont));
        //    cont = cont + 1;

        //}

        //System.out.println("A quantidade de ingredientes é: " + cont_ing);
        //Varrer Lista (COM FOR
        //int cont_ing = 0;
        //for(int cont = 0 ; cont < 0 ; cont++){
        //    cont_ing += 1;
        //    System.out.println(Hamburgueria.get(cont));

        //}

        Cliente Cliente = new Cliente("Danilo", "Ribeiro");

    }
}
