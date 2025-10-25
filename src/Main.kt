
class Paciente(val nome: String, val raca: String, val especie : String, val anoNasc: String){
    fun exibirNome(){
        println("nome: $nome")
    }
    fun exibirAnoNasc(){
        println("ano de nascimento: $anoNasc")
    }
    fun exibirRaca(){
        println("raça: $raca")
    }
    fun exibirEspecie(){
        println("especie: $especie")
    }
    fun mia(){
        println("miau")
    }
}

class Vet(val nome: String){
    fun exibirNome(){
        println("Doutor: Olá sou o $nome")
    }

    fun cobrarDono(valor : Int){
        println("Doutor: o serviço ficou 1500")

        valor - 1500
        if (valor< 1500){
            println("Doutor: vc vai ficar me devendo")
        }
        else{
            println("Doutor: marvilha! Espero que o pet fique bem")
        }

    }

    fun dizOi(nome: String){
        println("Doutor: $nome pode vir pro consultorio")
    }

}

class DonnoPet(val nome: String, val nomePet: String, val dinheiro: Int){

    fun olaDoutor(nome: String){
        println("Dono Pet: ola $nome")
    }

    fun fala(nomePet: String, tipo: String, anoNasc: String){

        println("""
            Dono Pet: ola doutor, trouxe o $nomePet, ele é um $tipo, nasceu em $anoNasc
        """.trimIndent())

    }

    fun reclama(){
        println("Dono Pet: caro demais doutor jamais voltarei aqui")
    }



}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val paciente = Paciente("Luffy", "vira lata", "gato", "2020")
    val donoPet = DonnoPet("Angelo", paciente.nome, 3000)
    val vet = Vet("Eduardo")

    println(donoPet.dinheiro)

   vet.dizOi(paciente.nome)
    donoPet.olaDoutor(vet.nome)
    donoPet.fala(paciente.nome,paciente.especie,paciente.anoNasc)
    paciente.mia()
    vet.exibirNome()
    vet.cobrarDono(donoPet.dinheiro)
    donoPet.reclama()


}