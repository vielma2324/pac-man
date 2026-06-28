<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Pac-Man Mini - Niveles Corregidos e Interfaz Limpia</title>
    <style>
        body { 
            background: #000; 
            color: #fff; 
            font-family: monospace; 
            display: flex; 
            flex-direction: column; 
            align-items: center; 
            justify-content: center; 
            height: 100vh; 
            margin: 0; 
            overflow: hidden; 
        }
        canvas { 
            border: 4px solid #0022ff; 
            background: #000; 
            box-shadow: 0 0 20px #0022ff; 
        }
        #hud { 
            font-size: 11px; 
            letter-spacing: 1px; 
            margin-bottom: 8px; 
            font-weight: bold; 
            width: 224px; 
            display: flex; 
            justify-content: space-between; 
            align-items: center; 
        }
        .title-hud {
            color: #ffff00;
        }
        .lives { 
            color: #ff0055; 
            font-size: 12px; 
        }
    </style>
</head>
<body>

    <div id="hud">
        <span id="sc">SCORE: 000000</span>
        <span class="title-hud">PAC-MAN</span>
        <span id="lives" class="lives">♥♥♥</span>
    </div>
    <canvas id="canvas" width="224" height="288"></canvas>

<script>
const canvas = document.getElementById('canvas');
const ctx = canvas.getContext('2d');
const TILE = 8;

// LEYENDA: 1=Pared, 0=Bolita, 3=Bólido grande, 2=Vacío
const mazes = [
    // NIVEL 1: Clásico balanceado
    "1111111111111111111111111111" +
    "1000000000001100000000000011" +
    "1311110111101101111011111311" +
    "1011110111101101111011111011" +
    "1000000000000000000000000011" +
    "1011110110111111110110111101" +
    "1011110110111111110110111101" +
    "1000000110000110000110000001" +
    "1111110111112112111110111111" +
    "2222210111112112111110122222" +
    "2222210112222222222110122222" +
    "2222210112111221112110122222" +
    "1111110112122222212110111111" +
    "2222220222122222212220222222" +
    "1111110112122222212110111111" +
    "2222210112111111112110122222" +
    "2222210112222222222110122222" +
    "2222210112111111112110122222" +
    "1111110112111111112110111111" +
    "1000000000001100000000000011" +
    "1011110111101101111011111011" +
    "1300110000002200000011003011" +
    "1110110110111111110110110111" +
    "1110110110111111110110110111" +
    "1000000110000110000110000001" +
    "1011111111101101111111111011" +
    "1011111111101101111111111011" +
    "1000000000000000000000000011" +
    "1111111111111111111111111111" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222",

    // NIVEL 2: Pasillos horizontales amplios
    "1111111111111111111111111111" +
    "1300000000000000000000000031" +
    "1011111111011110111111111011" +
    "1000000000011110000000000011" +
    "1111011110000000011110111111" +
    "1111011110111111011110111111" +
    "1000000000112211000000000011" +
    "1011111100112211001111110011" +
    "1011111100112211001111110011" +
    "2222210110112211011012222222" +
    "2222210110222222211012222222" +
    "2222210110111221101012222222" +
    "1111110110122222201011111111" +
    "2222220220122222202002222222" +
    "1111110110122222201011111111" +
    "2222210110111111101012222222" +
    "2222210110222222201012222222" +
    "2222210110111111101012222222" +
    "1111110110111111101011111111" +
    "1000000000001100000000000011" +
    "1011111111011110111111111011" +
    "1300001111002200111100003011" +
    "1111001111011110111100111111" +
    "1111000000011110000000111111" +
    "1000001100000000001100000011" +
    "1011111111101101111111111011" +
    "1011111111101101111111111011" +
    "1000000000000000000000000011" +
    "1111111111111111111111111111" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222",

    // NIVEL 3 CORREGIDO: Totalmente abierto, sin callejones sin salida
    "1111111111111111111111111111" +
    "1000000000000000000000000001" +
    "1311110111110110111110111131" +
    "1011110111110110111110111101" +
    "1000000000000000000000000001" +
    "1011110110111111110110111101" +
    "1000000110000110000110000001" +
    "1111110111110110111110111111" +
    "2222210111112112111110122222" +
    "2222210112222222222110122222" +
    "2222210112111221112110122222" +
    "1111110112122222212110111111" +
    "2222220222122222212220222222" +
    "1111110112122222212110111111" +
    "2222210112111111112110122222" +
    "2222210112222222222110122222" +
    "2222210112111111112110122222" +
    "1111110112111111112110111111" +
    "1000000000001100000000000011" +
    "1011110111101101111011111011" +
    "1300110000002200000011003011" +
    "1110110110111111110110110111" +
    "1110110110111111110110110111" +
    "1000000110000110000110000001" +
    "1011111111101101111111111011" +
    "1011111111101101111111111011" +
    "1000000000000000000000000011" +
    "1111111111111111111111111111" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222",

    // NIVEL 4 FINAL: Pasillos abiertos en la zona superior
    "1111111111111111111111111111" +
    "1000000000000000000000000001" +
    "1300000000000000000000000031" +
    "1011110110000110000110111101" +
    "1000000111101101111000000001" +
    "1111100111101101111001111111" +
    "1111100000000000000001111111" +
    "1000000111101101111000000001" +
    "1011110112222222221101111101" +
    "2222210112111221112110122222" +
    "2222210112111221112110122222" +
    "2222210112122222212110122222" +
    "1111110112122222212110111111" +
    "2222220222122222212220222222" +
    "1111110112122222212110111111" +
    "2222210112111111112110122222" +
    "2222210112222222222110122222" +
    "2222210112111111112110122222" +
    "1111110112111111112110111111" +
    "1000000000001100000000000011" +
    "1011110111101101111011111011" +
    "1300110000002200000011003011" +
    "1110110110111111110110110111" +
    "1110110110111111110110110111" +
    "1000000110000110000110000001" +
    "1011111111101101111111111011" +
    "1011111111101101111111111011" +
    "1000000000000000000000000011" +
    "1111111111111111111111111111" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222" +
    "2222222222222222222222222222"
];

