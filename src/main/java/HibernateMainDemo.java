
import org.hibernate.Session;


public class HibernateMainDemo {
    public static void main(String[] args) {
       Session session=HibernateUtil.getSession();
       try
       {
           UserClassHibernate user=new UserClassHibernate("alice");
           session.beginTransaction();
           session.persist(user);
           session.getTransaction().commit();
           System.out.println("user saved:" +user.getName());

       } catch (Exception e) {
           e.printStackTrace();
       }
       finally {
           session.close();
       }
    }


}


