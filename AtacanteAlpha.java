package meusrobos;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;

public class AtacanteAlpha extends TeamRobot {

    public void run() {
        // Define cores do robô
        setBodyColor(Color.red);
        setGunColor(Color.black);
        setRadarColor(Color.yellow);
        setBulletColor(Color.orange);

        // Loop principal: radar gira o tempo todo procurando inimigos
        while (true) {
            turnRadarRight(360);
        }
    }

    // Quando detecta um inimigo no radar
    public void onScannedRobot(ScannedRobotEvent e) {
        // Ignora aliados
        if (isTeammate(e.getName())) {
            return;
        }

        // Calcula o ângulo absoluto até o inimigo
        double absoluteBearing = getHeading() + e.getBearing();

        // Gira a arma em direção ao inimigo
        double gunTurn = Utils.normalRelativeAngleDegrees(absoluteBearing - getGunHeading());
        turnGunRight(gunTurn);

        // 🔥 Potência do tiro adaptativa
        // A força depende da distância: mais perto = mais forte, mais longe = mais fraco
        double power = Math.min(3.0, 400 / e.getDistance());
        fire(power);

        // Envia mensagem pro companheiro com informações sobre o inimigo
        try {
            broadcastMessage("INIMIGO DETECTADO a " + (int)e.getDistance() + "px de distância!");
        } catch (Exception ex) {
            // Ignora se não conseguir enviar
        }

        // Movimento simples pra não ficar parado
        ahead(50);
        turnRight(30);
    }

    public void onHitByBullet(HitByBulletEvent e) {
        // Ao ser atingido, recua e muda de direção
        back(50);
        turnRight(45);
    }

    public void onHitWall(HitWallEvent e) {
        // Se bater na parede, recua e vira
        back(100);
        turnRight(90);
    }
}