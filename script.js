const form = document.getElementById("formConsulta");
const lista = document.getElementById("listaConsultas");

let consultas = [];

form.addEventListener("submit", function (e) {
  e.preventDefault();

  const nome = document.getElementById("nome").value;
  const medico = document.getElementById("medico").value;
  const data = document.getElementById("data").value;
  const hora = document.getElementById("hora").value;

  const consulta = {
    id: Date.now(),
    nome,
    medico,
    data,
    hora,
  };

  consultas.push(consulta);

  mostrarConsultas();

  form.reset();
});

function mostrarConsultas() {
  if (consultas.length === 0) {
    lista.innerHTML = `
      <p class="vazio">
        Nenhuma consulta agendada.
      </p>
    `;

    return;
  }

  lista.innerHTML = "";

  consultas.forEach((consulta) => {
    lista.innerHTML += `
      <div class="consulta">

        <div class="consulta-info">
          <strong>Paciente:</strong> ${consulta.nome}
          <span><strong>Médico:</strong> ${consulta.medico}</span>
          <span><strong>Data:</strong> ${consulta.data}</span>
          <span><strong>Hora:</strong> ${consulta.hora}</span>
        </div>

        <button 
          class="delete-btn"
          onclick="removerConsulta(${consulta.id})"
        >
          Excluir
        </button>

      </div>
    `;
  });
}

function removerConsulta(id) {
  consultas = consultas.filter((consulta) => consulta.id !== id);

  mostrarConsultas();
}

