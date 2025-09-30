package com.example.practico3final.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.practico3final.databinding.FragmentListarBinding;

import java.util.ArrayList;

public class ListarFragment extends Fragment {
    //Acceder a la vistas
    private FragmentListarBinding binding;
    //Conecta la lista de productos con el RecyclerView
    private ProductoAdapter adapter;
    //Manejador de datos y Logica
    private ListarViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentListarBinding.inflate(inflater, container, false);

        // Se inicializa con lista vacia
        adapter = new ProductoAdapter(new ArrayList<>(), getContext(), getLayoutInflater());
        // Configurar el RecyclerView
        binding.rvLista.setLayoutManager(new GridLayoutManager(getContext(), 2));
        // Asocia el adapter al RecyclerView
        binding.rvLista.setAdapter(adapter);

        // Obtenemos el ViewModel compartido
        viewModel = new ViewModelProvider(requireActivity()).get(ListarViewModel.class);
        viewModel.cargarLista();

        // Se observa el liveData de la lista de productos
        viewModel.getLista().observe(getViewLifecycleOwner(), productos -> {
            adapter.actualizarLista(productos);
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}