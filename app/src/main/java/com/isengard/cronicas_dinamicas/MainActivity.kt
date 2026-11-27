package com.isengard.cronicas_dinamicas

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Carga inicial: solo la primera vez que arranca la actividad.
        // Si se gira la pantalla savedInstanceState ya no es null y el FragmentManager
        // restaura el fragmento que habia, asi que no se duplica.
        // No lleva addToBackStack para que al dar a Atras no quede la pantalla vacia.
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.contenedorConsejo, fichaGandalf())
                .commit()
        }

        // 2. Cada boton cambia el fragmento y lo guarda en el historial
        findViewById<Button>(R.id.btnGandalf).setOnClickListener {
            cambiarFragmento(fichaGandalf())
        }
        findViewById<Button>(R.id.btnAragorn).setOnClickListener {
            cambiarFragmento(fichaAragorn())
        }
        findViewById<Button>(R.id.btnLegolas).setOnClickListener {
            cambiarFragmento(fichaLegolas())
        }
    }

    // Sustituye el fragmento actual por el nuevo y apunta la transaccion en la pila de retroceso
    private fun cambiarFragmento(nuevoFragmento: FragmentoHeroe) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedorConsejo, nuevoFragmento)
            .addToBackStack(null)
            .commit()
    }

    // Un fragmento por cada heroe, con los datos del dataset (estan en strings.xml)
    private fun fichaGandalf(): FragmentoHeroe {
        return FragmentoHeroe.newInstance(
            getString(R.string.gandalf_nombre),
            getString(R.string.gandalf_linaje),
            getString(R.string.gandalf_mensaje)
        )
    }

    private fun fichaAragorn(): FragmentoHeroe {
        return FragmentoHeroe.newInstance(
            getString(R.string.aragorn_nombre),
            getString(R.string.aragorn_linaje),
            getString(R.string.aragorn_mensaje)
        )
    }

    private fun fichaLegolas(): FragmentoHeroe {
        return FragmentoHeroe.newInstance(
            getString(R.string.legolas_nombre),
            getString(R.string.legolas_linaje),
            getString(R.string.legolas_mensaje)
        )
    }
}