package main;

public class StyleResources {

    // --- JS ENGINE UNIVERSALE (INVARIATO) ---
    public static final String JS_ENGINE = 
        "function GeneraSeAvessi() {\n" +
        "    if (typeof tableIncrociTeams === 'undefined') return;\n" +
        "    var container = document.getElementById('report_container');\n" +
        "    if (!container) return;\n" +
        "    var i, j, stile;\n" +
        "    var media = new Array(); var nomitassodisfiga = new Array(); var calendariokiller = new Array(); var nomicalendario = new Array();\n" +
        "    for (i = 0; i < tableIncrociTeams.length; i++) {\n" +
        "        media[i] = 0; calendariokiller[i] = 0;\n" +
        "        nomitassodisfiga[i] = tableIncrociTeams[i]; nomicalendario[i] = tableIncrociTeams[i];\n" +
        "        for (j = 0; j < tableIncrociTeams.length; j++) {\n" +
        "            if(i==j) continue;\n" +
        "            media[i] += tableIncroci[i][j]; calendariokiller[i] += tableIncroci[j][i];\n" +
        "        }\n" +
        "        media[i] = tableIncroci[i][i] - (media[i] / (tableIncrociTeams.length - 1));\n" +
        "        calendariokiller[i] = calendariokiller[i] / (tableIncrociTeams.length - 1);\n" +
        "    }\n" +
        "    var html = '<div class=\"table-responsive\"><table class=\"ClassTabellaincroci\">';\n" +
        "    html += '<thead class=\"rigaintestazione\"><tr><th>Squadre</th><th colspan=\"' + tableIncrociTeams.length + '\">Punti con il calendario di...</th></tr></thead>';\n" +
        "    html += '<tbody><tr class=\"rigasquadre\"><td></td>';\n" +
        "    for (i = 0; i < tableIncrociTeams.length; i++) html += '<td class=\"header-name\">' + tableIncrociTeams[i] + '</td>';\n" +
        "    html += '</tr>';\n" +
        "    for (i = 0; i < tableIncrociTeams.length; i++) {\n" +
        "        var rowClass = (i % 2 === 0) ? 'rigaincrocipari' : 'rigaincrocidispari';\n" +
        "        html += '<tr class=\"' + rowClass + '\"><td class=\"cellasquadra\">' + tableIncrociTeams[i] + '</td>';\n" +
        "        for (j = 0; j < tableIncrociTeams.length; j++) {\n" +
        "            var pts = tableIncroci[i][j]; var selfPts = tableIncroci[i][i];\n" +
        "            if (i == j) stile = \"t-xxsNero\"; else if (pts > selfPts) stile = \"t-xxsVerde\"; else if (pts < selfPts) stile = \"t-xxsRosso\"; else stile = \"t-xxsGiallo\";\n" +
        "            html += '<td class=\"' + stile + '\">' + pts + '</td>';\n" +
        "        }\n" +
        "        html += '</tr>';\n" +
        "    }\n" +
        "    html += '</tbody></table></div>';\n" +
        "    \n" +
        "    // --- LEGENDA E STATISTICHE (TABELLARE PER TUTTI) ---\n" +
        "    var isMaelstrom = document.body.className.indexOf('maelstrom') > -1;\n" +
        "    var usePills = !isMaelstrom;\n" +
        "    \n" +
        "    var thClass = isMaelstrom ? 'riga-blu-cx' : 'avulsa-header';\n" +
        "    var subThClass = isMaelstrom ? 'riga-orange-cx' : 'riga-orange-cx';\n" +
        "    \n" +
        "    html += '<br><h2 class=\"titletext legenda-title\">Legenda del Se avessi avuto...</h2>';\n" +
        "    html += '<div class=\"table-responsive\"><table class=\"ClassEl\" border=\"1\">';\n" +
        "    \n" +
        "    html += '<tr class=\"'+thClass+'\"><th colspan=\"2\">Squadra pi\\u00F9 fortunata nell\\'assegnazione del calendario</th></tr>';\n" +
        "    html += '<tr class=\"'+subThClass+'\"><th colspan=\"2\">E\\' la squadra che ha il pi\\u00F9 grosso scostamento positivo dalla media dei punti ottenuti con tutti i calendari possibili</th></tr>';\n" +
        "    html += buildLegendRow(media, nomitassodisfiga, true, usePills, isMaelstrom);\n" +
        "    \n" +
        "    html += '<tr class=\"'+thClass+'\"><th colspan=\"2\">Squadra pi\\u00F9 sfortunata nell\\'assegnazione calendario</th></tr>';\n" +
        "    html += '<tr class=\"'+subThClass+'\"><th colspan=\"2\">E\\' la squadra che ha il pi\\u00F9 grosso scostamento negativo dalla media dei punti ottenuti con tutti i calendari possibili</th></tr>';\n" +
        "    html += buildLegendRow(media, nomitassodisfiga, false, usePills, isMaelstrom);\n" +
        "    \n" +
        "    html += '<tr class=\"'+thClass+'\"><th colspan=\"2\">Calendario pi\\u00F9 facile in assoluto</th></tr>';\n" +
        "    html += '<tr class=\"'+subThClass+'\"><th colspan=\"2\">Sommando i punti che tutte le squadre avrebbero ottenuto con un dato calendario e facendone la media \\u00E8 il calendario che garantisce la media maggiore</th></tr>';\n" +
        "    html += buildLegendRow(calendariokiller, nomicalendario, true, usePills, isMaelstrom);\n" +
        "    \n" +
        "    html += '<tr class=\"'+thClass+'\"><th colspan=\"2\">Calendario pi\\u00F9 difficile in assoluto</th></tr>';\n" +
        "    html += '<tr class=\"'+subThClass+'\"><th colspan=\"2\">Sommando i punti che tutte le squadre avrebbero ottenuto con un dato calendario e facendone la media \\u00E8 il calendario che garantisce la media minore</th></tr>';\n" +
        "    html += buildLegendRow(calendariokiller, nomicalendario, false, usePills, isMaelstrom);\n" +
        "    \n" +
        "    html += '</table></div>';\n" +
        "    container.innerHTML = html;\n" +
        "}\n" +
        "\n" +
        "function buildLegendRow(valArr, nameArr, checkTop, usePills, isMaelstrom) {\n" +
        "    var arr = []; for(var i=0; i<valArr.length; i++) arr.push({n: nameArr[i], v: valArr[i]});\n" +
        "    arr.sort((a,b) => a.v - b.v);\n" +
        "    var targetVal = checkTop ? arr[arr.length-1].v : arr[0].v;\n" +
        "    var html = '';\n" +
        "    for(var k=0; k<arr.length; k++) {\n" +
        "        if(Math.abs(arr[k].v - targetVal) < 0.01) {\n" +
        "           var nameCell = usePills ? '<span class=\"pill ' + (checkTop?'pill-green':'pill-red') + '\">' + arr[k].n + '</span>' : arr[k].n;\n" +
        "           var nameStyle = isMaelstrom ? 'text-align:center !important; width:50%; background-color:#efefef;' : 'text-align:center; background:#fff; width:50%;';\n" +
        "           var borderCol = isMaelstrom ? '#003366' : '#ddd';\n" +
        "           var valStyle = 'text-align:center; background:#fff; border:1px solid ' + borderCol + ';';\n" +
        "           html += '<tr class=\"rigaincrociopari\"><td class=\"cellasquadra\" style=\"' + nameStyle + '\">' + nameCell + '</td><td class=\"t-xxsNero\" style=\"' + valStyle + '\">' + arr[k].v.toFixed(2) + '</td></tr>';\n" +
        "        }\n" +
        "    }\n" +
        "    return html;\n" +
        "}\n" +
        "\n" +
        "function GeneraClassificaNormalizzata() {\n" +
        "    var container = document.getElementById('report_container');\n" +
        "    if (!container || typeof normPoints === 'undefined') return;\n" +
        "    var gaps = []; for(var i=0; i<tableIncrociTeams.length; i++) { var perf = normPerfIdx[i]; var real = tableIncroci[i][i]; gaps.push({ name: tableIncrociTeams[i], val: (real - perf) }); } var sortedGaps = [...gaps].sort((a,b) => b.val - a.val);\n" +
        "    var data = []; for(var i=0; i<tableIncrociTeams.length; i++) data.push({ name: tableIncrociTeams[i], pts: normPoints[i], avg: normPerfIdx[i] });\n" +
        "    data.sort((a,b) => (b.pts - a.pts) || (b.avg - a.avg));\n" +
        "    var html = '<div class=\"avulsa-header\">CLASSIFICA GENERALE NORMALIZZATA</div>';\n" +
        "    html += '<table class=\"avulsa-table\"><thead><tr><th style=\"width:50px; text-align:center;\">Pos</th><th style=\"text-align:left; padding-left:15px;\">Squadra</th><th style=\"text-align:center;\">Punti Totali</th><th style=\"text-align:center;\">Performance Index</th></tr></thead><tbody>';\n" +
        "    for(var i=0; i<data.length; i++) { var rowClass = (i % 2 === 0) ? 'rigaincrocipari' : 'rigaincrocidispari'; html += '<tr class=\"' + rowClass + '\"><td class=\"avulsa-pos\" style=\"text-align:center;\">' + (i+1) + '</td><td class=\"avulsa-team\" style=\"text-align:left; padding-left:15px;\">' + data[i].name + '</td><td class=\"avulsa-pts\" style=\"text-align:center;\">' + data[i].pts + '</td><td class=\"avulsa-avg\" style=\"text-align:center;\">' + data[i].avg.toFixed(2) + '</td></tr>'; }\n" +
        "    html += '</tbody></table>';\n" +
        "    var isMaelstrom = document.body.className.indexOf('maelstrom') > -1;\n" +
        "    var usePills = !isMaelstrom;\n" +
        "    var thClass = isMaelstrom ? 'riga-blu-cx' : 'avulsa-header';\n" +
        "    var borderCol = isMaelstrom ? '#003366' : '#ddd';\n" +
        "    var nameStyle = isMaelstrom ? 'text-align:center !important; width:50%; background-color:#efefef;' : 'text-align:center; background:#fff; width:50%;';\n" +
        "    var valStyle = 'text-align:center; background:#fff; border:1px solid ' + borderCol + ';';\n" +
        "    html += '<br><table class=\"ClassEl\" border=\"1\">';\n" +
        "    html += '<tr class=\"'+thClass+'\"><th colspan=\"2\">La fortuna \\u00E8 cieca (Reali >> Performance)</th></tr>';\n" +
        "    var name1 = usePills ? '<span class=\"pill pill-green\">' + sortedGaps[0].name + '</span>' : sortedGaps[0].name;\n" +
        "    html += '<tr class=\"rigaincrociopari\"><td class=\"cellasquadra\" style=\"' + nameStyle + '\">' + name1 + '</td><td class=\"t-xxsNero\" style=\"' + valStyle + '\">+' + sortedGaps[0].val.toFixed(2) + '</td></tr>';\n" +
        "    html += '<tr class=\"'+thClass+'\"><th colspan=\"2\">La sfiga ci vede benissimo (Reali << Performance)</th></tr>';\n" +
        "    var name2 = usePills ? '<span class=\"pill pill-red\">' + sortedGaps[sortedGaps.length-1].name + '</span>' : sortedGaps[sortedGaps.length-1].name;\n" +
        "    html += '<tr class=\"rigaincrociopari\"><td class=\"cellasquadra\" style=\"' + nameStyle + '\">' + name2 + '</td><td class=\"t-xxsNero\" style=\"' + valStyle + '\">' + sortedGaps[sortedGaps.length-1].val.toFixed(2) + '</td></tr>';\n" +
        "    html += '</table>';\n" +
        "    html += '<div style=\"margin-top:40px; padding:15px; background:#f8f9fa; border:1px solid #ccc; border-top:4px solid #003366;\"><h3 style=\"text-align:center; color:#333; margin-top:0;\">Dettaglio Giornate</h3><div style=\"text-align:center; margin-bottom:15px;\"><select id=\"daySelector\" onchange=\"renderDayDetail()\" style=\"padding:10px; font-size:15px; width:60%; border:1px solid #999; border-radius:4px;\"><option value=\"\" selected disabled>-- Seleziona una giornata --</option>';\n" +
        "    for (var k=0; k<matchDayLabels.length; k++) html += '<option value=\"' + k + '\">' + matchDayLabels[k] + '</option>';\n" +
        "    html += '</select></div><div id=\"dayDetailContainer\"></div></div>';\n" +
        "    container.innerHTML = html;\n" +
        "}\n" +
        "function renderDayDetail() { var sel = document.getElementById('daySelector'); var dayIdx = sel.value; var target = document.getElementById('dayDetailContainer'); if(dayIdx === \"\") return; var dayPts = normDayData[dayIdx]; var dayScores = normDayScores[dayIdx]; var nOpponents = tableIncrociTeams.length - 1; var data = []; for(var i=0; i<tableIncrociTeams.length; i++) data.push({ id: i, name: tableIncrociTeams[i], pts: dayPts[i], avg: (dayPts[i]/nOpponents) }); data.sort((a,b) => b.pts - a.pts); var isMaelstrom = document.body.className.indexOf('maelstrom') > -1; var headStyle = isMaelstrom ? \"background:#003366;color:white;\" : (document.body.className.indexOf('fms') > -1 ? \"background:#003366;color:white;border-bottom:3px solid #990000;\" : \"background:#003366;color:white;\"); var tbl = '<div class=\"avulsa-header\" style=\"'+headStyle+'\">RISULTATI ' + matchDayLabels[dayIdx] + ' (Campo Neutro)</div>'; tbl += '<table class=\"avulsa-table\"><thead><tr><th>Pos</th><th style=\"text-align:left; padding-left:10px;\">Squadra</th><th>Punti</th><th>Media</th><th>Info</th></tr></thead><tbody>'; for(var i=0; i<data.length; i++) { var rowClass = (i % 2 === 0) ? 'rigaincrocipari' : 'rigaincrocidispari'; var teamIdx = data[i].id; tbl += '<tr onclick=\"toggleDetail(' + teamIdx + ')\" style=\"cursor:pointer;\" class=\"'+rowClass+'\"><td class=\"avulsa-pos\">' + (i+1) + '</td><td class=\"avulsa-team\" style=\"text-align:left; padding-left:10px;\">' + data[i].name + '</td><td class=\"avulsa-pts\">' + data[i].pts + '</td><td class=\"avulsa-avg\">' + data[i].avg.toFixed(2) + '</td><td style=\"font-size:10px;text-align:center;\">&#9660;</td></tr>'; tbl += '<tr id=\"detail_' + teamIdx + '\" style=\"display:none; background:#f9f9f9;\"><td colspan=\"5\" style=\"padding:15px; text-align:center;\">' + renderTeamScores(teamIdx, dayScores[teamIdx]) + '</td></tr>'; } tbl += '</tbody></table>'; target.innerHTML = tbl; }\n" +
        "function renderTeamScores(teamIdx, scoresArr) { var h = '<div style=\"display:flex; flex-wrap:wrap; gap:6px; justify-content:center;\">'; for(var k=0; k<scoresArr.length; k++) { if(teamIdx == k) continue; var res = scoresArr[k]; var cls = \"res-draw\"; try { var parts = res.split(\"-\"); var g1 = parseInt(parts[0]); var g2 = parseInt(parts[1]); if(g1 > g2) { cls = \"res-win\"; } else if(g1 < g2) { cls = \"res-loss\"; } } catch(e){} h += '<div class=\"res-badge ' + cls + '\"><div class=\"res-opp\">' + tableIncrociTeams[k] + '</div><div class=\"res-score\">' + res + '</div></div>'; } h += '</div>'; return h; }\n" +
        "function toggleDetail(id) { var row = document.getElementById('detail_'+id); row.style.display = (row.style.display === 'none' ? 'table-row' : 'none'); }";

