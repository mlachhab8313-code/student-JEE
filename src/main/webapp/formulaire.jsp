<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Student" %>
<%
    Student etudiant = (Student) request.getAttribute("etudiant");
    boolean isModif  = (etudiant != null);
%>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8"/>
  <title><%= isModif ? "Modifier" : "Ajouter" %> un étudiant</title>
  <style>
    body       { font-family: Arial, sans-serif; margin: 30px; background: #f4f4f4; }
    h1         { color: #333; }
    .carte     { background: white; padding: 25px; max-width: 450px;
                 border-radius: 6px; border: 1px solid #ddd; }
    label      { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
    input[type="text"], input[type="email"] {
                 width: 100%; padding: 8px; margin-bottom: 15px;
                 border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
    .btn       { padding: 9px 18px; border: none; border-radius: 4px;
                 cursor: pointer; font-size: 14px; text-decoration: none; }
    .btn-valider{ background: #4a90d9; color: white; }
    .btn-retour { background: #aaa; color: white; margin-left: 10px; }
  </style>
</head>
<body>

  <h1><%= isModif ? "✏ Modifier" : "➕ Ajouter" %> un étudiant</h1>

  <div class="carte">
    <form action="etudiants" method="post">

      <% if (isModif) { %>
        <input type="hidden" name="action" value="modifier"/>
        <input type="hidden" name="id"     value="<%= etudiant.getId() %>"/>
      <% } else { %>
        <input type="hidden" name="action" value="ajouter"/>
      <% } %>

      <label>Nom :</label>
      <input type="text" name="name"
             value="<%= isModif ? etudiant.getName() : "" %>"
             placeholder="Nom complet" required/>

      <label>Email :</label>
      <input type="email" name="email"
             value="<%= isModif ? etudiant.getEmail() : "" %>"
             placeholder="adresse@email.com" required/>

      <label>Filière :</label>
      <input type="text" name="course"
             value="<%= isModif ? etudiant.getCourse() : "" %>"
             placeholder="Ex : Informatique" required/>

      <button type="submit" class="btn btn-valider">
        <%= isModif ? "Mettre à jour" : "Enregistrer" %>
      </button>
      <a href="etudiants" class="btn btn-retour">Annuler</a>

    </form>
  </div>

</body>
</html>