let map = [];
function initMap() {
    map = [];
    let currentMazeString = mazes[curLvl];
    for (let r = 0; r < 36; r++) {
        map.push([]);
        for (let c = 0; c < 28; c++) {
            map[r].push(parseInt(currentMazeString[r * 28 + c]));
        }
    }
}

const configs = [
    { speed: 1, fright: 450 },
    { speed: 1, fright: 380 },
    { speed: 1, fright: 320 },
    { speed: 1, fright: 260 }
];

let curLvl = 0, score = 0, lives = 3, gameOver = false, gameWon = false, globalTimer = 0, frightenedTimer = 0;

const pacman = { x: 14 * TILE, y: 21 * TILE, dx: -1, dy: 0, nextDx: -1, nextDy: 0, angle: Math.PI };
const ghosts = [
    { color: "#ff0000", x: 14 * TILE, y: 7 * TILE, dx: 1, dy: 0 },
    { color: "#ffb8ff", x: 13 * TILE, y: 9 * TILE, dx: 0, dy: -1 },
    { color: "#00ffff", x: 14 * TILE, y: 9 * TILE, dx: 1, dy: 0 },
    { color: "#ffb852", x: 15 * TILE, y: 9 * TILE, dx: -1, dy: 0 }
];

window.addEventListener('keydown', e => {
    if (["ArrowLeft", "ArrowRight", "ArrowUp", "ArrowDown"].includes(e.key)) e.preventDefault(); 
    
    if ((e.key === 'r' || e.key === 'R') && (gameOver || gameWon)) {
        restartWholeGame();
        return;
    }

    if (e.key === "ArrowLeft")  { pacman.nextDx = -1; pacman.nextDy = 0; }
    if (e.key === "ArrowRight") { pacman.nextDx = 1;  pacman.nextDy = 0; }
    if (e.key === "ArrowUp")    { pacman.nextDx = 0;  pacman.nextDy = -1; }
    if (e.key === "ArrowDown")  { pacman.nextDx = 0;  pacman.nextDy = 1; }
});

function restartWholeGame() {
    curLvl = 0; score = 0; lives = 3; gameOver = false; gameWon = false; frightenedTimer = 0;
    initMap(); resetActorPositions(); updateHUD();
}