    // --- 1. MAELSTROM (TUO ORIGINALE - NON TOCCATO) ---
    public static final String CSS_MAELSTROM = 
        "body { font-family: Verdana, Arial, Helvetica, sans-serif; background-color: #f4f4f4; color: #333; margin: 20px; }\n" +
        ".container_competizione { background: #fff; padding: 10px; border: 1px solid #003366; }\n" +
        ".titletext { color: #003366; font-size: 16px; font-weight: bold; margin-bottom: 20px; text-align: center; font-style: italic; }\n" +
        ".ClassTabellaincroci { width: 100%; border-collapse: collapse; font-size: 10px; border: 1px solid #003366; }\n" +
        ".ClassTabellaincroci td { padding: 4px; border: 1px solid #003366; text-align: center; }\n" +
        ".rigaintestazione { background-color: #003366; color: #fff; font-weight: bold; text-align: center; background-image: url(img/sfu-vs.bmp); }\n" +
        ".rigaincrocipari { background-color: #ffffff; }\n" +
        ".rigaincrocidispari { background-color: #ccffff; }\n" +
        ".cellasquadra { text-align: left; padding-left: 5px; font-weight: bold; color: #000; border-bottom: 1px solid #003366; background-color: inherit; }\n" +
        ".rigaincrocipari .cellasquadra { background-color: #ffffff; }\n" +
        ".rigaincrocidispari .cellasquadra { background-color: #ccffff; }\n" +
        ".header-name { writing-mode: horizontal-tb; padding: 5px; font-weight: bold; height: auto; }\n" +
        ".t-xxsVerde { background-color: #66FF33; color: #000; font-weight: bold; }\n" +
        ".t-xxsRosso { background-color: #FF0000; color: #000; font-weight: bold; }\n" +
        ".t-xxsGiallo { background-color: #FFFF66; color: #000; font-weight: bold; }\n" +
        ".t-xxsNero { background-color: #ffffff; color: #000; font-weight: bold; border: 2px solid #000; font-size: 11px; }\n" +
        ".t-xxsBianco { color: #fff; font-weight: bold; }\n" +
        ".ClassEl { width: 100%; border-collapse: collapse; font-size: 11px; margin-top: 10px; border: 1px solid #003366; }\n" +
        ".riga-blu-cx { background-color: #003366; color: #fff; font-weight: bold; text-align: center; padding: 4px; border: 1px solid #003366; }\n" +
        ".riga-orange-cx { background-color: #ffcc99; color: #000; font-weight: bold; text-align: center; padding: 4px; border-bottom: 1px solid #003366; }\n" +
        ".avulsa-header { background-color: #003366; color: white; padding: 8px; font-weight: bold; text-align: center; font-size: 12px; }\n" +
        ".avulsa-table { width: 100%; border: 1px solid #003366; border-collapse: collapse; font-size: 10px; }\n" +
        ".avulsa-table th { background: #eee; color: #000; padding: 4px; border: 1px solid #2323B3; font-size: 10px; }\n" +
        ".avulsa-table td { padding: 4px; border: 1px solid #2323B3; text-align: center; font-size: 10px; }\n" +
        ".avulsa-pos { color: red; font-weight: bold; font-size: 10px; }\n" +
        ".avulsa-team { text-align: left; font-weight: bold; font-size: 10px; }\n" +
        ".res-badge { display: inline-block; width: 60px; padding: 3px; margin: 2px; text-align: center; border: 1px solid #999; border-radius: 3px; background: #fff; }\n" +
        ".res-win { background-color: #66FF33; }\n" +
        ".res-loss { background-color: #FF9999; }\n" +
        ".res-draw { background-color: #FFFFCC; }\n" +
        ".res-score { font-size: 10px; font-weight: bold; }\n" +
        ".res-opp { font-size: 9px; font-weight: normal; }";

