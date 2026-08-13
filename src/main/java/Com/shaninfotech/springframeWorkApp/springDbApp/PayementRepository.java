package Com.shaninfotech.springframeWorkApp.springDbApp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

@Repository
public class PayementRepository {

	@PersistenceContext
	private EntityManager entityManager;

	// CREATE
	public void save(PaymentEntity txn) {
		entityManager.persist(txn);
	}

	// READ one
	public PaymentEntity findById(String txnId) {
		return entityManager.find(PaymentEntity.class, txnId);
	}

	// READ all
	public List<PaymentEntity> findAll() {
		return entityManager.createQuery("SELECT t FROM PaymentEntity t ORDER BY t.transactionId", PaymentEntity.class)
				.getResultList();
	}

	// READ all for one customer
	public List<PaymentEntity> findByCustomerId(String customerId) {
		return entityManager.createQuery(
				"SELECT t FROM PaymentEntity t " + "WHERE t.customerEntity.customerid = :cid ORDER BY t.transactionId",
				PaymentEntity.class).setParameter("cid", customerId).getResultList();
	}

	// UPDATE
	public PaymentEntity update(PaymentEntity txn) {
		return entityManager.merge(txn);
	}

	// DELETE
	public void deleteById(String txnId) {
		PaymentEntity txn = entityManager.find(PaymentEntity.class, txnId);
		if (txn != null) {
			entityManager.remove(txn);
		}

	}

	// count
	public long count() {
		return entityManager.createQuery("select count(t) from PaymentEntity t", Long.class).getSingleResult();

	}
}
