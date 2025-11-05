package main.utils;

import main.entities.*;
import main.entities.brick.Brick;
import main.entities.brick.BoomBrick;
import main.entities.brick.CustomBrick;
import main.entities.brick.NormalBrick;
import main.entities.brick.PowerUpBrick;
import main.entities.brick.StrongBrick;

import java.util.List;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class BrickMaker {
    // --- Object duy nhất của class BrickMaker ---
    private static BrickMaker instance = null;

    // --- Kích thước mỗi viên gạch ---
    public final static int width = 60;
    public final static int length = 50;

    // --- Level hiện tại ---
    private int level;

    // --- Danh sách các viên gạch trong màn chơi ---
    private List<Brick> bricks;

    // --- Constructor ---
    private BrickMaker() {
        this.bricks = new ArrayList<>();
    }

    public static BrickMaker createBrickMaker() {
        if (instance == null) {
            instance = new BrickMaker();
        }
        return instance;
    }

    // --- Tải màn chơi ---
    public void makeLevel(int level) {
        // Xóa gạch màn cũ
        this.bricks.clear();

        // Lấy đường dẫn
        String path = readLevel(level);

        // Kiểm tra có tồn tại không
        if (path == null) {
            System.out.println("Không tìm thấy đường dẫn");
            return;
        }

        // Tải màn chơi
        loadFromFile(path);
    }

    // --- Trả về đường dẫn file ---
    public String readLevel(int level) {
        switch(level) {
            case 1: return "src/main/resources/level/level_1.txt";
            case 2: return "src/main/resources/level/level_2.txt";
            case 3: return "src/main/resources/level/level_3.txt";
            case 4: return "src/main/resources/level/level_4.txt";
            case 5: return "src/main/resources/level/level_5.txt";
            case 6: return "src/main/resources/level/level_6.txt";
            case 7: return "src/main/resources/level/level_7.txt";
            case 8: return "src/main/resources/level/level_8.txt";
            case 9: return "src/main/resources/level/level_9.txt";
            case 10: return "src/main/resources/level/level_10.txt";
            default: return null;
        }
    }

    // --- Đọc file tạo gạch ---
    public void loadFromFile(String level) {
        try (BufferedReader reader = new BufferedReader(new FileReader(level))) {
            String line;
            int i = 0;
            int j = 0;
            // --- Sử lí từng hàng ---
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                // --- Sử lí từng brick ---
                for (String part : parts) {
                    // --- Nếu là Customer Brick ---
                    if(part.length() > 2) {
                        String[] tmp = part.split(",");
                        if (tmp[0].trim().equals( "C")) {
                            int hitPoints = Integer.parseInt(tmp[1].trim());
                            String imagePath = CustomBrick.updateImageByHitPoints(hitPoints);
                            bricks.add(new CustomBrick(
                                    width * j + 100,
                                    length * i + 50,
                                    width, length,
                                    hitPoints, imagePath));
                        } else if (tmp[0].trim().equals( "P")) {
                            int power_up = Integer.parseInt(tmp[1].trim());
                            bricks.add(new PowerUpBrick(
                                    width * j + 100,
                                    length * i + 50,
                                    width,
                                    length,
                                    power_up,
                                    "src/main/resources/images/bricks/powerUpBrick.png"
                            ));
                        }
                    } else {
                        // --- Nếu gạch thường ---
                        int type = Integer.parseInt(part.trim());
                        switch (type) {
                            case 1:
                                bricks.add(new NormalBrick(
                                        width * j + 100,
                                        length * i + 50,
                                        width,
                                        length
                                ));
                                break;
                            case 2:
                                bricks.add(new StrongBrick(
                                        width * j + 100,
                                        length * i + 50,
                                        width,
                                        length
                                ));
                                break;
                            case 3:
                                bricks.add(new BoomBrick(
                                        width * j + 100,
                                        length * i + 50,
                                        width,
                                        length
                                ));
                                break;
                            case 4:
                                int power_up = (int)Math.random() % 5;
                                bricks.add(new PowerUpBrick(
                                        width * j + 100,
                                        length * i + 50,
                                        width,
                                        length,
                                        power_up,
                                        "src/main/resources/images/bricks/powerUpBrick.png"
                                ));
                            default: break; // giá trị khác (0) là ô trống
                        }
                    }
                    // --- Dịch sang cột tiếp theo ---
                    j++;

                    // Mỗi hàng có
                    if (j == 10) {
                        j = 0;
                        i++;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not exists");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Something went wrong");
            e.printStackTrace();
        }
    }

    // --- Kiểm tra xem level đã hoàn thành chưa ---
    public boolean levelComplete() {
        for (Brick brick : bricks) {
            if (!(brick instanceof StrongBrick)) {
                return false;
            }
        }
        return true;
    }

    // --- Getter & Setter ---
    public int getLevel() {
        return this.level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public List<Brick> getBricks() {
        return this.bricks;
    }
}
