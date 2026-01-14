package com.controlador.gestores;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.controlador.SessionFactoryController;
import com.modelo.Producto;

public class GestorProducto {
    SessionFactory sessionFactory = SessionFactoryController.getInstance().getSessionFactory();

    public void insertarProducto(String nombre, double precio, int stock) {
        try (Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();

            tx.begin();
            Producto producto = new Producto(nombre, precio, stock);

            s.persist(producto);

            tx.commit();
        } catch (Exception e) {
            System.out.println("Error a la hora del guardado del producto: " + e);
        }
    }

    public void borrarProducto(int id) {
        try (Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();

            tx.begin();
            Producto producto = s.find(Producto.class, id);
            s.remove(producto);

            tx.commit();
        } catch (Exception e) {
            System.out.println("Error a la hora del borrado del producto: " + e);
        }
    }

    public void modificarProducto(int id, String nombre, double precio, int stock) {
        try(Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();

            tx.begin();
            Producto producto = s.find(Producto.class, id);
            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setStock(stock);

            tx.commit();
        } catch (Exception e) {
            System.out.println("Error a la hora de modificar el producto: " + e);
        }
    }

    public Producto selectProducto(int id) {
        Producto producto = null;
        
        try(Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();
            tx.begin();
            producto = s.find(Producto.class, id);
            tx.commit();
        } catch (Exception e) {
            System.out.println("Error a la hora de seleccionar el pedido: " + e);
        }
        
        return producto;
    }

    public void selectTodosProductos() {
        try(Session s = sessionFactory.getCurrentSession()) {
            Transaction tx = s.getTransaction();
            tx.begin();
            List<Producto> productos = s.createQuery("FROM Producto", Producto.class).getResultList();
        
            for (Producto p : productos) {
                System.out.println(p);
            }
            
            tx.commit();
        } catch (Exception e) {
            System.out.println("Error a la hora de seleccionar los productos: " + e);
        }
    }
}
