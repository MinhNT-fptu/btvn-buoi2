package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "calculate", urlPatterns = {"/calculate"})
public class calculate extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String num1_raw = request.getParameter("num1");
        String num2_raw = request.getParameter("num2");
        String pheptinh = request.getParameter("pheptinh");

        double result = 0;
        String error = "";
        try {
            Double num1 = Double.parseDouble(num1_raw);
            Double num2 = Double.parseDouble(num2_raw);
            switch (pheptinh) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        error = "Không thể chia cho 0";
                    }
                    break;
                default:
                    error = "Vui lòng chọn phép tính hợp lệ";
            }
        } catch (NumberFormatException e) {
            error = "Giá trị nhập không hợp lệ (chỉ được nhập số)";
        }
        request.setAttribute("result", result);
        request.setAttribute("error", error);
        request.getRequestDispatcher("index.jsp").forward(request, response);// chỉ cần response 1 lần thôi
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

}
