package pt.ipt.dama2026.api.ui.activity

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.google.android.material.snackbar.Snackbar
import retrofit2.Call
import retrofit2.Callback
import pt.ipt.dama2026.api.databinding.ActivityMainBinding
import pt.ipt.dama2026.api.model.Note
import pt.ipt.dama2026.api.retrofit.RetrofitInitializer
import pt.ipt.dama2026.api.ui.adapter.NoteListAdapter
import retrofit2.Response
import java.util.GregorianCalendar
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // listar as Notas
        listNotes()

        // adicionar uma Nota
        binding.btNewNote.setOnClickListener { addNewNote() }
    }

    /**
     * gera uma Nota aleatória
     * e dá ordem de adição à BD através da API
     */
    fun addNewNote() {
        // import java.util.GregorianCalendar
        // import kotlin.random.Random
        val i = Random(GregorianCalendar.getInstance().timeInMillis).nextInt(100)
        val note = Note("Nota " + i, "Descrição da Nota $i")

        // invoca a adição de uma nova nota
        addNote(note) {
            Toast.makeText(this, "Adicionada " + it?.description, Toast.LENGTH_LONG).show()
            listNotes()
        }
    }



    /**
     * function that really add the new note to the API
     */
    private fun addNote(note: Note, onResult: (Note?) -> Unit) {

        val call = RetrofitInitializer().noteService().addNote(note)
        call.enqueue(
            object : Callback<Note> {
                /**
                 * Invoked for a received HTTP response.
                 * Note: An HTTP response may still indicate an application-level failure such as a 404 or 500.
                 * Call [Response.isSuccessful] to determine if the response indicates success.
                 */
                override fun onResponse(call: Call<Note>, response: Response<Note>) {
                    val addedNote = response.body()
                    onResult(addedNote)
                }

                /**
                 * Invoked when a network exception occurred talking to the server or when an unexpected exception
                 * occurred creating the request or processing the response.
                 */
                override fun onFailure(call: Call<Note>, t: Throwable) {
                    t.printStackTrace()
                    onResult(null)
                }
            }
        )
    }



    /**
     * Lê as Notas e processa-as
     */
    private fun listNotes() {
        val call = RetrofitInitializer().noteService().getNotes()
        processList(call)
    }


    /**
     * processa a lista de Notas recebidas da API
     * @param listaNotes variável com a lista de Notas
     */
    private fun processList(listaNotes: Call<List<Note>>) {

        listaNotes.enqueue(object : Callback<List<Note>?> {
            override fun onResponse(
                call: Call<List<Note>?>?,
                response: Response<List<Note>?>?
            ) {
                response?.body()?.let {
                    val notes: List<Note> = it
                    // entrega a lista de Notas, para a sua
                    // efetiva representação no ecrã do telemóvel
                    configureList(notes)
                }
            }

            override fun onFailure(call: Call<List<Note>?>?, t: Throwable?) {
                t?.printStackTrace()
                t?.message?.let { Log.e("onFailure error", it) }
            }
        })
    }

    /**
     * configura a apresentação da listagem das notas na interface
     */
    private fun configureList(notes: List<Note>) {

        binding.nodeList.adapter = NoteListAdapter(notes) { note ->
            // Ação ao clicar numa nota
            Snackbar.make(binding.root,
                "Nota: ${note.description}",
                Snackbar.LENGTH_LONG
            ).show()
        }

        val layoutManager = StaggeredGridLayoutManager(
            3, StaggeredGridLayoutManager.VERTICAL
        )

        binding.nodeList.layoutManager = layoutManager
    }

}