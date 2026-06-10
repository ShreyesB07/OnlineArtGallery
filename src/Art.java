public class Art {

    protected String title;
    protected String artist;
    protected double price;

    // Constructor
    public Art(String title, String artist, double price) {
        this.title = title;
        this.artist = artist;
        this.price = price;
    }

    // Display method (used in Main.java)
    public String display() {
        return "<h3>" + title + "</h3>" +
                "<p><b>Artist:</b> " + artist + "</p>" +
                "<p><b>Price:</b> ₹" + price + "</p>";
    }