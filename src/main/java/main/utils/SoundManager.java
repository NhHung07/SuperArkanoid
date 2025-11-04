package main.java.main.utils;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SoundManager {
    // --- Danh sách các clip đang hoạt động và âm lượng ---
    private List<Clip> activeClips = new ArrayList<>();
    private float volume = 1.0f;
    private boolean muted = false;

    // --- Phát file âm thanh ---
    public void playSound(String filePath, boolean loop) {
        try {
            // Đọc file âm thanh từ đường dẫn
            File soundFile = new File(filePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);

            // Tạo một Clip để phát âm thanh
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            // Áp dụng âm lượng hiện tại
            applyVolume(clip);

            // Nếu là nhạc nền -> lặp liên tục
            if (loop) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                clip.start();
            }

            // Thêm clip vào danh sách clip đang hoạt động
            activeClips.add(clip);

            // Khi âm thanh phát xong và không lặp -> đóng clip
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP && !loop) {
                    clip.close();
                }
            });
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    // --- Dừng và đóng tất cả các âm thanh đang phát ---
    public void stopAll() {
        Iterator<Clip> iterator = activeClips.iterator();
        while (iterator.hasNext()) {
            Clip clip = iterator.next();
            // Kiểm tra xem nó còn mở không
            if (clip.isOpen()) {
                clip.stop();
                clip.close();
            }
            // Xóa khỏi danh sách
            iterator.remove();
        }
    }

    // --- Thiết lập âm lượng tổng ---
    public void setVolume(float volume) {
        this.volume = volume;
        // Cập nhật tất cả clip đang chạy
        for (Clip clip : activeClips) {
            applyVolume(clip);
        }
    }

    // --- Áp dụng âm lượng cho mỗi clip ---
    private  void applyVolume(Clip clip) {
        try {
            // Yêu cầu control loại MASTER_GAIN
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            // Chỉnh âm thanh
            float min = gainControl.getMinimum();
            float max = gainControl.getMaximum();
            float dB = min + (max - min) * volume;
            gainControl.setValue(dB);
        } catch (IllegalArgumentException e) {}
    }

    // --- Getter ---
    public float getVolume() {
        return volume;
    }
}