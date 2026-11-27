package com.isengard.cronicas_dinamicas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

// Fragmento que muestra la ficha de un heroe del Consejo.
// Tiene que tener constructor vacio: Android lo recrea el solo (por ejemplo al girar
// la pantalla) y por eso los datos van en el Bundle de arguments, no en el constructor.
class FragmentoHeroe : Fragment() {

    // Datos que se leen de los argumentos
    private var heroe: String = ""
    private var linaje: String = ""
    private var mensaje: String = ""

    // Aqui solo se recuperan los argumentos, todavia no hay vistas
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Si algun argumento falta se usa el texto por defecto (?:)
        heroe = arguments?.getString(ARG_HEROE)?.trim() ?: getString(R.string.heroe_desconocido)
        linaje = arguments?.getString(ARG_LINAJE)?.trim() ?: getString(R.string.linaje_desconocido)
        mensaje = arguments?.getString(ARG_MENSAJE)?.trim() ?: getString(R.string.mensaje_vacio)
    }

    // Aqui solo se infla el XML y se devuelve la vista
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.activity_fragmento_heroes, container, false)
    }

    // La vista ya existe: ahora si se pueden buscar los TextView y ponerles el texto
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvHeroe).text = heroe
        view.findViewById<TextView>(R.id.tvLinaje).text = linaje
        view.findViewById<TextView>(R.id.tvMensaje).text = mensaje
    }

    companion object {
        // Claves del Bundle (privadas para no usarlas mal desde fuera)
        private const val ARG_HEROE = "arg_heroe"
        private const val ARG_LINAJE = "arg_linaje"
        private const val ARG_MENSAJE = "arg_mensaje"

        // Forma de crear el fragmento: mete los datos en el Bundle y lo asigna a arguments
        fun newInstance(heroe: String, linaje: String, mensaje: String): FragmentoHeroe {
            return FragmentoHeroe().apply {
                arguments = Bundle().apply {
                    putString(ARG_HEROE, heroe)
                    putString(ARG_LINAJE, linaje)
                    putString(ARG_MENSAJE, mensaje)
                }
            }
        }
    }
}