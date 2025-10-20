package main.utils;

import main.entities.Brick;
import main.entities.NormalBrick;
import main.entities.CustomBrick;
import main.entities.StrongBrick;

import java.util.List;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class BrickMaker {
    public final static int width = 60;
    public final static int length = 50;
    private int level;
    private String levelPath;
    private List<Brick> bricks;

    public BrickMaker() {
        this.level = 1;
        this.bricks = new ArrayList<>();
        this.levelPath = readLevel(level);
        MakeLevel(levelPath);
    }

    public String readLevel(int level) {
        switch(level) {
            case 1: return "src/resources/level/level_1.txt";
            case 2: return "src/resources/level/level_2.txt";
            default: return null;
        }
    }

    public void MakeLevel(String level) {
        try (BufferedReader reader = new BufferedReader(new FileReader(level))) {
            String line;
            int i = 0;
            int j = 0;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                for (String part : parts) {
                    if(part.length() > 2) {
                        String[] tmp = part.split(",");
                        int hitPoints = Integer.parseInt(tmp[1].trim());
                        bricks.add(new CustomBrick(
                                    width * j + 100,
                                    length * i + 50,
                                    width, length, 
                                    hitPoints,
                                    ""));
                    } else {
                        int type = Integer.parseInt(part.trim());
                        switch (type) {
                            case 1:
                                bricks.add(new NormalBrick(
                                width * j + 100,
                                length * i + 50,
                                width,
                                length,
                                "src/resources/images/bricks/normalBrick.png"
                                ));
                                break;
                            case 2:
                                bricks.add(new StrongBrick(
                                width * j + 100,
                                length * i + 50,
                                width,
                                length,
                                "src/resources/images/bricks/strongBrick.png"
                                ));
                                break;
                            default: break;
                        }
                    }
                    j++;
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

    public boolean levelComplete() {
        for (Brick brick : bricks) {
            if (!(brick instanceof StrongBrick)) {
                return false;
            }
        }
        return true;
    }

    public void removeStrongBrick() {
        for (int i = 0; i < bricks.size(); i++) {
            if (bricks.get(i) instanceof StrongBrick) {
                bricks.remove(i);
            }
        }
    }

    public void nextLevel() {
        this.removeStrongBrick();
        this.levelPath = this.readLevel(++this.level);
        this.MakeLevel(levelPath);
    }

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