package pt.ipt.dama2026.api.retrofit

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import pt.ipt.dama2026.api.retrofit.service.NoteService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * classe responsavel por estabelecer a comunicação com a API
 */
class RetrofitInitializer {
    // objecto que irá traduzir o conteúdo do JSON recebido para a nossa 'app'
    private val gson: Gson = GsonBuilder().setLenient().create()
    // localização da API
    private val host = "https://adamastor.ipt.pt/API/"

    // estabelece a ligação à API
    private val retrofit =
        Retrofit.Builder().baseUrl(host)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

    /**
     * recebe os dados da API, para com eles poder fazer alguma coisa
     */
    fun noteService(): NoteService = retrofit.create(NoteService::class.java)


}