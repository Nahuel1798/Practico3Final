package com.example.practico3final.ui.home;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.practico3final.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class ListarViewModel extends AndroidViewModel {
    // Contenedor que notifica cuando la lista cambia
    private MutableLiveData<List<Producto>> mListaMutable;

    public ListarViewModel(@NonNull Application application) {
        super(application);
        cargarLista(); // Inicializamos la lista al crear el ViewModel
    }

    // Retorna el LiveData de la lista de productos
    public LiveData<List<Producto>> getLista() {
        if (mListaMutable == null) {
            mListaMutable = new MutableLiveData<>();
            mListaMutable.setValue(new ArrayList<>()); // Inicializamos lista vacía
        }
        return mListaMutable;
    }

    // Inicializa la lista, se puede usar para cargar productos por defecto
    public void cargarLista() {
        if (mListaMutable == null) {
            mListaMutable = new MutableLiveData<>();
        }
        if (mListaMutable.getValue() == null) {
            mListaMutable.setValue(new ArrayList<>()); // Lista vacía inicial
        }
    }

    // Agrega un producto y notifica al LiveData para actualizar la UI
    public void agregarProducto(Producto producto) {
        List<Producto> lista = mListaMutable.getValue();
        if (lista == null) {
            lista = new ArrayList<>();
        }
        lista.add(producto);
        // Ordenar alfabéticamente por descripción
        lista.sort((p1, p2) -> p1.getDescripcion().compareToIgnoreCase(p2.getDescripcion()));
        mListaMutable.setValue(lista); // Notificar al RecyclerView
    }
}