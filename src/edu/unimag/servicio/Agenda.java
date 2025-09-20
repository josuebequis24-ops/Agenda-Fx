package edu.unimag.servicio;

import edu.unimag.modelo.Contacto;
import java.util.LinkedList;

public class Agenda {

    private LinkedList<Contacto> listaContatos;
    private final LinkedList<LinkedList<Contacto>> listaDesHacer;
    private final LinkedList<LinkedList<Contacto>> listaReHacer;
    private final LinkedList<String> listaDesHacerQue;
    private final LinkedList<String> listaReHacerQue;

    public Agenda() {
        listaContatos = new LinkedList<>();
        listaDesHacer = new LinkedList<>();
        listaReHacer = new LinkedList<>();
        listaDesHacerQue = new LinkedList<>();
        listaReHacerQue = new LinkedList<>();
    }

    public LinkedList<Contacto> getListaContatos() {
        return listaContatos;
    }

    public LinkedList<String> getListaDesHacerQue() {
        return listaDesHacerQue;
    }

    public LinkedList<String> getListaReHacerQue() {
        return listaReHacerQue;
    }

    public void guardarEstado(String accion) {
        listaDesHacer.addLast(new LinkedList<>(listaContatos));
        listaDesHacerQue.addLast(accion);
    }

    public void agregarContacto(Contacto objContacto) {
        guardarEstado("Agregado: " + objContacto.toString());
        listaContatos.add(objContacto);
    }

    public boolean eliminarContacto(Contacto objContacto) {
        boolean borrado;
        guardarEstado("Eliminado: " + objContacto.toString());
        borrado = listaContatos.removeIf(conta -> conta.getCodContacto() == objContacto.getCodContacto());
        return borrado;
    }

    public Contacto buscarContacto(int CodContacto) {
        for (Contacto objConta : listaContatos) {
            if (CodContacto == objConta.getCodContacto()) {
                return objConta;
            }

        }
        return null;
    }

    public void desHacer() {
        if (!listaDesHacer.isEmpty()) {
            listaReHacer.addLast(new LinkedList<>(listaContatos));
            if (!listaDesHacerQue.isEmpty()) {
                listaReHacerQue.addLast(listaDesHacerQue.removeLast());
            }
            listaContatos = listaDesHacer.removeLast();
        }
    }

    public void reHacer() {
        if (!listaReHacer.isEmpty()) {
            listaDesHacer.addLast(new LinkedList<>(listaContatos));
            if (!listaReHacerQue.isEmpty()) {
                listaDesHacerQue.addLast(listaReHacerQue.removeLast());
            }
            listaContatos = listaReHacer.removeLast();
        }
    }
}
