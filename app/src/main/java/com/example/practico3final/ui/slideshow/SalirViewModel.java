package com.example.practico3final.ui.slideshow;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SalirViewModel extends ViewModel {

    // Evento para indicar que se debe mostrar el diálogo
    private final MutableLiveData<Evento> _evento = new MutableLiveData<>();
    public LiveData<Evento> evento = _evento;

    // Clase que representa un evento (patrón SingleLiveEvent simple)
    public static class Evento {
        public final String titulo;
        public final String mensaje;

        public Evento(String titulo, String mensaje) {
            this.titulo = titulo;
            this.mensaje = mensaje;
        }
    }

    // Metodo que dispara el evento de salir
    public void solicitarSalir() {
        _evento.setValue(new Evento("Salir", "¿Deseas cerrar la aplicación?"));
    }
}