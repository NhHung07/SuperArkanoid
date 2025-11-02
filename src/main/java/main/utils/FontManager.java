package main.java.main.utils;

import java.awt.*;
import java.io.IOException;
import java.io.File;

public class FontManager {
    private static Font customerFont;

    public static Font getCustomerFont(float size) {
        if (customerFont == null) {
            try {
                customerFont = Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/fonts/font.ttf"));
            } catch (IOException | FontFormatException e) {
                e.printStackTrace();
                customerFont = new Font("Arial", Font.BOLD, (int) size);
            }
        }
        return customerFont.deriveFont(size);
    }
}
