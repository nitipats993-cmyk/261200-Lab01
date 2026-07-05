//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Turtle James = new Turtle();
        James.speed(0);

        int flagX = -150;
        int flagY = -90;
        int flagW = 300;
        int flagH = 180;

        // =========================
        // 1) USA flag
        // =========================
        James.up();
        James.setPosition(flagX, flagY);
        James.setDirection(0);
        James.down();

        // กำหนดสีรอไว้
        James.fillColor("white");
        James.outlineColor("white");

        // วาดรูปสี่เหลี่ยมพื้นธง
        for (int i = 0; i < 2; i++) {
            James.forward(flagW);
            James.left(90);
            James.forward(flagH);
            James.left(90);
        }

        // แถบแดง-ขาว 13 แถบ
        int stripes = 13;
        double stripeH = (double) flagH / stripes;

        for (int i = 0; i < stripes; i++) {
            if (i % 2 == 0) {
                James.fillColor("red");
                James.outlineColor("red");
            } else {
                James.fillColor("white");
                James.outlineColor("white");
            }

            James.up();
            James.setPosition(flagX, flagY + i * stripeH);
            James.setDirection(0);
            James.down();

            James.forward(flagW);
            James.left(90);
            James.forward(stripeH);
            James.left(90);
            James.forward(flagW);
            James.left(90);
            James.forward(stripeH);
            James.left(90);

        }

        // ช่องน้ำเงิน (canton)
        int cantonW = 140;
        double cantonH = stripeH * 7;

        James.up();
        James.setPosition(flagX, flagY + flagH - cantonH);
        James.setDirection(0);
        James.down();

        James.fillColor("blue");
        James.outlineColor("blue");

        for (int i = 0; i < 2; i++) {
            James.forward(cantonW);
            James.left(90);
            James.forward(cantonH);
            James.left(90);
        }

        // =========================
        // 2) stars in the flag
        // =========================
        James.fillColor("white");
        James.outlineColor("white");

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 6; col++) {
                double x = flagX + 10 + col * 22;
                double y = flagY + flagH - 15 - row * 22;

                James.up();
                James.setPosition(x, y);
                James.setDirection(0);
                James.down();

                // วาดดาว 5 แฉก
                for (int i = 0; i < 5; i++) {
                    James.forward(8);
                    James.right(144);
                }
            }
        }

        // =========================
        // 3) 8 fireworks
        // =========================
        James.fillColor("orange");
        James.outlineColor("orange");

        for (int i = 0; i < 8; i++) {
            double angle = i * 45;
            int dist = 220;

            double px = (flagX + flagW / 2.0) + Math.cos(Math.toRadians(angle)) * dist;
            double py = (flagY + flagH / 2.0) + Math.sin(Math.toRadians(angle)) * dist;

            James.up();
            James.setPosition(px, py);

            for (int j = 0; j < 12; j++) {
                James.down();
                James.forward(25);
                James.up();
                James.backward(20);
                James.right(30);
            }
        }
    }
}