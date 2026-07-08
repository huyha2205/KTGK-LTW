package util;

import javax.servlet.http.HttpServletRequest;

public class RedirectUtil {

    // Xây dựng URL redirect đúng cho cả 2 trường hợp:
    // 1. Chạy trực tiếp localhost:8080 (không qua proxy)
    // 2. Chạy qua domain public của GitHub Codespaces (có proxy, có X-Forwarded-Host/Proto)
    public static String buildUrl(HttpServletRequest request, String path) {

        String host = request.getHeader("X-Forwarded-Host");
        String proto = request.getHeader("X-Forwarded-Proto");

        if (host != null && proto != null) {
            // Đang chạy qua Codespaces (hoặc proxy khác) -> dùng domain public, KHONG kem port
            return proto + "://" + host + "/" + path;
        } else {
            // Đang chạy localhost trực tiếp -> dùng redirect tương đối bình thường
            return path;
        }
    }
}