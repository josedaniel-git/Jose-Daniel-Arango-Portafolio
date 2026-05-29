const stopwatchDisplay = document.getElementById('stopwatch');
const playpauseButton = document.getElementById('play-pause');
const stopButton = document.getElementById('stop');
const secondssphere = document.querySelector('.seconds-sphere');

let stopwatchInterval;
let runningtime = 0;

const playpause = () => {
    const ispaused = !playpauseButton.classList.contains('running');
    if (ispaused) {
        playpauseButton.classList.add('running');
        playpauseButton.classList.remove('pause');
        start();
    } else {
        playpauseButton.classList.remove('running');
        playpauseButton.classList.add('pause');
        pause();
    }
}

const pause = () => {
    secondssphere.style.animationPlayState = 'paused';
    clearInterval(stopwatchInterval);
}

const stop = () => {
    // Cambiar 60px por 150px para el círculo más grande
    secondssphere.style.transform = 'rotate(-90deg) translateX(150px) rotate(0deg)';
    secondssphere.style.animation = 'none';
    playpauseButton.classList.remove('running');
    playpauseButton.classList.add('pause');
    runningtime = 0;
    clearInterval(stopwatchInterval);
    stopwatchDisplay.textContent = '00:00:00';
}

const start = () => {
    secondssphere.style.animation = 'rotate 60s linear infinite';
    let startTime = Date.now() - runningtime;
    secondssphere.style.animationPlayState = 'running';
    
    stopwatchInterval = setInterval(() => {
        runningtime = Date.now() - startTime;
        stopwatchDisplay.textContent = calculateTime(runningtime);
    }, 1000);
}

const calculateTime = (time) => {
    const totalSeconds = Math.floor(time / 1000);
    const hours = Math.floor(totalSeconds / 3600);
    const minutes = Math.floor((totalSeconds % 3600) / 60);
    const seconds = totalSeconds % 60;

    const displayseconds = seconds.toString().padStart(2, '0');
    const displayminutes = minutes.toString().padStart(2, '0');
    const displayhours = hours.toString().padStart(2, '0');
    return `${displayhours}:${displayminutes}:${displayseconds}`;
}

// Event listeners
playpauseButton.addEventListener('click', playpause);
stopButton.addEventListener('click', stop);

// Inicializar la animación como pausada
secondssphere.style.animationPlayState = 'paused';