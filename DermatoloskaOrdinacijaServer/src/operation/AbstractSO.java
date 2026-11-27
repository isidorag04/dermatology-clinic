/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operation;

import database.DBBroker;

public abstract class AbstractSO {

    protected DBBroker dbBroker;

    public AbstractSO() throws Exception {
        dbBroker = new DBBroker();
    }

    public final void execute(Object object) throws Exception {
        try {
            preconditions(object);
            executeOperation(object);
            dbBroker.commit();
        } catch (Exception ex) {
            dbBroker.rollback();
            throw ex;
        }
    }

    protected abstract void preconditions(Object object) throws Exception;

    protected abstract void executeOperation(Object object) throws Exception;
}
