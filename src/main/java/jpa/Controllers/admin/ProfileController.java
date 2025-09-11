package jpa.Controllers.admin;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import jpa.entity.Users;
import jpa.services.UserService;
import jpa.services.Impl.UserServiceImpl;

@WebServlet("/profile")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
        maxFileSize = 1024 * 1024 * 10,                // 10MB
        maxRequestSize = 1024 * 1024 * 50)             // 50MB
public class ProfileController extends HttpServlet {
	 private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Users user = userService.getUser(1L); 
        req.setAttribute("user", user);
        req.getRequestDispatcher("/views/web/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String fullname = req.getParameter("fullname");
        String phone = req.getParameter("phone");

        Users user = userService.getUser(1L);
        user.setFullname(fullname);
        user.setPhone(phone);

        Part imagePart = req.getPart("imageFile");
        if (imagePart != null && imagePart.getSize() > 0) {
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            String fileName = new File(imagePart.getSubmittedFileName()).getName();
            String filePath = uploadPath + File.separator + fileName;
            imagePart.write(filePath);

            user.setImage("uploads/" + fileName);
        }

        userService.updateUser(user);
        resp.sendRedirect(req.getContextPath() + "/web/profile");
    }
}
