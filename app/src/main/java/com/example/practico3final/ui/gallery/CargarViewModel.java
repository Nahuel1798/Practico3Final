package com.example.practico3final.ui.gallery;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.practico3final.modelo.Producto;
import com.example.practico3final.ui.home.ListarViewModel;

public class CargarViewModel extends ViewModel {

    private MutableLiveData<String> mMensaje;
    private ListarViewModel listarViewModel;

    // Asociamos el ListarViewModel compartido
    public void setListarViewModel(ListarViewModel listarViewModel) {
        this.listarViewModel = listarViewModel;
    }

    // LiveData para mostrar mensajes en la UI
    public LiveData<String> getMensaje() {
        if (mMensaje == null) {
            mMensaje = new MutableLiveData<>();
        }
        return mMensaje;
    }

    // Valida y agrega un producto
    public void guardarProducto(String codigo, String descripcion, String precioStr) {
        if (codigo.isEmpty() || descripcion.isEmpty() || precioStr.isEmpty()) {
            mMensaje.setValue("Error: Complete todos los campos");
            return;
        }

        float precio;
        try {
            precio = Float.parseFloat(precioStr);
        } catch (NumberFormatException e) {
            mMensaje.setValue("Error: Precio inválido");
            return;
        }

        // Revisar si ya existe en la lista
        boolean existe = false;
        if (listarViewModel.getLista().getValue() != null) {
            for (Producto p : listarViewModel.getLista().getValue()) {
                if (p.getCodigo().equalsIgnoreCase(codigo)) {
                    existe = true;
                    break;
                }
            }
        }

        if (existe) {
            mMensaje.setValue("Error: Producto repetido");
            return;
        }

        // Agregar producto
        Producto producto = new Producto(codigo, descripcion, precio);
        listarViewModel.agregarProducto(producto);
        mMensaje.setValue("Producto cargado correctamente");
    }
}