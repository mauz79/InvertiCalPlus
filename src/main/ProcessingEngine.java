package main;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import dao.FcmDao;
import exception.InvalidGiornataException;
import fcm.CalcoliHelper;
import model.*;

public class ProcessingEngine {

    public static void esegui(String dbPath, String outPath, String styleSelection, String customCssPath, List<String> coda, javax.swing.JTextArea log) throws Exception {
        
        File rootOut = new File(outPath);
        rootOut.mkdirs();
        
        String cssContent = StyleResources.CSS_RAW;
        boolean isMaelstrom = false;
        
        if(styleSelection.contains("Personalizzato")) {
            try {
                cssContent = new String(Files.readAllBytes(Paths.get(customCssPath)));
                log.append("CSS Custom caricato.\n");
                if(cssContent.contains("img/sfu") || cssContent.contains("ccffff") || customCssPath.toLowerCase().contains("mael")) isMaelstrom = true;
            } catch (Exception e) { log.append("Errore CSS Custom. Uso default.\n"); }
        } 
        else if(styleSelection.equals("Maelstrom")) { 
            cssContent = StyleResources.CSS_MAELSTROM; 
            isMaelstrom = true; 
        }
        else if(styleSelection.equals("alterRevo")) { 
            cssContent = StyleResources.CSS_REVO; 
        }
        else if(styleSelection.equals("Revo2.13 AlterSkin")) { 
            cssContent = StyleResources.CSS_FMS_REVO; 
        }
        else if(styleSelection.equals("Modern")) { 
            cssContent = StyleResources.CSS_MODERN; 
        }

        writeFile(new File(rootOut, "incroci.css"), cssContent);
        new File(rootOut, "js").mkdirs();
        writeFile(new File(rootOut, "js/incrociacalendarifunzioni.js"), StyleResources.JS_ENGINE);

        List<CompetizioneInfo> competizioni = new ArrayList<>();
        
        try (FcmDao dao = new FcmDao(dbPath)) {
            for (int idx = 0; idx < coda.size(); idx++) {
                String item = coda.get(idx);
                String[] parts = item.split(" >>> ");
                String idComp = parts[0].split(" - ")[0];
                String nomeComp = parts[0].split(" - ")[1].trim();
                String idGir = parts[1].split(" - ")[0];
                String nomeGir = parts[1].split(" - ")[1].trim();
                
                String uniqueId = (nomeComp + "_" + nomeGir).replaceAll("[^a-zA-Z0-9]", "_");
                String dataFileName = uniqueId + ".js"; 
                
                competizioni.add(new CompetizioneInfo(uniqueId, nomeComp + " (" + nomeGir + ")", "incrodet/" + uniqueId + "/" + dataFileName));
                log.append("Elaboro: " + nomeComp + "...\n");

                File compDir = new File(rootOut, "incrodet/" + uniqueId);
                compDir.mkdirs();

                Hashtable<Integer,String> nomiteam = dao.getSquadreGirone(idGir);
                Regole r = dao.getRegoleCompetizione(idComp);
                ArrayList<Integer> giornate = dao.getGiornate(idGir);
                Collections.sort(giornate);
                Integer[] squadreArray = dao.getSquadreIscritte(idGir);
                int numSquadre = squadreArray.length;
                CalcoliHelper helper = new CalcoliHelper(r, dao.getFasceModificatoreDifesa(idComp), 
                    dao.getContributoNumeroDifensoriModificatoreDifesa(idComp), 
                    dao.getFasceModificatoreCentrocampo(idComp), dao.getFasceConversioneGol(idComp));

                int[][] superTotalePunti = new int[numSquadre][numSquadre];
                int[] normPoints = new int[numSquadre];
                double[] normPerfIdx = new double[numSquadre];
                Map<Integer, int[]> normDayData = new LinkedHashMap<>();
                Map<Integer, String[][]> normDayScores = new LinkedHashMap<>();
                List<String> matchDayLabels = new ArrayList<>();

                int dayCounter = 1;
                for (int i : giornate) {
                    matchDayLabels.add(dayCounter + "ª Giornata");
                    int internalDayIndex = dayCounter - 1;
                    
                    List<Incontro> incontri = dao.getIncontri(idGir, i);
                    ArrayList<String> idFiltro = new ArrayList<>();
                    Hashtable<String, String> avversari = new Hashtable<>();
                    boolean esisteFattoreCampo = false;
                    for (Incontro inc : incontri) {
                        if (inc.fattoreCampo) esisteFattoreCampo = true;
                        idFiltro.add(inc.idIncontro);
                        avversari.put(inc.casa, inc.trasferta + "C");
                        avversari.put(inc.trasferta, inc.casa);
                    }
                    Map<Integer, Tabellino> tabellini;
                    try { tabellini = dao.getTabellini(idFiltro); } catch (Exception e) { continue; }

                    String[][] risHtml = new String[numSquadre][numSquadre];
                    int[] currentDayNormPoints = new int[numSquadre];
                    String[][] currentDayScores = new String[numSquadre][numSquadre];

                    for(int j=0; j<numSquadre; j++){
                        for (int k=0; k<numSquadre; k++){
                            String sJ = squadreArray[j].toString();
                            String sK = squadreArray[k].toString();
                            String currAvv = avversari.get(sK);
                            boolean home = currAvv.contains("C");
                            currAvv = currAvv.replace("C", "");
                            if (currAvv.equals(sJ)){ currAvv = sK; home = !home; }
                            Match m = helper.calcolaMatch(tabellini.get(Integer.parseInt(sJ)), tabellini.get(Integer.parseInt(currAvv)), home, esisteFattoreCampo);
                            int pt = 0;
                            if (m.squadra1.numeroGol > m.squadra2.numeroGol) pt = r.puntiPerVittoria;
                            else if (m.squadra1.numeroGol < m.squadra2.numeroGol) pt = 0; else pt = 1;
                            if (!home){ if (pt == 3) pt = 0; else if (pt == 0) pt = 3; }
                            superTotalePunti[j][k] += pt;
                            risHtml[j][k] = m.squadra1.numeroGol + "-" + m.squadra2.numeroGol;
                        }
                    }

                    for(int j=0; j<numSquadre; j++){
                        int puntiGiornata = 0;
                        for (int k=0; k<numSquadre; k++){
                            if(j == k) { currentDayScores[j][k] = "-"; continue; }
                            Match m = helper.calcolaMatch(tabellini.get(squadreArray[j]), tabellini.get(squadreArray[k]), true, false);
                            currentDayScores[j][k] = m.squadra1.numeroGol + "-" + m.squadra2.numeroGol;
                            if (m.squadra1.numeroGol > m.squadra2.numeroGol) puntiGiornata += r.puntiPerVittoria;
                            else if (m.squadra1.numeroGol == m.squadra2.numeroGol) puntiGiornata += 1;
                        }
                        normPoints[j] += puntiGiornata;
                        normPerfIdx[j] += (double)puntiGiornata / (numSquadre - 1);
                        currentDayNormPoints[j] = puntiGiornata;
                    }
                    normDayData.put(internalDayIndex, currentDayNormPoints);
                    normDayScores.put(internalDayIndex, currentDayScores);
                    scriviHtmlTabella(risHtml, new File(compDir, i + ".html"), squadreArray, nomiteam);
                    dayCounter++;
                }
                scriviJsDatiCompleto(superTotalePunti, normPoints, normPerfIdx, normDayData, normDayScores, matchDayLabels, new File(compDir, dataFileName), squadreArray, nomiteam);
                scriviHtmlTabellaInt(superTotalePunti, new File(compDir, "totale.html"), squadreArray, nomiteam);
            }
            
            scriviViewer(new File(rootOut, "calendarioincrociato.htm"), competizioni, "Calendari Incrociati", "GeneraSeAvessi()", isMaelstrom);
            scriviViewer(new File(rootOut, "classifica_normalizzata.htm"), competizioni, "Classifica Normalizzata", "GeneraClassificaNormalizzata()", isMaelstrom);
        }
    }
    