function isTileSolid(tileX, tileY) {
    if (tileX < 0 || tileX >= 28) return false; 
    if (tileY < 0 || tileY >= 36) return true;  
    return map[tileY][tileX] === 1;
}

function checkLevelComplete() {
    for (let r = 0; r < 36; r++) {
        for (let c = 0; c < 28; c++) {
            if (map[r][c] === 0 || map[r][c] === 3) return false;
        }
    }
    return true;
}

function resetActorPositions() {
    pacman.x = 14 * TILE; 
    pacman.y = 21 * TILE;
    pacman.dx = -1; pacman.dy = 0; pacman.nextDx = -1; pacman.nextDy = 0; pacman.angle = Math.PI;

    ghosts[0].x = 14 * TILE; ghosts[0].y = 7 * TILE; ghosts[0].dx = 1;  ghosts[0].dy = 0;
    ghosts[1].x = 13 * TILE; ghosts[1].y = 9 * TILE; ghosts[1].dx = 0;  ghosts[1].dy = -1;
    ghosts[2].x = 14 * TILE; ghosts[2].y = 9 * TILE; ghosts[2].dx = 1;  ghosts[2].dy = 0;
    ghosts[3].x = 15 * TILE; ghosts[3].y = 9 * TILE; ghosts[3].dx = -1; ghosts[3].dy = 0;
}

function updateHUD() {
    document.getElementById('sc').innerText = `SCORE: ${score.toString().padStart(6, '0')}`;
    document.getElementById('lives').innerText = "♥".repeat(Math.max(0, lives));
}

function update() {
    if (gameOver || gameWon) return;
    globalTimer++;
    const cfg = configs[curLvl];

    if (pacman.nextDx === -pacman.dx && pacman.nextDy === -pacman.dy) {
        pacman.dx = pacman.nextDx; pacman.dy = pacman.nextDy;
    }

    if (pacman.x % TILE === 0 && pacman.y % TILE === 0) {
        let currentTileX = Math.floor(pacman.x / TILE);
        let currentTileY = Math.floor(pacman.y / TILE);

        if (currentTileY >= 0 && currentTileY < 36 && currentTileX >= 0 && currentTileX < 28) {
            if (map[currentTileY][currentTileX] === 0) { 
                map[currentTileY][currentTileX] = 2; 
                score += 10; 
                updateHUD(); 
            } else if (map[currentTileY][currentTileX] === 3) { 
                map[currentTileY][currentTileX] = 2; 
                score += 50; 
                frightenedTimer = cfg.fright; 
                updateHUD(); 
            }
        }

        if (!isTileSolid(currentTileX + pacman.nextDx, currentTileY + pacman.nextDy)) {
            pacman.dx = pacman.nextDx; pacman.dy = pacman.nextDy;
        }
        if (isTileSolid(currentTileX + pacman.dx, currentTileY + pacman.dy)) {
            pacman.dx = 0; pacman.dy = 0;
        }
    }

    pacman.x += pacman.dx * cfg.speed;
    pacman.y += pacman.dy * cfg.speed;

    if (pacman.x < -4) pacman.x = 27 * TILE;
    if (pacman.x > 27 * TILE) pacman.x = -4;

    if (pacman.dx > 0) pacman.angle = 0;
    if (pacman.dx < 0) pacman.angle = Math.PI;
    if (pacman.dy > 0) pacman.angle = Math.PI * 0.5;
    if (pacman.dy < 0) pacman.angle = Math.PI * 1.5;

    if (globalTimer % 20 === 0 && checkLevelComplete()) {
        if (curLvl < 3) { curLvl++; initMap(); resetActorPositions(); updateHUD(); } 
        else { gameWon = true; }
        return;
    }

    if (frightenedTimer > 0) frightenedTimer--;

    ghosts.forEach(g => {
        if (g.x % TILE === 0 && g.y % TILE === 0) {
            let cx = Math.floor(g.x / TILE);
            let cy = Math.floor(g.y / TILE);

            let valid = [{x: 1, y: 0}, {x: -1, y: 0}, {x: 0, y: 1}, {x: 0, y: -1}].filter(d => {
                if (d.x === -g.dx && d.y === -g.dy) return false;
                return !isTileSolid(cx + d.x, cy + d.y);
            });

            if (valid.length > 0) {
                let choice = valid[Math.floor(Math.random() * valid.length)];
                g.dx = choice.x; g.dy = choice.y;
            } else { 
                g.dx = -g.dx; g.dy = -g.dy; 
            }
        }

        let allowMove = !(frightenedTimer > 0 && globalTimer % 2 === 0);
        if (allowMove) { 
            g.x += g.dx * cfg.speed; g.y += g.dy * cfg.speed; 
            if (g.x < -4) g.x = 27 * TILE;
            if (g.x > 27 * TILE) g.x = -4;
        }

        if (Math.hypot(pacman.x - g.x, pacman.y - g.y) < 6) {
            if (frightenedTimer > 0) { 
                g.x = 14 * TILE; g.y = 9 * TILE; score += 200; updateHUD();
            } else {
                lives--; updateHUD();
                if (lives <= 0) {
                    gameOver = true;
                } else {
                    resetActorPositions();
                }
            }
        }
    });
}

