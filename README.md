<img width="43" height="21" alt="2" src="https://github.com/user-attachments/assets/3d7299a4-bcd9-4fe6-9300-9e351381df96" /># SuperArkanoid  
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

| Tên Power Up | Tác dụng | Hình ảnh |  
|--------------|-----------|-----------|  
| BallPowerUp(abstract) | kế thừa từ lớp PowerUp, là lớp giúp khởi tạo các Power Up dành riêng cho bóng. | |  
| BigBallPowerUp | tăng size quả bóng lên. | <img width="128" height="128" alt="BigBallPowerUp" src="https://github.com/user-attachments/assets/763131a0-80a8-4e1f-a68b-bf75f8b99cad" /> |  
| FastBallPowerUp | giúp quả bóng tăng vận tốc trong 1 thời gian ngắn. | <img width="128" height="128" alt="FastBallPowerUp" src="https://github.com/user-attachments/assets/a8cc553d-a2ef-47bf-ad1f-293d690c4af8" /> |  
| MultipleBallPowerUp | tạo thêm 2 quả bóng phụ, tồn tại cho đến khi bị bay xuống dưới màn hình. |<img width="128" height="128" alt="MultipleBallPowerUp" src="https://github.com/user-attachments/assets/f80ee389-1a50-4c49-8dcd-d03068d67d47" /> |  


3.2. Brick:  
| Tên các loại Brick | Tác dụng | Máu | Ảnh |  
|------------------|-------------|------------|------------|  
| Brick | kế thừa từ class GameObject, là class gồm các chức năng cơ bản của gạch | null | |  
| NormalBrick | là class kế thừa trực tiếp từ Brick, tạo ra 1 viên gạch bình thường. | 1 | <img width="43" height="21" alt="normalBrick" src="https://github.com/user-attachments/assets/83792fd7-f369-4884-92e6-6491ed05874d" /> |  
| StrongBrick | class tạo ra 1 viên gạch không thể bị phá hủy. | -1 | <img width="43" height="21" alt="strongBrick" src="https://github.com/user-attachments/assets/9d2476f7-4863-4c7e-b665-f2bba5b42387" /> |  
| CustomBrick | class dùng để tạo ra các viên gạch có nhiều hơn 1 máu. | 1, 2, 3, 4, 5 |<img width="43" height="21" alt="normalBrick" src="https://github.com/user-attachments/assets/147c1c63-6d20-4d62-b011-9d7072ec3000" /><img width="43" height="21" alt="2" src="https://github.com/user-attachments/assets/e0d09f43-b559-4048-8b41-869187d15c6d" /><img width="43" height="21" alt="3" src="https://github.com/user-attachments/assets/c966ec78-03ab-484e-9a33-89c4efd98459" /><img width="43" height="21" alt="4" src="https://github.com/user-attachments/assets/b26d31dd-bb47-4cca-ae9d-fe5de7f75e8a" /><img width="43" height="21" alt="5" src="https://github.com/user-attachments/assets/5f331eb7-804f-434a-8238-793cf4c570c1" /> |  
| BoomBrick | là viên gạch khi bị phá sẽ phát nổ, trừ máu của những viên gạch xung quanh. | 1 | <img width="43" height="21" alt="boomBrick" src="https://github.com/user-attachments/assets/f427b0ef-70a3-47e5-8b23-eb286ec1ddc5" /> |  
| PowerUpBrick | class tạo ra các viên gạch rơi ra PowerUp khi phá vỡ. | 1 | |  

3.3. Paddle:
   - Paddle: kế thừa từ MovableObject, là nơi để đỡ gạch.
   - Các PowerUp của Paddle:

| Tên Power Up | Tác dụng | Hình ảnh|  
|--------------|-----------|----------|  
| PaddlePowerUp(abstract) | nơi giúp tạo ra các PowerUp của paddle. | |  
| ExpandPaddlePowerUp | giúp paddle to ra trong 1 khoảng thời gian |<img width="128" height="128" alt="ExpandPaddlePowerUp" src="https://github.com/user-attachments/assets/603021b2-4aeb-4ada-895c-cf64542e0270" /> |  
| FastPaddlePowerUp | giúp tăng tốc độ di chuyển của paddle. |  <img width="128" height="128" alt="FastPaddlePowerUp" src="https://github.com/user-attachments/assets/092b0c6f-24dc-4bea-9860-bf0e4e5d3199" /> |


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
| Vũ Hải Linh | Thành viên | Xử lí load hình ảnh game object(GameObject), logic di chuyển(MovableObject), Power Up | 24% |  
| Phạm Đức Hùng | Thành viên | Ball, Paddle, hiệu ứng nổ cho Brick, JUnit, Video demo | 24% |  
| Nguyễn Duy Đức Minh | Thành viên | tạo dựng và load map(BrickMaker), Brick và các loại brick chuyên dụng, README | 24% |  
