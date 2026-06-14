<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Student, java.util.List" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8"/>
  <title>Liste des étudiants</title>
  <style>
    body        { font-family: Arial, sans-serif; margin: 30px; background: #f4f4f4; }
    h1          { color: #333; }
    table       { width: 100%; border-collapse: collapse; background: white; }
    th, td      { border: 1px solid #ccc; padding: 10px; text-align: left; }
    th          { background: #4a90d9; color: white; }
    tr:nth-child(even) { background: #f9f9f9; }
    .btn        { padding: 6px 12px; text-decoration: none; border-radius: 4px; font-size: 13px; }
    .btn-ajouter{ background: #28a745; color: white; display: inline-block; margin-bottom: 15px; }
    .btn-modif  { background: #ffc107; color: #333; }
    .btn-suppr  { background: #dc3545; color: white; }
    .vide       { text-align: center; padding: 20px; color: #888; }
  </style>
</head>
<body>

                        <h1> Gestion des Étudiants </h1>

  <a href="etudiants?action=formulaireAjout" class="btn btn-ajouter">+ Ajouter un étudiant</a>

  <table>
    <thead>
      <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Email</th>
        <th>Filière</th>
        <th>Actions</th>
      </tr>
    </thead>
    <tbody>
<%
    List<Student> etudiants = (List<Student>) request.getAttribute("etudiants");
    if (etudiants == null || etudiants.isEmpty()) {
%>
      <tr><td colspan="5" class="vide">Aucun étudiant enregistré.</td></tr>
<%
    } else {
        for (Student e : etudiants) {
%>
      <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getName() %></td>
        <td><%= e.getEmail() %></td>
        <td><%= e.getCourse() %></td>
        <td>
          <a href="etudiants?action=formulaireModif&id=<%= e.getId() %>" class="btn btn-modif">✏ Modifier</a>
          &nbsp;
          <a href="etudiants?action=supprimer&id=<%= e.getId() %>" class="btn btn-suppr"
             onclick="return confirm('Supprimer cet étudiant ?')">✕ Supprimer</a>
        </td>
      </tr>
<%
        }
    }
%>
    </tbody>
  </table>

</body>
</html>
