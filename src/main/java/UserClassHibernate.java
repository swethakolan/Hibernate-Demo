import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UserClassHibernate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //we use this annotation
    // because to generate id's automatically
    // no need of entering manually in the main class
    //UserClassHibernate user=new UserClassHibernate
    // (1L(we are giving value) but if we use annotation no need of giving value,"alice");
    private long id;
    private String name;


    public UserClassHibernate(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public UserClassHibernate(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
