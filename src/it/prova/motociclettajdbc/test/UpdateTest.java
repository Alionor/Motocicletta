package it.prova.motociclettajdbc.test;

import it.prova.motociclettajdbc.dao.MotociclettaDAO;
import it.prova.motociclettajdbc.model.Motocicletta;

import java.util.Calendar;
import java.util.Date;

public class UpdateTest {

    public static void main(String[] args) {

        System.out.println("Inizio....");

        MotociclettaDAO motociclettaDaoInstance = new MotociclettaDAO();

        Calendar cal = Calendar.getInstance();
        cal.set(2020, Calendar.JANUARY, 01);
        Date d1 = cal.getTime();

        System.out.println("############### test per l'update di un dato ###########################");

        //mi salvo un elemento da modificare (per convenzione il primo)
        Motocicletta motoDaModificare = motociclettaDaoInstance.findById(1L);
        Motocicletta motoPerSostituire = new Motocicletta(
                motoDaModificare.getId(),
                "Kawasaki",
                "CA9090O",
                motoDaModificare.getCilindrata(),
                d1
        );

        int result = motociclettaDaoInstance.update(motoPerSostituire);

        System.out.println("motoDaModificare: " + motoDaModificare);
        System.out.println("motoPerSostituire: " + motoPerSostituire);
        System.out.println("motoModificata: " + motociclettaDaoInstance.findById(motoDaModificare.getId()));

        if (result == 1) {
            System.out.println("##### test per update RIUSCITO ################");
        }else{
            System.out.println("##### test per update FALLITO ################");
        }

    }

}
