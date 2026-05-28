const steps = document.querySelectorAll(".step")
let etapaAtual = 0

const titulo = document.getElementById("titulo-topo")
const descricao = document.getElementById("descricao-topo")

const textos = [
    { titulo: "Criar conta", descricao: "Informe seus dados de acesso" },
    { titulo: "Conte um pouco sobre você", descricao: "Usamos essas informações para ajustar melhor sua experiência." },
    { titulo: "Seu nível de treino", descricao: "Apenas para contextualizar seus registros no app." },
    { titulo: "Com que frequência você treina?", descricao: "Isso ajuda a acompanhar sua constância ao longo do tempo." }
]

function mostrarEtapa(index) {
    steps.forEach(step => step.classList.remove("active"))
    steps[index].classList.add("active")
    titulo.textContent = textos[index].titulo
    descricao.textContent = textos[index].descricao
    etapaAtual = index
    window.scrollTo(0, 0)
}

function validarEtapa(index) {
    const obrigatorios = {
        0: ['nomeUsuario', 'email', 'senha', 'confirmarSenha'],
        1: ['nome']
    }

    let valido = true
    const camposEtapa = obrigatorios[index] || []

    camposEtapa.forEach(idOuNome => {
        const input = document.getElementById(idOuNome) || steps[index].querySelector(`[name="${idOuNome}"]`)
        if (input && !input.value.trim()) {
            valido = false
            input.classList.add("error")
        }
    })

    if (index === 0) {
        const senha = document.getElementById("senha")
        const confirmarSenha = document.getElementById("confirmarSenha")
        const email = document.getElementById("email")
        
        if (senha.value !== confirmarSenha.value) {
            alert("As senhas não coincidem!")
            confirmarSenha.classList.add("error")
            return false
        }
        if (email.value && !email.value.includes("@")) {
            alert("E-mail inválido!")
            email.classList.add("error")
            return false
        }
    }
    
    const radios = steps[index].querySelectorAll('input[type="radio"]')
    if (radios.length > 0) {
        if (!Array.from(radios).some(r => r.checked)) {
            alert("Por favor, selecione uma opção.")
            return false
        }
    }

    if (!valido) alert("Preencha os campos obrigatórios.")
    return valido
}

document.querySelectorAll(".next").forEach(btn => {
    btn.addEventListener("click", () => {
        if (validarEtapa(etapaAtual)) mostrarEtapa(etapaAtual + 1)
    })
})

document.querySelectorAll(".prev").forEach(btn => {
    btn.addEventListener("click", () => {
        if (etapaAtual > 0) mostrarEtapa(etapaAtual - 1)
        else window.location.href = "/"
    })
})

const form = document.getElementById("formCadastro")
if (form) {
    form.addEventListener("submit", function(e) {
        e.preventDefault()

        if (!validarEtapa(etapaAtual)) return

        const inputsNum = ['idade', 'peso', 'altura']
        inputsNum.forEach(name => {
            const el = form.querySelector(`[name="${name}"]`)
            if (el && !el.value.trim()) el.removeAttribute('name')
        })

        this.submit()
    })
}

document.body.addEventListener("input", (e) => {
    if (e.target.tagName === "INPUT") e.target.classList.remove("error")
})

const inputUsuarioCheck = document.getElementById("nomeUsuario")
const inputEmailCheck = document.getElementById("email")

async function checkAvailability(url, input, msg) {
    if (!input.value.trim()) return
    try {
        const res = await fetch(url)
        const data = await res.json()
        if (data.exists) {
            input.classList.add("error")
            alert(msg)
        }
    } catch (e) { console.error(e) }
}

if (inputUsuarioCheck) {
    inputUsuarioCheck.addEventListener("blur", () => 
        checkAvailability(`/api/usuarios/check-username?username=${inputUsuarioCheck.value}`, inputUsuarioCheck, "Usuário já existe"))
}
if (inputEmailCheck) {
    inputEmailCheck.addEventListener("blur", () => 
        checkAvailability(`/api/usuarios/check-email?email=${inputEmailCheck.value}`, inputEmailCheck, "Email já cadastrado"))
}

mostrarEtapa(0)

const inputFoto = document.getElementById("input-foto")
const imgPreview = document.getElementById("img-preview")
if (inputFoto && imgPreview) {
    inputFoto.addEventListener("change", function() {
        const file = this.files[0]
        if (file) {
            const reader = new FileReader()
            reader.onload = e => imgPreview.src = e.target.result
            reader.readAsDataURL(file)
        }
    })
}