    // --- 2. ALTER REVO (TUO ORIGINALE - NON TOCCATO) ---
    public static final String CSS_REVO = 
        "/* --- SKIN ALTER REVO (BLUE & WHITE) --- */\n" +
        "body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f0f2f5; color: #333; margin: 0; padding: 20px; }\n" +
        ".container_competizione { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 1px 3px rgba(0,0,0,0.1); margin-top: 20px; border-top: 5px solid #003366; }\n" +
        ".titletext { color: #003366; font-size: 20px; font-weight: 700; margin: 0 0 20px 0; border-bottom: 1px solid #eee; padding-bottom: 10px; text-align: center; }\n" +
        "/* TABELLA INCROCI */\n" +
        ".ClassTabellaincroci { width: 100%; border-collapse: collapse; font-size: 11px; table-layout: fixed; }\n" +
        ".ClassTabellaincroci th { background-color: #003366; color: #ffffff; text-align: center; font-weight: 600; font-size: 13px; padding: 8px; border: 1px solid #e0e0e0; }\n" +
        ".ClassTabellaincroci td { padding: 6px; border: 1px solid #e0e0e0; text-align: center; }\n" +
        ".cellasquadra { font-weight: 600; color: #003399; text-align: left; background-color: #fdfdfd; padding-left: 8px !important; border-right: 2px solid #ddd; }\n" +
        ".t-xxsNero { background-color: #ffffff; color: #000000; font-weight: bold; border: 2px solid #666; font-size: 12px; }\n" +
        ".t-xxsVerde { background-color: #d4edda; color: #155724; font-weight: 700; }\n" +
        ".t-xxsRosso { background-color: #f8d7da; color: #721c24; font-weight: 700; }\n" +
        ".t-xxsGiallo { background-color: #fff3cd; color: #856404; font-weight: 700; }\n" +
        ".t-xxsBianco { color: #ffffff; }\n" +
        "/* LEGENDA E STATISTICHE */\n" +
        ".ClassEl { width: 100%; border-collapse: collapse; margin-top: 20px; font-size: 12px; border: 1px solid #ddd; }\n" +
        ".riga-blu-cx { background-color: #003366; color: white; padding: 8px; font-weight: bold; text-align: center; }\n" +
        ".riga-orange-cx { background-color: #f1f3f5; color: #555; padding: 6px; text-align: center; border-bottom: 2px solid #003366; font-style: italic; }\n" +
        ".rigaincrociopari { border-bottom: 1px solid #eee; background: #fff; }\n" +
        ".pill { display: inline-block; padding: 4px 12px; border-radius: 4px; color: white; font-size: 12px; font-weight: bold; margin-right: 5px; box-shadow: 0 2px 2px rgba(0,0,0,0.1); }\n" +
        ".pill-green { background-color: #28a745; }\n" +
        ".pill-red { background-color: #dc3545; }\n" +
        "/* CLASSIFICA NORMALIZZATA */\n" +
        ".avulsa-header { background-color: #003366; color: white; padding: 10px; text-align: center; font-weight: bold; font-size: 16px; border-radius: 4px 4px 0 0; }\n" +
        ".avulsa-table { width: 100%; border-collapse: collapse; background: #fff; box-shadow: 0 2px 5px rgba(0,0,0,0.05); font-size: 11px; }\n" +
        ".avulsa-table th { padding: 10px; color: #555; border-bottom: 2px solid #dc3545; font-size: 12px; text-transform: uppercase; text-align: left; padding-left: 10px; }\n" +
        ".avulsa-table td { padding: 10px; border-bottom: 1px solid #dc3545; text-align: center; }\n" +
        ".avulsa-team { text-align: left !important; font-weight: bold; color: #004085; padding-left: 10px; }\n" +
        ".avulsa-pos { font-weight: bold; color: #dc3545; font-size: 16px; width: 40px; text-align: center; }\n" +
        "/* BADGE RISULTATI */\n" +
        ".res-badge { display:inline-block; width:90px; padding:4px; margin:2px; text-align:center; border:1px solid #e9ecef; border-radius:4px; background:#fff; }\n" +
        ".res-win { border-top: 3px solid #28a745; }\n" +
        ".res-loss { border-top: 3px solid #dc3545; }\n" +
        ".res-draw { border-top: 3px solid #ffc107; }";