function draw() {
    ctx.clearRect(0, 0, canvas.width, canvas.height);

    for (let r = 0; r < 36; r++) {
        for (let c = 0; c < 28; c++) {
            let v = map[r][c];
            if (v === 1) { 
                ctx.fillStyle = "#0022ff"; ctx.fillRect(c * TILE, r * TILE, TILE, TILE); 
            } else if (v === 0) { 
                ctx.fillStyle = "#ffb8ae"; ctx.fillRect(c * TILE + 3, r * TILE + 3, 2, 2); 
            } else if (v === 3 && Math.floor(globalTimer / 12) % 2 === 0) {
                ctx.fillStyle = "#ffb8ae"; ctx.beginPath(); ctx.arc(c * TILE + 4, r * TILE + 4, 3, 0, Math.PI * 2); ctx.fill();
            }
        }
    }

    ctx.save();
    ctx.translate(pacman.x + 4, pacman.y + 4);
    ctx.rotate(pacman.angle);
    ctx.fillStyle = "#ffff00";
    ctx.beginPath();
    let mouthSize = 0.2 * Math.sin(globalTimer * 0.3) + 0.2;
    ctx.arc(0, 0, 4, mouthSize * Math.PI, (2 - mouthSize) * Math.PI);
    ctx.lineTo(0, 0); ctx.fill(); ctx.restore();

    ghosts.forEach(g => {
        ctx.fillStyle = (frightenedTimer > 0) ? ((frightenedTimer < 120 && Math.floor(globalTimer / 10) % 2 === 0) ? "#fff" : "#0000ff") : g.color;
        ctx.beginPath(); ctx.arc(g.x + 4, g.y + 4, 4, Math.PI, 0, false);
        ctx.lineTo(g.x + 8, g.y + 8); ctx.lineTo(g.x, g.y + 8); ctx.closePath(); ctx.fill();
    });

    ctx.fillStyle = "#aaaaaa"; ctx.font = "8px monospace"; ctx.textAlign = "center";
    ctx.fillText(`NIVEL ${curLvl + 1}/4`, canvas.width / 2, canvas.height - 6);

    if (gameOver) {
        ctx.fillStyle = "#ff0000"; ctx.font = "14px monospace"; ctx.textAlign = "center";
        ctx.fillText("GAME OVER", canvas.width / 2, canvas.height / 2);
        ctx.font = "8px monospace"; ctx.fillStyle = "#fff"; ctx.fillText("PULSA 'R' PARA REINICIAR", canvas.width / 2, canvas.height / 2 + 20);
    }
    
    if (gameWon) {
        ctx.fillStyle = "#00ff00"; ctx.font = "12px monospace"; ctx.textAlign = "center";
        ctx.fillText("¡GANASTE EL JUEGO!", canvas.width / 2, canvas.height / 2);
    }
}

function gameLoop() { update(); draw(); requestAnimationFrame(gameLoop); }

initMap();
resetActorPositions();
updateHUD();
gameLoop();
</script>
</body>
</html>
