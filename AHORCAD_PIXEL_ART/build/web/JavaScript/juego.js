/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


// Variables globales
let palabrita;
let cant_errores = 0;
let cant_aciertos = 0;
let cronometroInterval;
let segundosRestantes;
let juegoPausado = false;
const tiempoInicial = 60;

// Palabras y pistas
const palabras = [
    { palabra: 'biblioteca', pistas: ['Un lugar con muchos libros.', 'Prestas libros y los devuelves.', 'No se permite hacer ruido.'] },
    { palabra: 'computadora', pistas: ['Tiene teclado y pantalla.', 'Sirve para navegar en internet.', 'Es un dispositivo electrónico.'] },
    { palabra: 'microfono', pistas: ['Amplifica el sonido.', 'Lo usan los cantantes.', 'Sirve para hablar en público.'] },
    { palabra: 'hipopotamo', pistas: ['Animal grande y pesado.', 'Vive en ríos de África.', 'Se alimenta de plantas.'] },
    { palabra: 'telescopio', pistas: ['Sirve para ver objetos lejanos.', 'Lo usan los astrónomos.', 'Mira las estrellas y planetas.'] },
    { palabra: 'bicicleta', pistas: ['Tiene dos ruedas.', 'Funciona con pedales.', 'Es un medio de transporte ecológico.'] }
];

// Selección de elementos del DOM
const btn_letras = document.querySelectorAll("#letras button");
const btnJugar = document.getElementById('jugar');
const btnReiniciar = document.getElementById('reiniciar');
const btnPausa = document.getElementById('pausa');
const imagen = document.getElementById('imagen');
const parrafo = document.getElementById('palabra_a_adivinar');
const resultado = document.getElementById('resultado');
const pistasDiv = document.getElementById('pistas');
const cronometroDisplay = document.getElementById('cronometro');

// Eventos
btnJugar.addEventListener('click', iniciar);
btnReiniciar.addEventListener('click', iniciar);
btnPausa.addEventListener('click', pausar);
btn_letras.forEach(button => button.addEventListener('click', click_letras));

// Función iniciar
function iniciar() {
    cant_errores = 0;
    cant_aciertos = 0;
    juegoPausado = false;
    parrafo.innerHTML = '';
    resultado.innerHTML = '';
    pistasDiv.innerHTML = '';
    imagen.src = 'img/base.png';
    btnReiniciar.disabled = false;
    btnPausa.disabled = false;
    btnJugar.textContent = "Reiniciar";

    clearInterval(cronometroInterval);
    segundosRestantes = tiempoInicial;
    actualizarCronometro();
    cronometroInterval = setInterval(actualizarCronometro, 1000);

    const palabraSeleccionada = palabras[Math.floor(Math.random() * palabras.length)];
    palabrita = palabraSeleccionada.palabra;
    console.log(palabrita);

    palabraSeleccionada.pistas.forEach((pista, index) => {
        const p = document.createElement('p');
        p.textContent = `Pista ${index + 1}: ${pista}`;
        pistasDiv.appendChild(p);
    });

    for (const _ of palabrita) {
        const span = document.createElement('span');
        parrafo.appendChild(span);
    }

    btn_letras.forEach(button => button.disabled = false);
}

// Función para letras
function click_letras(event) {
    if (juegoPausado) return; 

    const spans = document.querySelectorAll('#palabra_a_adivinar span');
    const button = event.target;
    button.disabled = true;
    
    const letra = button.textContent.toLowerCase();
    const palabra = palabrita.toLowerCase();
    let acerto = false;

    for (let i = 0; i < palabra.length; i++) {
        if (letra === palabra[i]) {
            spans[i].textContent = letra;
            cant_aciertos++;
            acerto = true;
        }
    }

    if (!acerto) {
        cant_errores++;
        if (cant_errores <= 6) {
            imagen.src = `img/${cant_errores}.png`;
        }
    }

    if (cant_errores === 6) {
        resultado.textContent = `¡Perdiste! La palabra era: ${palabrita}`;
        game_over();
    } else if (cant_aciertos === palabrita.length) {
        resultado.textContent = '¡Ganaste! ¡Felicidades!';
        game_over();
    }
}

// Función pausar
function pausar() {
    juegoPausado = !juegoPausado;
    if (juegoPausado) {
        clearInterval(cronometroInterval);
        btnPausa.textContent = 'Reanudar';
        btn_letras.forEach(button => button.disabled = true);
        resultado.textContent = "Juego en pausa";
    } else {
        cronometroInterval = setInterval(actualizarCronometro, 1000);
        btnPausa.textContent = 'Pausa';
        btn_letras.forEach(button => button.disabled = false);
        resultado.textContent = "";
    }
}

// Función game over
function game_over() {
    clearInterval(cronometroInterval);
    btn_letras.forEach(button => button.disabled = true);
    btnJugar.textContent = "Jugar de nuevo";
    btnReiniciar.disabled = true;
    btnPausa.disabled = true;
}

// Función cronómetro
function actualizarCronometro() {
    segundosRestantes--;
    const minutos = Math.floor(segundosRestantes / 60);
    const segundos = segundosRestantes % 60;
    cronometroDisplay.textContent = `Tiempo: ${String(minutos).padStart(2,'0')}:${String(segundos).padStart(2,'0')}`;
    if (segundosRestantes <= 0) {
        resultado.textContent = `¡Se acabó el tiempo! La palabra era: ${palabrita}`;
        game_over();
    }
}

// Inicia automáticamente
iniciar();
