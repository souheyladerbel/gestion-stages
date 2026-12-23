// Interface CSR : charge les donnees depuis l'API REST et les affiche dynamiquement
document.addEventListener("DOMContentLoaded", function () {

    // 1) Statistiques des stages par statut
    fetch("/api/statistiques")
        .then(function (r) { return r.json(); })
        .then(function (stats) {
            var zone = document.getElementById("stats");
            zone.innerHTML = "";
            Object.keys(stats).forEach(function (cle) {
                var col = document.createElement("div");
                col.className = "col-md-3";
                col.innerHTML =
                    '<div class="panel panel-info">' +
                    '  <div class="panel-heading">' + cle + '</div>' +
                    '  <div class="panel-body" style="font-size:26px;">' + stats[cle] + '</div>' +
                    '</div>';
                zone.appendChild(col);
            });
        })
        .catch(function () {
            document.getElementById("stats").innerHTML =
                '<p class="text-danger">Erreur de chargement des statistiques.</p>';
        });

    // 2) Liste des stages
    fetch("/api/stages")
        .then(function (r) { return r.json(); })
        .then(function (stages) {
            var corps = document.getElementById("stages-body");
            corps.innerHTML = "";
            if (stages.length === 0) {
                corps.innerHTML = '<tr><td colspan="6" class="text-center">Aucun stage.</td></tr>';
                return;
            }
            stages.forEach(function (s) {
                var tr = document.createElement("tr");
                tr.innerHTML =
                    "<td>" + (s.sujet || "") + "</td>" +
                    "<td>" + (s.etudiant || "-") + "</td>" +
                    "<td>" + (s.entreprise || "-") + "</td>" +
                    "<td>" + (s.encadrant || "-") + "</td>" +
                    '<td><span class="label label-default">' + (s.statut || "") + "</span></td>" +
                    "<td>" + s.nbEtapes + "</td>";
                corps.appendChild(tr);
            });
        })
        .catch(function () {
            document.getElementById("stages-body").innerHTML =
                '<tr><td colspan="6" class="text-danger">Erreur de chargement des stages.</td></tr>';
        });
});
