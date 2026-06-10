import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Art> artworks = new ArrayList<>();

        artworks.add(new Painting("Starry Night", "Van Gogh", 1000000, "Oil"));
        artworks.add(new Sculpture("The Thinker", "Rodin", 500000, "Bronze"));
        artworks.add(new Painting("Mona Lisa", "Da Vinci", 2000000, "Portrait"));

        try {
            FileWriter writer = new FileWriter("gallery.html");

            writer.write("<!DOCTYPE html>");
            writer.write("<html lang='en'>");

            writer.write("<head>");
            writer.write("<meta charset='UTF-8'>");  // ✅ FIX
            writer.write("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            writer.write("<title>Online Art Gallery</title>");

            // 🌟 PROFESSIONAL CSS
            writer.write("<style>");
            writer.write("body{margin:0;font-family:'Segoe UI',sans-serif;background:#eef2f7;}");
            writer.write("header{background:#111;color:white;padding:20px;text-align:center;font-size:24px;font-weight:bold;}");
            writer.write(".container{max-width:1100px;margin:auto;padding:20px;}");

            writer.write(".form-box{background:white;padding:20px;border-radius:10px;");
            writer.write("box-shadow:0 4px 12px rgba(0,0,0,0.1);text-align:center;margin-bottom:30px;}");

            writer.write("input{padding:10px;margin:8px;width:200px;border-radius:6px;border:1px solid #ccc;}");
            writer.write("button{padding:10px 20px;background:#111;color:white;border:none;border-radius:6px;cursor:pointer;}");
            writer.write("button:hover{background:#333;}");

            writer.write(".gallery{display:grid;grid-template-columns:repeat(auto-fit,minmax(250px,1fr));gap:20px;}");

            writer.write(".card{background:white;padding:20px;border-radius:10px;");
            writer.write("box-shadow:0 4px 12px rgba(0,0,0,0.1);transition:0.3s;}");

            writer.write(".card:hover{transform:translateY(-5px);}");
            writer.write("h3{margin-top:0;}");

            writer.write("</style>");
            writer.write("</head>");

            writer.write("<body>");

            // HEADER
            writer.write("<header>🎨 Online Art Gallery</header>");

            writer.write("<div class='container'>");

            // FORM
            writer.write("<div class='form-box'>");
            writer.write("<h2>Add New Artwork</h2>");
            writer.write("<input type='text' placeholder='Title'>");
            writer.write("<input type='text' placeholder='Artist'>");
            writer.write("<input type='number' placeholder='Price'>");
            writer.write("<br>");
            writer.write("<button>Add Artwork</button>");
            writer.write("</div>");

            // GALLERY
            writer.write("<div class='gallery'>");

            for (Art art : artworks) {
                writer.write("<div class='card'>");
                writer.write(art.display());
                writer.write("</div>");
            }

            writer.write("</div>");
            writer.write("</div>");

            writer.write("</body></html>");

            writer.close();

            System.out.println("Professional website generated!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}