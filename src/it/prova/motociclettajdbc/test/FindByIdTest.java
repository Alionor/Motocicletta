package it.prova.motociclettajdbc.test;

import it.prova.motociclettajdbc.dao.MotociclettaDAO;
import it.prova.motociclettajdbc.model.Motocicletta;

public class FindByIdTest {
    public static void main(String[] args) {

        System.out.println("Inizio....");

        MotociclettaDAO motociclettaDaoInstance = new MotociclettaDAO();

        System.out.println("############### test per ricerca per id ###########################");

        //mi salvo un elemento da trovare (per convenzione il primo)
       Motocicletta motoDaTrovare = motociclettaDaoInstance.selectAll().get(0);

       Motocicletta motoTrovata = motociclettaDaoInstance.findById(motoDaTrovare.getId());

        System.out.println("modoDaTrovare: " + motoDaTrovare);
        System.out.println("motoTrovata: " + motoTrovata);

       if (motoTrovata.getId() == motoDaTrovare.getId())
           System.out.println("##### test per ricerca per id RIUSCITO ################");



    }
}
