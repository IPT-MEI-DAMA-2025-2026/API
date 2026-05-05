package pt.ipt.dama2026.api.model

import com.google.gson.annotations.SerializedName

/**
 * classe que irá receber os objetos vindos da API
 */
data class Note(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String)

/*  @SerializedName("title") -- lê o atributo vindo do JSON
    val title: String        -- atribui o dado ao atributo do Modelo */