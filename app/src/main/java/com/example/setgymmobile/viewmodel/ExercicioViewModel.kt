package com.example.setgymmobile.viewmodel

import androidx.lifecycle.ViewModel
import com.example.setgymmobile.model.Exercicio

class ExercicioViewModel : ViewModel() {
    private var proximoId = 1

    var listaExercicios = mutableListOf<Exercicio>()

    fun adicionarExercicio(nome: String, peso: Int) {
        listaExercicios.add(Exercicio(proximoId, nome, peso))
        proximoId++
    }

    fun excluirExercicio(exercicio: Exercicio) {
        listaExercicios.remove(exercicio)
    }

    fun atualizarExercicio(id: Int, novoNome: String? = null, novoPeso: Int) {
        var index = listaExercicios.indexOfFirst { it.id == id }

        if(index != -1) {
            listaExercicios[index] = listaExercicios[index].copy(
                nome = novoNome ?: listaExercicios[index].nome,
                peso = novoPeso
            )
        }
    }

    fun buscarExercicioPorId(id: Int): Exercicio? {
        return listaExercicios.find { it.id == id }
    }

    fun buscarTodosExercicios() {
        for(exercicio in listaExercicios) {

        }
    }
}