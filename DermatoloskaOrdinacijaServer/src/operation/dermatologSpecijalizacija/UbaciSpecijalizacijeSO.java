/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operation.dermatologSpecijalizacija;

import java.time.LocalDate;
import model.Dermatolog;
import model.DermatologSpecijalizacija;
import operation.AbstractSO;

/**
 *
 * @author igpia
 */
public class UbaciSpecijalizacijeSO extends AbstractSO {

    public UbaciSpecijalizacijeSO() throws Exception {
        super();
    }

    @Override
    protected void preconditions(Object object) throws Exception {

        if (!(object instanceof Dermatolog)) {
            throw new Exception("Objekat mora biti dermatolog.");
        }

        Dermatolog dermatolog = (Dermatolog) object;

        if (dermatolog.getIdDermatolog() <= 0) {
            throw new Exception(
                    "ID dermatologa mora biti veći od 0."
            );
        }

        if (dermatolog.getSpecijalizacije() == null
                || dermatolog.getSpecijalizacije().isEmpty()) {

            throw new Exception(
                    "Mora biti unesena najmanje jedna specijalizacija."
            );
        }

        for (DermatologSpecijalizacija ds
                : dermatolog.getSpecijalizacije()) {

            if (ds.getSpecijalizacija() == null
                    || ds.getSpecijalizacija()
                            .getIdSpecijalizacija() <= 0) {

                throw new Exception(
                        "Specijalizacija nije ispravna."
                );
            }

            if (ds.getDatumSticanja() == null) {
                throw new Exception(
                        "Datum sticanja je obavezan."
                );
            }

            if (!ds.getDatumSticanja()
                    .isBefore(LocalDate.now())) {

                throw new Exception(
                        "Datum sticanja mora biti prije trenutnog datuma."
                );
            }
        }
    }

    @Override
    protected void executeOperation(Object object)
            throws Exception {

        Dermatolog dermatolog = (Dermatolog) object;

        for (DermatologSpecijalizacija ds
                : dermatolog.getSpecijalizacije()) {

            ds.setDermatolog(dermatolog);

            dbBroker.add(ds);
        }
    }
}
