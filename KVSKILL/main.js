 let score = 0;
        let lives = 3;
        let timer = 0;
        let gameActive = false;
        let gameLoop;
        let lastTime = 0;
        let paddleDirection = 'horizontal';
        
        // DOM elements
        const container = document.getElementById('container');
        const ball = document.getElementById('ball');
        const paddle = document.getElementById('paddle');
        const scoreDisplay = document.getElementById('score');
        const livesDisplay = document.getElementById('lives');
        const timerDisplay = document.getElementById('timer');
        const gameOverModal = document.getElementById('gameOverModal');
        const playerNameInput = document.getElementById('playerName');
        const finalScore = document.getElementById('finalScore');
        const finalTimer = document.getElementById('finalTimer');
        const rankingList = document.getElementById('rankingList');
        const nameInputStep = document.getElementById('nameInputStep');
        const rankingStep = document.getElementById('rankingStep');
        const countdownDisplay = document.getElementById('countdown');
        
        const ballSize = 30;
        let ballX = 300;
        let ballY = 200;
        let ballSpeedX = 3;
        let ballSpeedY = 3;
        
        const paddleSize = 150;
        let paddleX = 225;
        let paddleY = 0;
        
        const containerWidth = 600;
        const containerHeight = 400;
        
        function initGame() {
            score = 0;
            lives = 3;
            timer = 0;
            gameActive = false;
            
            ballX = paddleX + paddleSize/2 - ballSize/2;
            ballY = 20;
            ballSpeedX = 0;
            ballSpeedY = 0;
            
            paddleX = (containerWidth - paddleSize) / 2;
            paddleY = 0;
            
            updateDisplays();
            updateBallPosition();
            updatePaddlePosition();
        }
        
        function updateDisplays() {
            scoreDisplay.textContent = score;
            livesDisplay.textContent = lives;
            timerDisplay.textContent = Math.floor(timer);
        }
        
        function updateBallPosition() {
            ball.style.left = `${ballX}px`;
            ball.style.top = `${ballY}px`;
        }

        function updatePaddlePosition() {
            paddle.style.left = `${paddleX}px`;
            paddle.style.top = `${paddleY}px`;
        }
        
        function startGame() {
            if (!gameActive) {
                gameActive = true;
                ballSpeedX = Math.random() > 0.5 ? 3 : -3;
                ballSpeedY = 5;
                lastTime = performance.now();
                gameLoop = requestAnimationFrame(updateGame);
            }
        }

        function updateGame(currentTime) {
            if (!gameActive) return;
            
            const deltaTime = (currentTime - lastTime) / 1000;
            lastTime = currentTime;
        
            timer += deltaTime;
            timerDisplay.textContent = Math.floor(timer);
            
            ballX += ballSpeedX;
            ballY += ballSpeedY;
            
            if (ballX <= 0 || ballX >= containerWidth - ballSize) {
                ballSpeedX = -ballSpeedX;
            }
            
            if (ballY >= containerHeight - ballSize) {
                ballSpeedY = -ballSpeedY;
            }
            
            if (ballY <= 15) {
                if (ballX + ballSize > paddleX && ballX < paddleX + paddleSize) {
                    ballSpeedY = -ballSpeedY;
                    score++;
                    scoreDisplay.textContent = score;
                }
            }
            
            if (ballY <= -ballSize) {
                lives--;
                livesDisplay.textContent = lives;
                
                if (lives <= 0) {
                    endGame();
                    return;
                } else {
                    resetBall();
                }
            }
            
            updateBallPosition();
            gameLoop = requestAnimationFrame(updateGame);
        }
        
        function resetBall() {
            ballX = paddleX + paddleSize/2 - ballSize/2;
            ballY = 20;
            ballSpeedX = 0;
            ballSpeedY = 0;
            updateBallPosition();
            gameActive = false;
        }
        
        function endGame() {
            gameActive = false;
            cancelAnimationFrame(gameLoop);
            finalScore.textContent = score;
            finalTimer.textContent = Math.floor(timer);
            gameOverModal.style.display = 'flex';
            nameInputStep.style.display = 'block';
            rankingStep.style.display = 'none';
        }
        
        function saveRecord(playerName) {
            const records = JSON.parse(localStorage.getItem('BounceBallRecord') || '[]');
            
            records.push({
                name: playerName,
                score: score,
                timer: Math.floor(timer)
            });
            
            records.sort((a, b) => {
                if (b.score !== a.score) return b.score - a.score;
                return a.timer - b.timer;
            });
            
            const topRecords = records.slice(0, 5);
            localStorage.setItem('BounceBallRecord', JSON.stringify(topRecords));
            
            return topRecords;
        }
        
        function showRanking(records) {
            nameInputStep.style.display = 'none';
            rankingStep.style.display = 'block';
            rankingList.innerHTML = '';
            
            records.forEach((record, index) => {
                const li = document.createElement('li');
                li.textContent = `Rank ${index + 1}: ${record.name} - Score: ${record.score}, Timer: ${record.timer}s`;
                rankingList.appendChild(li);
            });
            
            let countdown = 3;
            countdownDisplay.textContent = countdown;
            
            const countdownInterval = setInterval(() => {
                countdown--;
                countdownDisplay.textContent = countdown;
                
                if (countdown <= 0) {
                    clearInterval(countdownInterval);
                    gameOverModal.style.display = 'none';
                    initGame();
                }
            }, 1000);
        }
        
        document.addEventListener('keydown', (e) => {
            if (!gameActive && (e.key === 'ArrowLeft' || e.key === 'ArrowRight')) {
                startGame();
            }
            
            if (e.key === 'ArrowLeft' && paddleX > 0) {
                paddleX -= 15;
            } else if (e.key === 'ArrowRight' && paddleX < containerWidth - paddleSize) {
                paddleX += 15;
            }
            
            updatePaddlePosition();
        });
        
        container.addEventListener('mousemove', (e) => {
            if (!gameActive) {
                startGame();
            }
            
            const rect = container.getBoundingClientRect();
            const mouseX = e.clientX - rect.left;
            paddleX = Math.max(0, Math.min(mouseX - paddleSize/2, containerWidth - paddleSize));
            updatePaddlePosition();
        });
        
        document.getElementById('okBtn').addEventListener('click', () => {
            const playerName = playerNameInput.value.trim() || 'Guest';
            const records = saveRecord(playerName);
            showRanking(records);
        });
        
        document.getElementById('cancelBtn').addEventListener('click', () => {
            const records = saveRecord('Guest');
            showRanking(records);
        });
        
        // Initialize the game
        initGame();