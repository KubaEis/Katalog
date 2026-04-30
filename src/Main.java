import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;

public class Main {
    public static void main(String[] args) {
        Autor autor1 = new Autor("Stepan", "Andrlik");
        Vydavatel vydavatel1 = new Vydavatel("Albatros", 2026);
        String[] zanry = new String[2];
        zanry[0] = "Roman";
        zanry[1] = "Povidka";
        Kniha kniha1 = new Kniha(154665546,"kniha!", autor1, vydavatel1, zanry);

        try {
            var db = DocumentBuilderFactory.newInstance();
            var builder = db.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element katalog = doc.createElement("katalog");
            doc.appendChild(katalog);

            Element kniha = doc.createElement("kniha");

            Element isbn = doc.createElement("isbn");
            isbn.appendChild(doc.createTextNode(String.valueOf(kniha1.getIsbn())));

            Element nazev = doc.createElement("nazev");
            nazev.appendChild(doc.createTextNode(kniha1.getNazev()));

            Element autor = doc.createElement("autor");
            Element jmeno = doc.createElement("jmeno");
            Element prijmeni = doc.createElement("prijmeni");
            autor.appendChild(jmeno);
            autor.appendChild(prijmeni);
            jmeno.appendChild(doc.createTextNode(autor1.getJmeno()));
            prijmeni.appendChild(doc.createTextNode(autor1.getPrijmeni()));

            Element vydavatel = doc.createElement("vydavatel");
            Element nazevVydavatele =  doc.createElement("nazevVydavatele");
            Element rokVydani = doc.createElement("rokVydani");
            vydavatel.appendChild(nazevVydavatele);
            vydavatel.appendChild(rokVydani);
            nazevVydavatele.appendChild(doc.createTextNode(vydavatel1.getNazev()));
            rokVydani.appendChild(doc.createTextNode(String.valueOf(vydavatel1.getRokVydani())));

            Element seznamZanru = doc.createElement("seznamZanru");
            for(int i = 0; i < zanry.length; i++) {
                Element zanr = doc.createElement("zanr");
                zanr.appendChild(doc.createTextNode(zanry[i]));
                seznamZanru.appendChild(zanr);
            }

            kniha.appendChild(isbn);
            kniha.appendChild(nazev);
            kniha.appendChild(autor);
            kniha.appendChild(vydavatel);
            kniha.appendChild(seznamZanru);
            katalog.appendChild(kniha);

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            transformer.transform(new DOMSource(doc), new StreamResult("vystup.xml"));

        } catch (TransformerConfigurationException e) {
            throw new RuntimeException(e);
        } catch (TransformerException e) {
            throw new RuntimeException(e);
        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        }
    }
}