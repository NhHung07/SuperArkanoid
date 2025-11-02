package main.java.main.entities;

import java.util.List;

import main.java.main.utils.BrickMaker;

public class BoomBrick extends Brick {
    // --- Constructor ---
    public BoomBrick(int x, int y, int width, int height) {
        super(x, y, width, height, 1, "src/main/resources/images/bricks/boomBrick.png");
    }

    // --- Kiểm tra xem viên gạch đã bị phá hủy chưa ---
    @Override
    public boolean isDestroyed() {
        if (this.hitPoints <= 0) {
            return true;
        }
        return false;
    }

    /*@Override
    public void deathSound() {
        this.sound.playSound("add later", false);
    }*/

    // --- Sử lý hiệu ứng nổ ---
    public static void exploded(List<Brick> list, int x, int y) {
        // Danh sách tạm để chứa các viên gạch bị phá
        List<Brick> toRemove = new java.util.ArrayList<>();

        // Danh sách vị trí (tọa độ) các BoomBrick khác bị nổ theo để xử lý nổ dây chuyền
        List<int[]> boomCenters = new java.util.ArrayList<>();

        // Duyệt qua toàn bộ danh sách gạch
        for (Brick b : list) {
            // Nếu gạch nằm trong vùng 1 ô quanh tâm vụ nổ
            if (Math.abs(b.getX() - x) <= BrickMaker.width
                    && Math.abs(b.getY() - y) <= BrickMaker.length) {
                // Gây 1 hit damage lên viên gạch đó
                b.takeHit();

                if (b.isDestroyed()) {
                    // Đánh dấu để xóa
                    toRemove.add(b);
                    if (b instanceof BoomBrick) {
                        // Nếu là BoomBrick → sẽ nổ dây chuyền
                        boomCenters.add(new int[]{b.getX(), b.getY()});
                    }
                }
            }
        }

        // Xóa toàn bộ gạch đã bị phá ra khỏi danh sách sau khi duyệt xong
        if (!toRemove.isEmpty()) {
            list.removeAll(toRemove);
            System.out.println("Explosion removed: " + toRemove.size());
        }

        // Gây nổ tiếp cho các BoomBrick bị ảnh hưởng
        if (!boomCenters.isEmpty()) {
            for (int[] center : boomCenters) {
                // Gọi đệ quy – mỗi BoomBrick bị nổ sẽ tạo ra vụ nổ mới
                exploded(list, center[0], center[1]);
            }
            System.out.println("Chain explosions triggered: " + boomCenters.size());
        }
    }

    // --- Kiểm tra xem gạch hiện tại có đúng tại tọa độ ---
    @Override
    public boolean checkCoordinate(int x, int y) {
        return Double.compare(x, this.getX()) == 0
            && Double.compare(y, this.getY()) == 0;  
    }
}