    private static void scriviJsDatiCompleto(int[][] mat, int[] normPts, double[] normPerf, Map<Integer, int[]> dayData, Map<Integer, String[][]> dayScores, List<String> dayLabels, File f, Integer[] sq, Hashtable<Integer,String> n) throws IOException { try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) { w.write("var tableIncrociTeams = ["); for (int k=0; k<sq.length; k++) { w.write("\"" + n.get(sq[k]).replace("\"", "\\\"") + "\""); if(k < sq.length-1) w.write(","); } w.write("];\n"); w.write("var matchDayLabels = ["); for(int i=0; i<dayLabels.size(); i++) { w.write("\"" + dayLabels.get(i) + "\""); if(i < dayLabels.size()-1) w.write(","); } w.write("];\n"); w.write("var tableIncroci = ["); for(int j=0; j<sq.length; j++){ w.write("["); for (int k=0; k<sq.length; k++) { w.write(String.valueOf(mat[j][k])); if(k < sq.length-1) w.write(","); } w.write("]"); if(j < sq.length-1) w.write(","); } w.write("];\n"); w.write("var normPoints = " + Arrays.toString(normPts) + ";\n"); w.write("var normPerfIdx = " + Arrays.toString(normPerf) + ";\n"); w.write("var normDayData = {"); int c1 = 0; for(Map.Entry<Integer, int[]> entry : dayData.entrySet()) { w.write("\"" + entry.getKey() + "\": " + Arrays.toString(entry.getValue())); if(++c1 < dayData.size()) w.write(","); } w.write("};\n"); w.write("var normDayScores = {"); int c2 = 0; for(Map.Entry<Integer, String[][]> entry : dayScores.entrySet()) { w.write("\"" + entry.getKey() + "\": ["); String[][] matrix = entry.getValue(); for(int r=0; r<matrix.length; r++) { w.write("["); for(int c=0; c<matrix[r].length; c++) { w.write("\"" + matrix[r][c] + "\""); if(c < matrix[r].length-1) w.write(","); } w.write("]"); if(r < matrix.length-1) w.write(","); } w.write("]"); if(++c2 < dayScores.size()) w.write(","); } w.write("};\n"); } }
    private static void scriviViewer(File f, List<CompetizioneInfo> comps, String pageTitle, String jsFunction, boolean isMaelstrom) throws IOException { StringBuilder sb = new StringBuilder(); sb.append("<!DOCTYPE html><html><head><meta charset='utf-8'><title>").append(pageTitle).append("</title>"); sb.append("<link href='incroci.css' rel='stylesheet' type='text/css'>"); sb.append("<style>.nav-bar{background:#333;padding:10px;color:white;display:flex;justify-content:space-between;align-items:center;} .nav-links a{color:#ddd;text-decoration:none;margin-left:15px;} .nav-links a.active{color:white;font-weight:bold;border-bottom:2px solid white;}</style>"); sb.append("</head><body").append(isMaelstrom ? " class='maelstrom'" : "").append(">"); sb.append("<div class='nav-bar'><div><label>Competizione: </label><select id='compSelector' onchange='changeComp()'>"); for(CompetizioneInfo c : comps) sb.append("<option value='").append(c.dataFile).append("'>").append(c.name).append("</option>"); sb.append("</select></div>"); String clsIncro = pageTitle.contains("Incrociati") ? "active" : ""; String clsNorm = pageTitle.contains("Normalizzata") ? "active" : ""; sb.append("<div class='nav-links'><a href='calendarioincrociato.htm' class='").append(clsIncro).append("'>Calendari Incrociati</a><a href='classifica_normalizzata.htm' class='").append(clsNorm).append("'>Classifica Normalizzata</a></div></div>"); sb.append("<div class='container_competizione'><h2 align='center' class='titletext'>").append(pageTitle).append("</h2><div id='report_container'></div></div>"); sb.append("<script src='js/incrociacalendarifunzioni.js'></script>"); sb.append("<script>function changeComp() { var selector = document.getElementById('compSelector'); var file = selector.value; var old = document.getElementById('dataScript'); if(old) old.remove(); var script = document.createElement('script'); script.id = 'dataScript'; script.src = file; script.onload = function() { ").append(jsFunction).append("; }; document.head.appendChild(script); var url = new URL(window.location); url.searchParams.set('id', selector.selectedIndex); window.history.pushState({}, '', url); } window.onload = function() { var params = new URLSearchParams(window.location.search); var idx = params.get('id') || 0; var sel = document.getElementById('compSelector'); if(sel.options.length > idx) sel.selectedIndex = idx; changeComp(); };</script>"); sb.append("</body></html>"); writeFile(f, sb.toString()); }
    private static void writeFile(File f, String content) throws IOException { try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) { w.write(content); } }
    private static void scriviHtmlTabella(String[][] d, File f, Integer[] sq, Hashtable<Integer,String> n) throws IOException { try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) { w.write("<table border=1><tr><td></td>"); for(Integer id : sq) w.write("<td>"+n.get(id)+"</td>"); w.write("</tr>"); for(int i=0; i<sq.length; i++) { w.write("<tr><td>"+n.get(sq[i])+"</td>"); for(int j=0; j<sq.length; j++) w.write("<td>"+d[i][j]+"</td>"); w.write("</tr>"); } w.write("</table>"); } }
    private static void scriviHtmlTabellaInt(int[][] d, File f, Integer[] sq, Hashtable<Integer,String> n) throws IOException { try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) { w.write("<table border=1><tr><td></td>"); for(Integer id : sq) w.write("<td>"+n.get(id)+"</td>"); w.write("</tr>"); for(int i=0; i<sq.length; i++) { w.write("<tr><td>"+n.get(sq[i])+"</td>"); for(int j=0; j<sq.length; j++) { if(i==j) w.write("<td><b>"+d[i][j]+"</b></td>"); else w.write("<td>"+d[i][j]+"</td>"); } w.write("</tr>"); } w.write("</table>"); } }
    static class CompetizioneInfo { String id, name, dataFile; public CompetizioneInfo(String id, String name, String dataFile) { this.id = id; this.name = name; this.dataFile = dataFile; } }
}