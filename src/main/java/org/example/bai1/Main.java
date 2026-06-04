package org.example.bai1;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        TokenService tokenService = new TokenService();

        String token = tokenService.generateAccessToken("admin");

        System.out.println("Token: " + token);

        // kiểm tra ngay lập tức (phải true)
        System.out.println("Validate ngay: " +
                tokenService.validateToken(token));

        // giả lập đợi 2 giây (vẫn còn hiệu lực)
        Thread.sleep(2000);

        System.out.println("Validate sau 2s: " +
                tokenService.validateToken(token));

        // KHÔNG sleep 15 phút vì quá lâu,
        // chỉ mô phỏng logic:
        System.out.println("Token sẽ hết hạn sau 15 phút theo cấu hình TimeUnit.MINUTES.toMillis(15)");
    }
}
