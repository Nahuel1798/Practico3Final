package com.example.practico3final.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.practico3final.databinding.FragmentCargarBinding;
import com.example.practico3final.ui.home.ListarViewModel;

public class CargarFragment extends Fragment {

    private FragmentCargarBinding binding;
    private CargarViewModel mv;
    private ListarViewModel listarViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCargarBinding.inflate(inflater, container, false);

        //  ViewModel propio para mensajes
        mv = new ViewModelProvider(this).get(CargarViewModel.class);

        //  ViewModel compartido para la lista
        listarViewModel = new ViewModelProvider(requireActivity()).get(ListarViewModel.class);
        mv.setListarViewModel(listarViewModel);

        //  Observamos mensajes
        mv.getMensaje().observe(getViewLifecycleOwner(), mensaje -> {
            if (mensaje != null && !mensaje.isEmpty()) {
                Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btAceptar.setOnClickListener(v -> {
            String codigo = binding.etCodigo.getText().toString();
            String descripcion = binding.etDescripcion.getText().toString();
            String precio = binding.etPrecio.getText().toString();

            mv.guardarProducto(codigo, descripcion, precio);

            // Limpiar campos
            binding.etCodigo.setText("");
            binding.etDescripcion.setText("");
            binding.etPrecio.setText("");
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}