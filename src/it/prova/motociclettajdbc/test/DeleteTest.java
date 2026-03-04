package it.prova.motociclettajdbc.test;

import it.prova.motociclettajdbc.dao.MotociclettaDAO;
import it.prova.motociclettajdbc.model.Motocicletta;

import java.util.List;

public class DeleteTest {

    public static void main(String[] args) {

        System.out.println("Inizio....");

        MotociclettaDAO motociclettaDaoInstance = new MotociclettaDAO();

        System.out.println("############### test per elimina per id ###########################");

        List<Motocicletta> attualmentePresentiSullaBaseDati = motociclettaDaoInstance
                .selectAll();
        System.out.println("LISTA PRIMA DI ELIMINARE");
        for (Motocicletta moto : attualmentePresentiSullaBaseDati) {
            System.out.println(moto);
        }

        //mi salvo un elemento da eliminare (per convenzione il primo)
        Motocicletta motoDaEliminare = motociclettaDaoInstance.selectAll().get(0);

        int result = motociclettaDaoInstance.delete(motoDaEliminare.getId());

        attualmentePresentiSullaBaseDati = motociclettaDaoInstance
                .selectAll();
        System.out.println("#################################################");
        System.out.println("LISTA DOPO ELIMINAZIONE");
        for (Motocicletta moto : attualmentePresentiSullaBaseDati) {
            System.out.println(moto);
        }
        System.out.println("#################################################");
        System.out.println(result);

        if (result == 1) {
            System.out.println("##### test per elimina per id RIUSCITO ################");
        }else{
                System.out.println("##### test per elimina per id FALLITO ################");
            }
    }

}
