package com.example.ex01;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "CheckoutServlet", value = "/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy Session hiện tại (tham số false = không tự tạo session mới nếu chưa có)
        HttpSession session = request.getSession(false);

        List<String> cart = null;
        if (session != null) {
            @SuppressWarnings("unchecked")
            List<String> tempCart = (List<String>) session.getAttribute("myCart");
            cart = tempCart;
        }

        // Kiểm tra giỏ hàng và tạo thông báo
        String message;
        if (cart == null || cart.isEmpty()) {
            message = "Giỏ hàng của bạn đang trống!";
        } else {
            message = "Bạn có " + cart.size() + " sản phẩm.";
        }

        // Đính kèm thông báo vào request để đẩy sang file giao diện JSP
        request.setAttribute("message", message);

        // Chuyển tiếp (forward) sang trang giao diện
        // Lưu ý: Bạn cần tạo file checkout-page.jsp trong thư mục src/main/webapp/
        request.getRequestDispatcher("/checkout-page.jsp").forward(request, response);
    }
}