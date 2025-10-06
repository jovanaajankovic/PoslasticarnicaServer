package so;

import java.sql.SQLException;

import db.DBBroker;
import rs.ac.bg.fon.poslasticarnica.AbstractDomainObject;

public abstract class AbstractSO {

	protected abstract void validate(AbstractDomainObject ado) throws Exception;

	protected abstract void execute(AbstractDomainObject ado) throws Exception;

	public void templateExecute(AbstractDomainObject ado) throws Exception {
		try {
			validate(ado);
			execute(ado);
			commit();
		} catch (Exception e) {
			rollback();
			throw e;
		}
	}

	public void commit() throws SQLException {
		DBBroker.getInstance().getConnection().commit();
	}

	public void rollback() throws SQLException {
		DBBroker.getInstance().getConnection().rollback();
	}

}
