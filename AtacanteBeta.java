package meusrobos;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;

public class AtacanteBeta extends TeamRobot {

    public void run() {
        // Define cores do robô
        setBodyColor(Color.blue);
        setGunColor(Color.black);
        setRadarColor(Color.white);
        setBulletColor(Color.cyan);

        // Radar sempre girando
        while (true) {
            turnRadarRight(360);
        }
    }

    // Quando detecta um inimigo
    public void onScannedRobot(ScannedRobotEvent e) {
        // Ignora aliados
        if (isTeammate(e.getName())) {
            return;
        }

        // Calcula a direção do inimigo
        double absoluteBearing = getHeading() + e.getBearing();

        // Gira a arma na direção correta
        double gunTurn = Utils.normalRelativeAngleDegrees(absoluteBearing - getGunHeading());
        turnGunRight(gunTurn);

        // 🔥 Potência adaptativa do tiro
        double power = Math.min(3.0, 400 / e.getDistance());
        fire(power);

        // Movimento simples de ataque e evasão
        ahead(70);
        turnRight(20);
    }

    // Quando recebe uma mensagem do aliado (Alpha)
    public void onMessageReceived(MessageEvent e) {
        out.println("Mensagem recebida: " + e.getMessage());
        // Pequena movimentação de resposta
        turnRight(30);
        ahead(100);
    }

    public void onHitByBullet(HitByBulletEvent e) {
        // Recuar e virar pra tentar desviar
        back(60);
        turnLeft(45);
    }

    public void onHitWall(HitWallEvent e) {
        back(100);
        turnRight(90);
    }
}