    // --- CSS FMS REVO (AUTHENTIC - FIX BORDINI) ---
    public static final String CSS_FMS_REVO = 
        "body { font-family: 'Trebuchet MS', Arial, sans-serif; background-color: #e0e0e0; color: #333; margin: 0; padding: 20px; }\n" +
        ".container_competizione { background: #ffffff; padding: 20px; border-radius: 8px; border-top: 5px solid #003366; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }\n" +
        ".titletext { color: #003366; font-size: 24px; font-weight: 700; margin: 0 0 20px 0; border-bottom: 1px dotted #cc0000; padding-bottom: 10px; text-align: center; text-transform: uppercase; }\n" +
        ".ClassTabellaincroci { width: 100%; border-collapse: collapse; font-size: 11px; table-layout: fixed; }\n" +
        ".ClassTabellaincroci th { background-color: #003366; color: #ffffff; text-align: center; font-weight: bold; font-size: 12px; padding: 8px; border-bottom: 3px solid #cc0000; }\n" +
        ".ClassTabellaincroci td { padding: 6px; border: 1px solid #e0e0e0; text-align: center; }\n" +
        ".rigaincrocipari { background-color: #ffffff; border-bottom: 1px solid #eee; }\n" +
        ".rigaincrocidispari { background-color: #ffffff; border-bottom: 1px solid #eee; }\n" +
        ".rigaincrocipari:hover td, .rigaincrocidispari:hover td { background-color: #EFEFEF !important; }\n" +
        // FIX: Bordo inferiore grigio chiaro, non rosso
        ".cellasquadra { font-weight: bold; color: #003366; text-align: left; padding-left: 10px; border-right: 1px solid #ddd; border-bottom: 1px solid #e0e0e0 !important; }\n" +
        ".t-xxsNero { background-color: #ffffff; color: #003366; font-weight: bold; border: 1px solid #ccc; font-size: 12px; }\n" +
        ".t-xxsVerde { background-color: #45D080; color: #ffffff; font-weight: bold; }\n" +
        ".t-xxsRosso { background-color: #fd5050; color: #ffffff; font-weight: bold; }\n" +
        ".t-xxsGiallo { background-color: #ff8935; color: #ffffff; font-weight: bold; }\n" +
        // LEGENDA: Bordi grigi
        ".ClassEl { width: 100%; border-collapse: collapse; margin-top: 20px; font-size: 12px; border: 1px solid #ddd; }\n" +
        ".riga-blu-cx { background-color: #999999; color: #003366; padding: 8px; font-weight: bold; text-align: center; border: 1px solid #ddd; }\n" +
        ".riga-orange-cx { background-color: #DDDDDD; color: #990000; padding: 6px; text-align: center; border-bottom: 1px solid #ddd; font-size: 10px; font-weight: bold; }\n" +
        ".pill { display: inline-block; padding: 4px 12px; border-radius: 4px; color: white; font-size: 12px; font-weight: bold; margin-right: 5px; }\n" +
        ".pill-green { background-color: #336600; } .pill-red { background-color: #CC0000; }\n" +
        // AVULSA: Bordi grigi
        ".avulsa-header { background-color: #003366; color: white; padding: 12px; text-align: center; font-weight: bold; font-size: 16px; border-bottom: 3px solid #cc0000; border-radius: 8px 8px 0 0; }\n" +
        ".avulsa-table { width: 100%; border-collapse: collapse; background: #fff; font-size: 11px; box-shadow: 0 2px 5px rgba(0,0,0,0.05); }\n" +
        ".avulsa-table th { padding: 12px; background-color: #003366; color: #fff; border-bottom: 3px solid #cc0000; font-size: 12px; text-transform: uppercase; text-align: left; padding-left: 15px; }\n" +
        ".avulsa-table td { padding: 10px; border-bottom: 1px solid #eee; text-align: center; vertical-align: middle; }\n" +
        ".avulsa-team { text-align: left !important; font-weight: bold; color: #003366; padding-left: 15px; font-size: 13px; }\n" +
        ".avulsa-pos { font-weight: bold; color: #cc0000; font-size: 16px; width: 50px; text-align: center; }\n" +
        ".avulsa-pts { font-weight: bold; font-size: 14px; color: #333; }\n" +
        ".res-badge { display: inline-block; width: 90px; padding: 4px; margin: 2px; text-align: center; border: 1px solid #e9ecef; border-radius: 4px; background: #fff; }\n" +
        ".res-win { border-top: 3px solid #28a745; } .res-loss { border-top: 3px solid #dc3545; } .res-draw { border-top: 3px solid #ffc107; }";

