package app.DAO;

import app.entities.Student;
import app.exceptions.StudentDAOException;
import app.interfaces.GenericDAO;
import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;

import java.util.Objects;

public class StudentDAO implements GenericDAO<Student,  Long> {
    private EntityManagerFactory emf;

    public StudentDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public void save(final Student student) {
        Objects.requireNonNull(student, "Student cannot be null");
        try (EntityManager em = this.emf.createEntityManager()) {
            EntityTransaction transaction = em.getTransaction();
            try {
                transaction.begin();
                em.persist(student);
                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                throw new StudentDAOException("Cannot save student %s".formatted(student), e);
            }
        }
    }

    @Override
    public Student findById(Long id) {
        try(EntityManager em = emf.createEntityManager()) {
            return em.find(Student.class, id);
        }
    }

    @Override
    public Student findByEmail(String email) {
        try(EntityManager em = emf.createEntityManager()) {
            return em.createQuery("FROM Student s WHERE s.email =: email", Student.class)
                    .setParameter("email", Objects.requireNonNull(email))
                    .getSingleResult();
        } catch(NoResultException e) {
            return null;
        }
    }

    @Override
    public List<Student> findAll() {
        try(EntityManager em = emf.createEntityManager()) {
            return em.createQuery("FROM Student", Student.class)
                    .getResultList();
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (EntityManager em = this.emf.createEntityManager()) {
            EntityTransaction transaction = em.getTransaction();
            try {
                transaction.begin();
                Student student = em.find(Student.class, id);
                if (student == null) {
                    return false;
                }
                em.remove(student);
                transaction.commit();
                return true;
            } catch (Exception e) {
                transaction.rollback();
                throw new StudentDAOException("Cannot delete student %s".formatted(id), e);
            }
        }
    }

    public Student update(Student student) {
        Objects.requireNonNull(student, "Student cannot be null");
        try (EntityManager em = this.emf.createEntityManager()) {
            EntityTransaction transaction = em.getTransaction();
            try {
                transaction.begin();
                Student updatedStudent = em.merge(student);
                transaction.commit();
                return updatedStudent;
            } catch (Exception e) {
                transaction.rollback();
                throw new StudentDAOException("Cannot update student %s".formatted(student), e);
            }
        }
    }


    public Student findByIdWithHomeworks(Long id) {
        try(EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                            "SELECT s FROM Student s LEFT JOIN FETCH s.homeworks WHERE s.id = :id", Student.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
