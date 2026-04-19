package hiber.OneToMany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import hiber.OneToMany.entity.airport;
import hiber.OneToMany.entity.passengers;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       passengers ps=new passengers("Amritha",23);
       passengers ps2=new passengers("farsana",24);
       List<passengers>li=new ArrayList<passengers>();
       li.add(ps);
       li.add(ps2);

       
       airport ai=new airport("TVM intl airport");
    
       
       Configuration con=new Configuration().configure("New.cfg.xml").addAnnotatedClass(passengers.class).addAnnotatedClass(airport.class);
       SessionFactory sf=con.buildSessionFactory();
       Session sess=sf.openSession();
       Transaction tr=sess.beginTransaction();
       
       ps.setAir(ai);
       ps2.setAir(ai);
       ai.setPs(li);
       sess.save(ps);
       sess.save(ps2);
       sess.save(ai);
       tr.commit();
       sess.close();
       sf.close();
       
    }
}