    // --- CSS MODERN (FIX LEGENDA VISIBILE) ---
    public static final String CSS_MODERN = 
        "body { font-family: 'Poppins', 'Segoe UI', sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); margin: 0; padding: 40px; color: #2d3748; min-height: 100vh; }\n" +
        ".container_competizione { max-width: 1200px; margin: 0 auto; background: rgba(255, 255, 255, 0.95); padding: 30px; border-radius: 16px; box-shadow: 0 10px 25px -5px rgba(0, 0, 0, 0.15); backdrop-filter: blur(10px); }\n" +
        ".titletext { color: #111827; font-size: 28px; font-weight: 800; margin-bottom: 30px; text-align: center; letter-spacing: -1px; text-transform: uppercase; background: -webkit-linear-gradient(#667eea, #764ba2); -webkit-background-clip: text; -webkit-text-fill-color: transparent; }\n" +
        ".ClassTabellaincroci, .avulsa-table { width: 100%; border-collapse: separate; border-spacing: 0 8px; margin-bottom: 30px; }\n" +
        ".ClassTabellaincroci th, .avulsa-table th { color: #718096; font-size: 11px; font-weight: 700; text-transform: uppercase; letter-spacing: 1px; padding: 15px; border: none; text-align: center; }\n" +
        ".ClassTabellaincroci td, .avulsa-table td { padding: 10px; border: none; vertical-align: middle; text-align: center; font-size:11px; }\n" +
        "tr.rigaincrocipari, tr.rigaincrocidispari { background: #fff; box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.05); transition: all 0.3s ease; border-radius: 10px; }\n" +
        "tr.rigaincrocipari:hover, tr.rigaincrocidispari:hover { transform: translateY(-3px); box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1); }\n" +
        ".cellasquadra { text-align: left !important; font-weight: 600; color: #0f172a; padding-left: 15px !important; border-left: 3px solid transparent; font-size: 12px; }\n" +
        ".t-xxsNero { background: #edf2f7; color: #2d3748; font-weight: 800; border-radius: 8px; padding: 6px; box-shadow: inset 0 2px 4px rgba(0,0,0,0.06); border: none; font-size: 11px; display:block; text-align:center; }\n" +
        ".t-xxsVerde { background-color: #c6f6d5; color: #166534; font-weight: 700; border-radius: 8px; padding: 6px; font-size: 11px; }\n" +
        ".t-xxsRosso { background-color: #fee2e2; color: #991b1b; font-weight: 700; border-radius: 8px; padding: 6px; font-size: 11px; }\n" +
        ".t-xxsGiallo { background-color: #fef9c3; color: #854d0e; font-weight: 700; border-radius: 8px; padding: 6px; font-size: 11px; }\n" +
        /* LEGENDA MODERN */
        ".ClassEl { width: 100%; border-collapse: separate; border-spacing: 0 10px; margin-top: 30px; border: none; }\n" +
        ".riga-blu-cx { background: transparent; color: #4a5568; font-size: 16px; font-weight: 800; text-align: left; padding: 10px 0; border: none; }\n" +
        ".riga-orange-cx { background: transparent; color: #718096; font-size: 12px; font-style: italic; text-align: left; padding-bottom: 10px; display: table-row; font-weight: normal; }\n" +
        ".riga-orange-cx th { border: none; text-align: left; padding-bottom: 10px; }\n" +
        ".pill { display: inline-flex; align-items: center; padding: 4px 12px; border-radius: 50px; font-size: 11px; font-weight: 700; text-transform: uppercase; letter-spacing: 0.5px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }\n" +
        ".pill-green { background: linear-gradient(90deg, #48bb78, #38a169); color: white; }\n" +
        ".pill-red { background: linear-gradient(90deg, #f56565, #e53e3e); color: white; }\n" +
        /* AVULSA */
        ".avulsa-header { display: none; }\n" +
        ".avulsa-pos { font-size: 14px; font-weight: 900; color: #667eea; text-align: center; }\n" +
        ".avulsa-team { font-size: 12px; font-weight: 600; color: #1e293b; text-align: left !important; padding-left: 15px; }\n" +
        ".avulsa-pts { font-size: 14px; font-weight: 800; color: #2d3748; text-align: center; }\n" +
        /* BADGE MODERN FIX */
        ".res-badge { display: inline-flex; flex-direction: column; justify-content: center; width: auto; min-width: 80px; height: 50px; margin: 4px; padding: 0 8px; border-radius: 12px; background: #fff; box-shadow: 0 2px 5px rgba(0,0,0,0.05); transition: transform 0.2s; border: 1px solid #edf2f7; }\n" +
        ".res-badge:hover { transform: scale(1.05); box-shadow: 0 5px 15px rgba(0,0,0,0.1); }\n" +
        ".res-win { border-bottom: 4px solid #48bb78; }\n" +
        ".res-loss { border-bottom: 4px solid #f56565; }\n" +
        ".res-draw { border-bottom: 4px solid #ecc94b; }\n" +
        ".res-score { font-size: 13px; font-weight: 800; color: #1e293b; text-align: center; }\n" +
        ".res-opp { font-size: 9px; color: #a0aec0; text-transform: uppercase; letter-spacing: 1px; margin-bottom: 2px; text-align: center; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; max-width: 90px; }";

    public static final String CSS_RAW = "";

    public static String getTemplateHtml(String cssFileName) {
        return "<!DOCTYPE html>\n<html><head><meta charset=\"UTF-8\">\n<title>InvertiCal Reborn</title>\n" +
               "<link href=\"" + cssFileName + "\" rel=\"stylesheet\" type=\"text/css\">\n" +
               "</head><body>\n" +
               "<div class='container_competizione'>\n<div id='report_container'></div>\n</div></body></html>";
    }
}