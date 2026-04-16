package com.example.ex01;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "AddToCartServlet", value = "/add-to-cart")
public class AddToCartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String productId = request.getParameter("productId");

        // Lấy Session hiện tại của người dùng (nếu chưa có sẽ tự động tạo mới)
        HttpSession session = request.getSession();

        // Lấy giỏ hàng từ session ra
        @SuppressWarnings("unchecked")
        List<String> cart = (List<String>) session.getAttribute("myCart");

        // Nếu giỏ chưa tồn tại thì khởi tạo giỏ mới
        if (cart == null) {
            cart = new ArrayList<>();
        }

        // Thêm sản phẩm vào giỏ
        if (productId != null && !productId.trim().isEmpty()) {
            cart.add(productId);
        }

        // Cất giỏ hàng đã cập nhật lại vào session
        session.setAttribute("myCart", cart);

        // Chuyển hướng sang trang thanh toán (redirect)
        response.sendRedirect(request.getContextPath() + "/checkout");
    }
}