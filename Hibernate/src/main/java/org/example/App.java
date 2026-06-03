package org.example;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import org.hibernate.query.NativeQuery;
import org.hibernate.transform.AliasToEntityMapResultTransformer;

import javax.xml.stream.events.StartDocument;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Random;


public class App {
   public static void main(String[] args) {
////       AlineName alineName = new AlineName();
////       alineName.setFname("Rohith");
////       alineName.setLname("E");
////       alineName.setMname(" ");
////
////       Alien a = new Alien();
////       a.setAid(1);
////
////       a.setAname(alineName);
////
////       a.setColour("blue");
//
////       mapping relation concepts
//
//       Laptop laptop = new Laptop();
//       laptop.setLid(103);
//       laptop.setLname( nexus");
//
//
//       Student student = new Student();
//       student.setMark(24);
//       student.setRollno(1);
//       student.setName("rohith");
////       student.setLaptop(laptop); this is for one to one relationship
//       student.getLaptops().add(laptop); //this is for one to many relationship
//       laptop.getStudent().add(student);


//       Configuration con = new Configuration().configure().addAnnotatedClass(Laptop.class).addAnnotatedClass(Alien.class);

//       StandardServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();

//       SessionFactory sf = con.buildSessionFactory(reg);

//       SessionFactory sf = con.buildSessionFactory();
//
//       Session session = sf.openSession();
//       Transaction tx = session.beginTransaction();

//       Alien alien = session.get(Alien.class, 1);
//       System.out.println(alien.toString());
//
//       System.out.println(alien.getAname());

//       it is in fetch type EAGER ok change if you needed

//       Collection<Laptop> laps =  alien.getLaps();
//
//       for(Laptop lap : laps) {
//           System.out.println(lap.toString());
//       }

//
//       session.persist(laptop);
//       session.persist(student);

//       session.persist(a);

//       a = (Alien) session.get(Alien.class, 1);  it is used to fetch the data from the data base


//       tx.commit();
//       session.close();

//       System.out.println(a);


////=========================================================================================================================================================================
////                    it is for level = 2 caching
//       Alien a = new Alien();
//       Configuration con = new Configuration().configure().addAnnotatedClass(Alien.class);
//       StandardServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
//
//       SessionFactory sf = con.buildSessionFactory(reg);
//
//       Session session = sf.openSession();
//       Transaction tx = session.beginTransaction();
//
//       a = (Alien) session.get(Alien.class, 1);
//       System.out.println(a.toString());
////
////       a = (Alien) session.get(Alien.class, 1);
////       System.out.println(a.toString());
//
//       tx.commit();
//       session.close();
//       Session session1 = sf.openSession();
//       Transaction tx1 = session1.beginTransaction();
//
//       a = (Alien) session1.get(Alien.class, 1);
//       System.out.println(a.toString());
//
//
//       tx1.commit();
//       session1.close();

//       output
          /*
Hibernate: select a1_0.aid,a1_0.fname,a1_0.lname,a1_0.mname,a1_0.colour from Alien a1_0 where a1_0.aid=?
Alien{aid=1, aname='AlineName{fname='Rohith', lname='E', mname=''}', colour='Blue'}
Alien{aid=1, aname='AlineName{fname='Rohith', lname='E', mname=''}', colour='Blue'}
           */

//          //=========================================================================================================================================================================
////          it is for level = 2 caching with query
//
//          Alien a = new Alien();
//          Configuration con = new Configuration().configure().addAnnotatedClass(Alien.class);
//          StandardServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
//
//          SessionFactory sf = con.buildSessionFactory(reg);
//
//          Session session = sf.openSession();
//          Transaction tx = session.beginTransaction();
//
//          Query q1 = session.createQuery("from Alien where  aid=1");
//
//          q1.setCacheable(true);
//
//          a = (Alien) q1.uniqueResult() ;
//
//          System.out.println(a.toString());
////
////       a = (Alien) session.get(Alien.class, 1);
////       System.out.println(a.toString());
//
//          tx.commit();
//          session.close();
//          Session session1 = sf.openSession();
//          Transaction tx1 = session1.beginTransaction();
//
//
//          Query q2 = session1.createQuery("from Alien where  aid=1");
//
//          q2.setCacheable(true);
//
//          a = (Alien) q2.uniqueResult() ;
//          System.out.println(a.toString());
//
////          a = (Alien) session1.get(Alien.class, 1);
////          System.out.println(a.toString());
//
//
//          tx1.commit();
//          session1.close();
////
////          output
//
//          /*
//Hibernate: select a1_0.aid,a1_0.fname,a1_0.lname,a1_0.mname,a1_0.colour from Alien a1_0 where a1_0.aid=1
//Alien{aid=1, aname='AlineName{fname='Rohith', lname='E', mname=''}', colour='Blue'}
//Hibernate: select a1_0.aid,a1_0.fname,a1_0.lname,a1_0.mname,a1_0.colour from Alien a1_0 where a1_0.aid=1
//Alien{aid=1, aname='AlineName{fname='Rohith', lname='E', mname=''}', colour='Blue'}
//           */
//=========================================================================================================================================================================

////          hibernate query language (HQL)
//
//          Configuration con = new Configuration().configure().addAnnotatedClass(user.class);
//          StandardServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
//
//          SessionFactory sf = con.buildSessionFactory(reg);
//
//          Session session = sf.openSession();
//          Transaction tx = session.beginTransaction();
////          Random rand = new Random();
//
////          for(int i=1;i<=50;i++) {
////
////                 user u = new user();
////                 u.setRollno(i);
////                 u.setUsername("username"+i);
////                 u.setMark(rand.nextInt(100));
////                 session.persist(u);
////          }
//
////          Query q = session.createQuery("from user");
////          List<user> users = q.list();
////          for(user i:users){
////                 System.out.println(i.toString());
////          }
//
//       /*
//       THIS IS WRONG AND THIS IS FOR REFERNCE TO DONOT MAKE FURTHER MISTAKES
//              Query q1 = session.createQuery("from user where rollno=23");
//
//       Student st = (Student) q1.uniqueResult();
//       System.out.println(st.toString());
//       Hibernate: select u1_0.rollno,u1_0.mark,u1_0.username from user u1_0 where u1_0.rollno=23
//Exception in thread "main" java.lang.ClassCastException: class org.example.user cannot be cast to class org.example.Student (org.example.user and org.example.Student are in unnamed module of loader 'app')
//	at org.example.App.main(App.java:202)
//        */
///*
//
//       THIS IS FOR FETCHING AN ONE ROW
//       Query q2 = session.createQuery("select u.rollno, u.username, u.mark from user u where rollno=23");
//
//       Object[] st = (Object[]) q2.uniqueResult();
//       for(Object obj:st){
//           System.out.println(obj);
//       }
//*/
////
////       Query q3 = session.createQuery("select u.rollno, u.username, u.mark from user u");
////
////       List<Object[]> st = (List<Object[]>) q3.list();
//////     METHOD 1
////
//////       for(Object[] obj:st){
//////           System.out.println(obj[0] + " "  + obj[1] + " " + obj[2]);
//////       }
//////     METHOD 2
////       for(Object[] obj:st){
////           System.out.println(Arrays.toString(obj));;
////       }
//
////       Query q4  = session.createQuery("select sum(u.mark) from user u ");
////       Long marks = (Long) q4.uniqueResult();
////       System.out.println(marks);
////       int mk = 90;
////
////       Query q5  = session.createQuery("select sum(u.mark) from user u where u.mark> : mk ");
////       q5.setParameter("mk", mk);
////       Long marks = (Long) q5.uniqueResult();
////       System.out.println(marks);
//
//
//               tx.commit();
//          session.close();

//=========================================================================================================================================================================

//       Configuration con = new Configuration().configure().addAnnotatedClass(user.class);
//       StandardServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
//
//       SessionFactory sf = con.buildSessionFactory(reg);
//
//       Session session = sf.openSession();
//       Transaction tx = session.beginTransaction();
//
////       NativeQuery sq = session.createNativeQuery("select * from user");
////       sq.addEntity(user.class);
////       List list = sq.list();
////       for (Object u:list){
////           System.out.println(u);
////       }
//
//       List<Object[]>sq1  = session.createNativeQuery("select username,mark from user").getResultList();
//       for (Object[] a : sq1) {
//           System.out.println(Arrays.toString(a));
//       }
//
//
//       tx.commit();
//       session.close();

       /*
       output
Hibernate: select * from user
user{rollno=1, username='username1', mark=35}
user{rollno=2, username='username2', mark=98}
user{rollno=3, username='username3', mark=93}
user{rollno=4, username='username4', mark=64}
user{rollno=5, username='username5', mark=56}
user{rollno=6, username='username6', mark=64}
user{rollno=7, username='username7', mark=26}
user{rollno=8, username='username8', mark=19}
user{rollno=9, username='username9', mark=27}
user{rollno=10, username='username10', mark=51}
user{rollno=11, username='username11', mark=46}
user{rollno=12, username='username12', mark=65}
user{rollno=13, username='username13', mark=99}
user{rollno=14, username='username14', mark=12}
user{rollno=15, username='username15', mark=14}
user{rollno=16, username='username16', mark=60}
user{rollno=17, username='username17', mark=25}
user{rollno=18, username='username18', mark=80}
user{rollno=19, username='username19', mark=15}
user{rollno=20, username='username20', mark=75}
user{rollno=21, username='username21', mark=62}
user{rollno=22, username='username22', mark=32}
user{rollno=23, username='username23', mark=59}
user{rollno=24, username='username24', mark=7}
user{rollno=25, username='username25', mark=37}
user{rollno=26, username='username26', mark=26}
user{rollno=27, username='username27', mark=27}
user{rollno=28, username='username28', mark=99}
user{rollno=29, username='username29', mark=58}
user{rollno=30, username='username30', mark=26}
user{rollno=31, username='username31', mark=26}
user{rollno=32, username='username32', mark=64}
user{rollno=33, username='username33', mark=19}
user{rollno=34, username='username34', mark=87}
user{rollno=35, username='username35', mark=29}
user{rollno=36, username='username36', mark=39}
user{rollno=37, username='username37', mark=54}
user{rollno=38, username='username38', mark=1}
user{rollno=39, username='username39', mark=7}
user{rollno=40, username='username40', mark=77}
user{rollno=41, username='username41', mark=37}
user{rollno=42, username='username42', mark=51}
user{rollno=43, username='username43', mark=69}
user{rollno=44, username='username44', mark=42}
user{rollno=45, username='username45', mark=26}
user{rollno=46, username='username46', mark=45}
user{rollno=47, username='username47', mark=66}
user{rollno=48, username='username48', mark=29}
user{rollno=49, username='username49', mark=5}
user{rollno=50, username='username50', mark=86}
        */

//=========================================================================================================================================================================


//       Configuration con = new Configuration().configure().addAnnotatedClass(user.class);
////       StandardServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
//////
//////       SessionFactory sf = con.buildSessionFactory(reg);
//////
//////       Session session = sf.openSession();
//////       Transaction tx = session.beginTransaction();
//////
//////       user u = new user();
//////       u.setRollno(54);
//////       u.setMark(100);
//////       u.setUsername("admin1");
//////       session.persist(u);
//////       u.setUsername("admin2");
//////
//////       session.remove(u);
//////
//////       tx.commit();
//////       session.detach(u);
//////       u.setUsername("admin3");
//////
//////       session.close();





//=========================================================================================================================================================================
//
//       // GET VS LOAD
//
//       Configuration con = new Configuration().configure().addAnnotatedClass(user.class);
//       StandardServiceRegistry reg = new StandardServiceRegistryBuilder().applySettings(con.getProperties()).build();
//
//       SessionFactory sf = con.buildSessionFactory(reg);
//
//       Session session = sf.openSession();
//       Transaction tx = session.beginTransaction();
////
//////       user u = session.get(user.class, 1);
//////       System.out.println(u);
////       /*
////       Hibernate: select u1_0.rollno,u1_0.mark,u1_0.username from user u1_0 where u1_0.rollno=?
////user{rollno=1, username='username1', mark=35}
////
////        */
////       user u = session.load(user.class, 1);
////       System.out.println(u);
////       /*
////       Hibernate: select u1_0.rollno,u1_0.mark,u1_0.username from user u1_0 where u1_0.rollno=?
////user{rollno=1, username='username1', mark=35}
////
////        */
//
//
////        GET
////       user u1 = session.get(user.class, 1);
//       /*
//            IT WILL FIND THE QUERY EVEN WE NOT NEED TO PRINT THAT DATA GET SHOULD EVERY TIME HIT THE DATABASE
//       Hibernate: select u1_0.rollno,u1_0.mark,u1_0.username from user u1_0 where u1_0.rollno=?
//        */
////       LOAD
//
//       user u1 = session.load(user.class, 1);
//
//       /*
//            IT DOES NOT FIND THE QUERY AND THE LOAD IS BETTER THAN GET AND THE LOAD FIND THE THE QUERY IS ONLY WHEN WE NEED TO PRINT THE DATA
//            FROM THE DATABASE
//        */
//
//
//
//       session.close();

//=========================================================================================================================================================================

//       IT IS FULLY JPA = JAVA PERSISTENCE API
//       EntityManagerFactory,EntityManager it is an INTERFACE

//       NOTE IMPORTANT THIS ENTITY MANAGER IS ONLY FOR THE user.class FILE ONLY BECAUSE SEE THE META-INF FOLDER IN THAT SEE THE persistence.xml file
//       IN THAT I HAVE DECLARED  THIS OK NOW UNDERSTAND THAT THE ENTITY MANAGER DONOT CHECK ALL ENTITY IN YOU FILE
       /*
            <class>org.example.user</class>

        <exclude-unlisted-classes>true</exclude-unlisted-classes>
        */

            EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
            EntityManager em = emf.createEntityManager();
//           IT IS FOR FETCHING THE DATA
//            user u = em.find(user.class, 1);
//            System.out.println(u);
              user u = new  user();
              u.setUsername("rohith");
              u.setMark(99);

              em.getTransaction().begin();

              em.persist(u);

              em.getTransaction().commit();

   }


}
