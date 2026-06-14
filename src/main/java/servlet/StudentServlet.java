package servlet;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

// Un seul servlet gère tout : /etudiants
// Le paramètre "action" indique ce qu'on veut faire
@WebServlet("/etudiants")
public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAOImpl();

    // ── GET : afficher une page ──────────────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "liste";

        switch (action) {

            case "liste":
                // Charger tous les étudiants et aller sur la page liste
                req.setAttribute("etudiants", dao.getAll());
                req.getRequestDispatcher("/liste.jsp").forward(req, resp);
                break;

            case "formulaireAjout":
                // Afficher le formulaire d'ajout vide
                req.getRequestDispatcher("/formulaire.jsp").forward(req, resp);
                break;

            case "formulaireModif":
                // Charger l'étudiant et afficher le formulaire pré-rempli
                long id = Long.parseLong(req.getParameter("id"));
                req.setAttribute("etudiant", dao.getById(id));
                req.getRequestDispatcher("/formulaire.jsp").forward(req, resp);
                break;

            case "supprimer":
                // Supprimer et retourner à la liste
                dao.delete(Long.parseLong(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/etudiants");
                break;

            default:
                resp.sendRedirect(req.getContextPath() + "/etudiants");
        }
    }

    // ── POST : traiter un formulaire soumis ──────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        String name   = req.getParameter("name");
        String email  = req.getParameter("email");
        String course = req.getParameter("course");

        if ("ajouter".equals(action)) {
            dao.add(new Student(0, name, email, course));

        } else if ("modifier".equals(action)) {
            long id = Long.parseLong(req.getParameter("id"));
            dao.update(new Student(id, name, email, course));
        }

        // Après ajout ou modif → retour à la liste
        resp.sendRedirect(req.getContextPath() + "/etudiants");
    }
}
