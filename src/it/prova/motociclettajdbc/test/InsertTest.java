package it.prova.motociclettajdbc.test;

import it.prova.motociclettajdbc.dao.MotociclettaDAO;
import it.prova.motociclettajdbc.model.Motocicletta;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class InsertTest {

    static void main(String[] args) {

        System.out.println("Inizio....");

        MotociclettaDAO motociclettaDaoInstance = new MotociclettaDAO();

        Calendar cal = Calendar.getInstance();
        cal.set(2020, Calendar.JANUARY, 01);
        Date d1 = cal.getTime();

        System.out.println("############### test per l'insert di un dato ###########################");

        Motocicletta motoDaAggiungere = new Motocicletta(
                "Kawasaki",
                "CA9090O",
                125,
                d1
        );

        List<Motocicletta> attualmentePresentiSullaBaseDati = motociclettaDaoInstance
                .selectAll();
        System.out.println("LISTA PRIMA DI AGGIUNGERE");
        for (Motocicletta moto : attualmentePresentiSullaBaseDati) {
            System.out.println(moto);
        }

        int result = motociclettaDaoInstance.insert(motoDaAggiungere);

        System.out.println("#################################################################");
        attualmentePresentiSullaBaseDati = motociclettaDaoInstance
                .selectAll();
        System.out.println("LISTA DOPO L'AGGIUNTA");
        for (Motocicletta moto : attualmentePresentiSullaBaseDati) {
            System.out.println(moto);
        }
        if (result == 1) {
            System.out.println("##### test per insert RIUSCITO ################");
        } else {
            System.out.println("##### test per insert FALLITO ################");
        }
    }
}
