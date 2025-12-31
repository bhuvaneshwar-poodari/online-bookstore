package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bittercode.model.UserRole;
import com.bittercode.util.StoreUtil;

public class AboutServlet extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        if (StoreUtil.isLoggedIn(UserRole.CUSTOMER, req.getSession())) {

            RequestDispatcher rd = req.getRequestDispatcher("CustomerHome.html");
            rd.include(req, res);
            StoreUtil.setActiveTab(pw, "about");

            printAboutContent(pw);

        } else if (StoreUtil.isLoggedIn(UserRole.SELLER, req.getSession())) {

            RequestDispatcher rd = req.getRequestDispatcher("SellerHome.html");
            rd.include(req, res);
            StoreUtil.setActiveTab(pw, "about");

            printAboutContent(pw);

        } else {
            RequestDispatcher rd = req.getRequestDispatcher("login.html");
            rd.include(req, res);
            pw.println("<table class='tab'><tr><td>Please Login First to Continue!!</td></tr></table>");
        }
    }

    // ✅ About page HTML (single place)
 // ✅ About page HTML (single place)
    private void printAboutContent(PrintWriter pw) {

        // link external CSS (only this page loads it)
        pw.println("<link rel='stylesheet' href='about.css'>");

        pw.println(
            "<div class='about-container'>"

          + "<h1 class='about-title'>About Online Book Store</h1>"

          + "<p class='about-desc'>"
          + "The Online Book Store is a web-based application developed using Java Servlets "
          + "and JSP concepts. It allows customers to browse books, place orders, and manage "
          + "purchases, while sellers can add and manage books."
          + "</p>"

          + "<h2 class='section-title'>Why Shop With Us</h2>"

          + "<ul class='tech-list'>"
          + "<li>Easy and convenient online book shopping</li>"
          + "<li>Simple navigation and clean user interface</li>"
          + "<li>Secure and reliable purchase process</li>"
          + "<li>Wide collection of books across categories</li>"
          + "<li>Quick access to cart and order details</li>"
          + "</ul>"

          + "<p class='about-footer'>"
          + "Developed by Bhuvaneshwar Poodari during the Java Full Stack Development Course."
          + "</p>"


          + "</div>"
        );
    }
}