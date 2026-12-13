package com.example.versin12.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.versin12.R
import com.example.versin12.ui.adapters.AdapterCafeteria
import com.example.versin12.databinding.FragmentCafeteriasBinding
import com.example.versin12.ui.dialogs.DialogDeleteCafeteria
import com.example.versin12.ui.dialogs.DialogEditCafeteria
import com.example.versin12.ui.dialogs.DialogNewCafeteria
import com.example.versin12.models.Cafeteria
import com.example.versin12.data.Repository

class CafeteriasFragment : Fragment() {

    private lateinit var binding: FragmentCafeteriasBinding
    private lateinit var layoutManager: LinearLayoutManager
    private lateinit var adapterCafeteria: AdapterCafeteria
    private val listaCompleta: MutableList<Cafeteria> = Repository.listCafeterias.toMutableList()
    private val listCafeterias: MutableList<Cafeteria> = listaCompleta.toMutableList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCafeteriasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initComponent()
        initEvent()
    }

    private fun initComponent() {
        layoutManager = LinearLayoutManager(requireContext())
        binding.myRecyclerView.layoutManager = layoutManager

        adapterCafeteria = AdapterCafeteria(
            listCafeterias,
            deleteOnClick = { pos -> delCafeteria(pos) },
            updateOnClick = { pos -> updateCafeteria(pos) },
            detailOnClick = { pos -> verDetalleCafeteria(pos) }
        )
        binding.myRecyclerView.adapter = adapterCafeteria
    }

    private fun initEvent() {
        binding.btnAdd.setOnClickListener {
            val dialog = DialogNewCafeteria { nuevaCafeteria ->
                okOnNewCafeteria(nuevaCafeteria)
            }
            dialog.show(parentFragmentManager, "NuevaCafeteria")
        }
    }

    private fun verDetalleCafeteria(pos: Int) {
        val seleccionada = listCafeterias[pos]
        val bundle = Bundle().apply {
            putString("name", seleccionada.name)
            putString("city", seleccionada.city)
            putString("category", seleccionada.category)
            putString("phone", seleccionada.phone)
            putString("image", seleccionada.image)
        }
        findNavController().navigate(
            R.id.action_homeFragment_to_detalleCafeteriaFragment,
            bundle
        )
    }

    private fun okOnNewCafeteria(cafeteria: Cafeteria) {
        listaCompleta.add(cafeteria)
        listCafeterias.add(listCafeterias.size, cafeteria)
        adapterCafeteria.notifyItemInserted(listCafeterias.lastIndex)
        layoutManager.scrollToPositionWithOffset(listCafeterias.lastIndex, 20)
        showMSG("Añadida: ${cafeteria.name}")
    }

    private fun updateCafeteria(pos: Int) {
        val actual = listCafeterias[pos]
        val editDialog = DialogEditCafeteria(actual) { editada ->
            okOnEditCafeteria(editada, pos)
        }
        editDialog.show(parentFragmentManager, "EditarCafeteria")
    }

    private fun okOnEditCafeteria(editada: Cafeteria, pos: Int) {
        val original = listCafeterias[pos]
        val indexGeneral = listaCompleta.indexOf(original)
        if (indexGeneral != -1) {
            listaCompleta[indexGeneral] = editada
        }
        listCafeterias[pos] = editada
        adapterCafeteria.notifyItemChanged(pos)
        layoutManager.scrollToPositionWithOffset(pos, 20)
        showMSG("Actualizada: ${editada.name}")
    }

    private fun delCafeteria(pos: Int) {
        val seleccionada = listCafeterias[pos]
        val deleteDialog = DialogDeleteCafeteria(pos, seleccionada.name) { posicionBorrar ->
            okOnDeleteCafeteria(posicionBorrar)
        }
        deleteDialog.show(parentFragmentManager, "BorrarCafeteria")
    }

    private fun okOnDeleteCafeteria(pos: Int) {
        val eliminada = listCafeterias[pos]
        listaCompleta.remove(eliminada)
        listCafeterias.removeAt(pos)
        adapterCafeteria.notifyItemRemoved(pos)
        showMSG("Eliminada: ${eliminada.name}")
    }

    fun filtrarCategoria(categoria: String) {
        listCafeterias.clear()
        if (categoria == "Todas") {
            listCafeterias.addAll(listaCompleta)
        } else {
            listCafeterias.addAll(
                listaCompleta.filter { it.category.equals(categoria, ignoreCase = true) }
            )
        }
        adapterCafeteria.notifyDataSetChanged()
    }

    private fun showMSG(msg: String) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
    }
}