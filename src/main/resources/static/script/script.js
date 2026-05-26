const steps = document.querySelectorAll(".step")

let etapaAtual = 0


const titulo = document.getElementById("titulo-topo")
const descricao = document.getElementById("descricao-topo")


const textos = [

{
titulo:"Criar conta",
descricao:"Informe seus dados de acesso"
},

{
titulo:"Conte um pouco sobre você",
descricao:"Usamos essas informações para ajustar melhor sua experiência."
},

{
titulo:"Seu nível de treino",
descricao:"Apenas para contextualizar seus registros no app."
},

{
titulo:"Com que frequência você treina?",
descricao:"Isso ajuda a acompanhar sua constância ao longo do tempo."
}

]


function mostrarEtapa(index){

steps.forEach(step => {

step.classList.remove("active")

})

steps[index].classList.add("active")


titulo.textContent = textos[index].titulo
descricao.textContent = textos[index].descricao

}



document.querySelectorAll(".next").forEach(botao => {

botao.addEventListener("click", () => {
if (etapaAtual < steps.length - 1) {
    etapaAtual++
    mostrarEtapa(etapaAtual)
}
})

})


document.querySelectorAll(".prev").forEach(botao => {

botao.addEventListener("click", () => {
if (etapaAtual > 0) {
    etapaAtual--
    mostrarEtapa(etapaAtual)
} else {
    window.location.href = "/"
}
})

})

mostrarEtapa(0)

// Lógica para Preview da Foto de Perfil
const inputFoto = document.getElementById("input-foto")
const imgPreview = document.getElementById("img-preview")

if (inputFoto && imgPreview) {
    inputFoto.addEventListener("change", function() {
        const file = this.files[0]
        if (file) {
            const reader = new FileReader()
            reader.onload = function(e) {
                imgPreview.src = e.target.result
            }
            reader.readAsDataURL(file)
        }
    })
}