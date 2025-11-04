package main.java.main.entities;

import main.java.main.utils.BrickMaker;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Explosion {
    private int x, y; // vị trí nổ hiện tại
    private int frameIndex = 0; // frame thứ bao nhiêu
    private static final int FRAME_DELAY = 4;
    private int delayCounter = 0; // bộ đếm kiểm soát FRAME_DELAY
    private boolean finished = false;
    private BufferedImage[] frames;

    public Explosion(int x, int y) {
        this.x = x;
        this.y = y;
        loadFrames();
    }

    // --- Nạp ảnh các frames ---
    public void loadFrames() {
        frames = new BufferedImage[8];
        try {
            BufferedImage explodeSheet = ImageIO.read(new File("src/main/resources/images/bricks/explode.png"));

            int columns = 4;
            int rows = 2;

            int frameWidth = explodeSheet.getWidth() / columns - 8;
            int frameHeight = explodeSheet.getHeight() / rows;

            int index = 0;
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    frames[index] = explodeSheet.getSubimage(
                            column * frameWidth,
                            row * frameHeight,
                            frameWidth,
                            frameHeight
                    );
                    index++;
                }
            }
        } catch(Exception e) {e.printStackTrace();}
    }

    // --- Cập nhật frame tiếp theo ---
    public void update() {
        if (finished) return;
        delayCounter++;
        if (delayCounter >= FRAME_DELAY) {
            frameIndex++;
            delayCounter = 0;
            if (frameIndex >= frames.length) {
                finished = true;
            }
        }
    }

    // --- Vẽ vụ nổ ---
    public void render(Graphics2D g2d) {
        // Vẽ nếu nổ chưa kết thúc
        if (!finished && frameIndex < frames.length) {
            int imgWidth = frames[frameIndex].getWidth();
            int imgHeight = frames[frameIndex].getHeight();

            // Thu nhỏ nổ
            int scaledWidth = (int) (imgWidth / 4f);
            int scaledHeight = (int) (imgHeight / 4f);

            g2d.drawImage(frames[frameIndex], x, y, scaledWidth, scaledHeight, null);
        }
    }

    public boolean isFinished() {
        return finished;
    }
}
