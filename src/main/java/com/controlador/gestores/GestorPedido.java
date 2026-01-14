package com.controlador.gestores;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.controlador.SessionFactoryController;
import com.modelo.Pedido;
import com.modelo.Producto;

public class GestorPedido {
    SessionFactory sessionFactory = SessionFactoryController.getInstance().getSessionFactory();

    public void insertarPedido(String fecha, double total, List<Producto> productos) {
        try (Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();
            tx.begin();
            Pedido pedido = new Pedido(fecha, total, productos);

            s.persist(pedido);
            tx.commit();

            System.out.println("¡Pedido añadido!");
        } catch (Exception e) {
            System.out.println("Error a la hora del guardado del pedido: " + e);
        }
    }

    public void borrarPedido(int id) {
        try (Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();
            tx.begin();

            Pedido pedido = s.find(Pedido.class, id);
            s.remove(pedido);

            tx.commit();

            System.out.println("¡Pedido borrado!");
        } catch (Exception e) {
            System.out.println("Error a la hora del borrado del pedido: " + e);
        }
    }

    public void modificarPedido(int id, String fecha, double total, List<Producto> productos) {
        try (Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();
            tx.begin();

            Pedido pedido = s.find(Pedido.class, id);
            pedido.setFecha(fecha);
            pedido.setTotal(total);
            pedido.setProductos(productos);
            
            tx.commit();

            System.out.println("¡Pedido modificado!");
        } catch (Exception e) {
            System.out.println("Error a la hora de modificar el pedido: " + e);
        }
    }

    public void selectPedido(int id) {
        try (Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();
            tx.begin();
            Pedido pedido = s.find(Pedido.class, id);

            if(pedido!=null) {
                System.out.println("¡Pedido encontrado!");
            } else {
                System.out.println("El pedido no existe.");
            }
            System.out.println(pedido);
            tx.commit();
        } catch (Exception e) {
            System.out.println("Error a la hora de seleccionar el pedido: " + e);
        }

    }

    public void selectTodosPedidos() {
         try (Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();
            tx.begin();
            List<Pedido> pedidos = s.createQuery("FROM Pedido", Pedido.class).getResultList();

            for (Pedido p : pedidos) {
                System.out.println(p);
            }
        
            tx.commit();

         } catch (Exception e) {
            System.out.println("Error a la hora de seleccionar los pedidos: " + e);
         }
    }
}
