package it.prova.motociclettajdbc.test;

import java.util.List;

import it.prova.motociclettajdbc.dao.MotociclettaDAO;
import it.prova.motociclettajdbc.model.Motocicletta;

public class FindAllTest {

    public static void main(String[] args) {

        System.out.println("Inizio....");

        MotociclettaDAO motociclettaDaoInstance = new MotociclettaDAO();
        int quantiSonoAttualmentePresenti = -1;

        System.out.println("############### test per verifica esistenza dati ###########################");
        List<Motocicletta> attualmentePresentiSullaBaseDati = motociclettaDaoInstance
                .selectAll();
        quantiSonoAttualmentePresenti = attualmentePresentiSullaBaseDati.size();
        System.out.println("Ci sono " + quantiSonoAttualmentePresenti + " record");
        for (Motocicletta moto : attualmentePresentiSullaBaseDati) {
            System.out.println(moto);
        }
        System.out.println(
                "####################### test per verifica esistenza dati: FINE     ##################################");
        System.out.println("#####################################################################");

    }

}
