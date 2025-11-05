# SuperArkanoid  
#### Một tựa game đơn giản nhưng không kém phần thách thức, lấy cảm hứng từ tựa game Arkanoid, **SuperArkanoid**!!!  
<img width="792" height="582" alt="image" src="https://github.com/user-attachments/assets/3623e847-3db7-46d1-830f-a09a7fc3a902" />  

[Video Demo](http://drive.google.com/file/d/1lC0GDvn-dvLgaAKJY99racojl4ML1WJB/view)  

---  

## Sơ lược về dự án:
 - Gồm nhiều màn chơi với các thiết kế thông minh, thú vị.
 - Tạo ra với đa dạng các loại gạch và các Power Up thú vị, mang đến một trải nghiệm chơi vô cùng hấp dẫn.
 - Gameplay quấn hút, nhịp đồ vừa phải.

---  

## Sơ đồ dự án:  

<img width="3134" height="6676" alt="image" src="https://github.com/user-attachments/assets/b6290e6a-88d3-4788-991a-d12ae67262aa" />  

---  

## Các chi tiết cụ thể về dự án:  
### 1. Core:
 - Main: khởi tạo nên phần khung, gọi các class thiết yếu để bắt đầu game.
 - GameManager: khởi tạo, kiểm tra trạng thái của các entities, phụ trách phần update game. Là nơi xử lí phần lớn code của game.
 - Renderer: nơi xử lí các đồ họa, hoạt ảnh của game bằng JPanel.
 - GameState(enum): nơi lưu trữ trạng thái của game (MENU, RUNNING).
### 2. UI:
 - MenuPanel: hiển thị và xử lí các thao tác trên Menu.
 - InputHandler: xử lí các xữ liệu nhập vào (click chuột, nhập từ bàn phím, ...).
 - MenuState(enum): nơi chứa các trạng thái của Menu (MAIN, LEVEL_SETTING, ...).
### 3. Entities:
 - GameObject(abstract): class tạo khung cho các Object trong game.
 - MovableObject(abstract): kế thừa từ class GameObject, dùng để xử lí riêng cho các vật thể di chuyển.
 - PowerUp(abstract): kế thừa từ lớp MovableObject, dùng để tạo dựng nên các Power Up cho các vật thể trong game.
 - Explosion: tạo hiệu ứng nổ khi phá gạch.  

3.1. Ball:
 - Ball: kế thừa từ lớp MovableObject, là vật thể chính của game.
 - Các Power Up của Ball:
   - BallPowerUp(abstract): kế thừa từ lớp PowerUp, là lớp giúp khởi tạo các Power Up dành riêng cho bóng.
   - BigBallPowerUp: tăng size quả bóng lên.
   - FastBallPowerUp: giúp quả bóng tăng vận tốc trong 1 thời gian ngắn.
   - MultipleBallPowerUp: tạo thêm 2 quả bóng phụ, tồn tại cho đến khi bị bay xuống dưới màn hình.

3.2. Brick:
   - Brick: kế thừa từ class GameObject, là class gồm các chức năng cơ bản của gạch.
   - NormalBrick: là class kế thừa trực tiếp từ Brick, tạo ra 1 viên gạch bình thường.
   - StrongBrick: class tạo ra 1 viên gạch không thể bị phá hủy.
   - CustomBrick: class dùng để tạo ra các viên gạch có nhiều hơn 1 máu.
   - PowerUpBrick: class tạo ra các viên gạch rơi ra PowerUp khi phá vỡ.
   - BoomBrick: là viên gạch khi bị phá sẽ phát nổ, trừ máu của những viên gạch xung quanh.

3.3. Paddle:
   - Paddle: kế thừa từ MovableObject, là nơi để đỡ gạch.
   - Các PowerUp của Paddle:
     - PaddlePowerUp(abstract): nơi giúp tạo ra các PowerUp của paddle.
     - ExpandPaddlePowerUp: giúp paddle to ra trong 1 khoảng thời gian.
     - FastPaddlePowerUp: giúp tăng tốc độ di chuyển của paddle.  

### 4. Physics:
 - Collision<interface>: viết ra hàm để truyền vào các hàm của MovableObject.  

### 5.Utilities:
 - FontMaker: giúp kiểm soát font chữ được dùng trong các văn bản trong game.
 - SoundManager: kiểm tra đường dẫn và phát nhạc.
 - BrickMaker: đọc đường dẫn file và tạo ra các map.  

### 6. JUnit:
 - Check va chạm của bóng với gạch, bóng với paddle, bóng với khung, ...  

## Các design pattern được dùng:
 - Singleton: BrickMaker.  

## Các thành viên trong nhóm: 
|Tên thành viên | Vai trò | Phụ trách | Đóng góp |  
|--------|--------|--------|--------|
|Trần Nhật Hưng | Leader | Phân chia công việc, merge code, thiết kế UI/UX, xử lí logic game (GameManager, MenuPanel, Renderer, Main) | 28% |  
| Vũ Hải Linh | Thành viên | PowerUp, BallPowerUp, FastBallPowerUp, BigBallPowerUp, MultipleBallPowerUp, PaddlePowerUp, ExpandPaddlePowerUp, FastPaddlePowerUp, GameObject, MovableObject | 24% |  
| Phạm Đức Hùng | Thành viên | Ball, Paddle, hiệu ứng nổ cho Brick, JUnit, Video demo | 24% |  
| Nguyễn Duy Đức Minh | Thành viên | BrickMaker, Brick, NormalBrick, StrongBrick, CustomBrick, BoomBrick, PowerUpBrick, README | 24% |  
