//HTML Elements
const gameBoard = document.getElementById('board');
const scoreDisplay = document.getElementById('score');
const startButton = document.getElementById('start');
const gameoverDisplay = document.getElementById('Game Over');

//game settings
const boardSize = 10;
const gameSpeed = 100; // milliseconds
const squaretypes = {
    empysquare: 0,
    snakesquare: 1,
    foodsquare: 2
};

const directions = {
    ArrowUp: -10,
    ArrowDown: 10,
    ArrowLeft: -1,
    ArrowRight: 1
};

// Game variables
let snake;
let direction;
let score;
let boardsquare;
let empysquare;
let moveinterval;

const drawsnake = () => {
    snake.forEach(square => drawsquare(square, 'snakesquare'));
}

const drawsquare = (square, type) => {
    const row = parseInt(square[0]);
    const column = parseInt(square[1]);
    boardsquare[row][column] = squaretypes[type];

    const squareelement = document.getElementById(square);
    squareelement.setAttribute('class', `square ${type}`);
    
    if (type === 'empysquare') { 
        empysquare.push(square);
    } else {
        const index = empysquare.indexOf(square); 
        if (index !== -1) { 
            empysquare.splice(index, 1);
        }
    }
}

const movesnake = () => {
    const head = snake[snake.length - 1];
    const headRow = parseInt(head[0]);
    const headCol = parseInt(head[1]);
    
    let newRow = headRow;
    let newCol = headCol;
    
    // Calcular nueva posición según la dirección
    switch(direction) {
        case 'ArrowUp': newRow--; break;
        case 'ArrowDown': newRow++; break;
        case 'ArrowLeft': newCol--; break;
        case 'ArrowRight': newCol++; break;
    }
    
    // Verificar límites del tablero
    if (newRow < 0 || newRow >= boardSize || newCol < 0 || newCol >= boardSize) {
        gameover();
        return;
    }
    
    const newsquare = `${newRow}${newCol}`;
    
    // Verificar colisión con el cuerpo de la serpiente
    if (snake.includes(newsquare)) {
        gameover();
        return;
    }
    
    snake.push(newsquare);
    
    // Verificar si comió comida
    if (boardsquare[newRow][newCol] === squaretypes.foodsquare) {
        addfood();
    } else {
        const emptySquare = snake.shift();
        drawsquare(emptySquare, 'empysquare');
    }
    
    drawsquare(newsquare, 'snakesquare');
}

const addfood = () => {
    score++;
    updatescore();
    createrandomfood();
}

const gameover = () => {
    gameoverDisplay.style.display = 'block';
    clearInterval(moveinterval);
    startButton.disabled = false;
}

const setdirection = newdirection => {
    direction = newdirection;
}

const directionevent = key => {
    switch (key.code) {
        case 'ArrowUp':
            direction !== 'ArrowDown' && setdirection(key.code);
            break;
        case 'ArrowDown':
            direction !== 'ArrowUp' && setdirection(key.code);
            break;
        case 'ArrowLeft':
            direction !== 'ArrowRight' && setdirection(key.code);
            break;
        case 'ArrowRight':
            direction !== 'ArrowLeft' && setdirection(key.code);
            break;
    }
}

const createrandomfood = () => {
    if (empysquare.length > 0) {
        const randomempysquare = empysquare[Math.floor(Math.random() * empysquare.length)];
        drawsquare(randomempysquare, 'foodsquare');
    }
}

const updatescore = () => {
    scoreDisplay.innerText = score;
}

const createboard = () => {
    gameBoard.innerHTML = '';
    empysquare = [];
    
    for (let row = 0; row < boardSize; row++) {
        for (let column = 0; column < boardSize; column++) {
            const squarevalue = `${row}${column}`;
            const square = document.createElement('div');
            square.setAttribute('class', 'square empysquare');
            square.setAttribute('id', squarevalue);
            gameBoard.appendChild(square);
            empysquare.push(squarevalue);
        }
    }
};

const setgame = () => {
    snake = ['00', '01', '02', '03'];
    score = snake.length;
    direction = 'ArrowRight';
    
    boardsquare = Array.from(Array(boardSize), () => new Array(boardSize).fill(squaretypes.empysquare));
    createboard();
}

const startGame = () => {
    setgame();
    gameoverDisplay.style.display = 'none';
    startButton.disabled = true;
    drawsnake();
    updatescore();
    createrandomfood();
    document.addEventListener('keydown', directionevent);
    moveinterval = setInterval(movesnake, gameSpeed);
}

// Initialize the game
startButton.addEventListener('click', startGame);