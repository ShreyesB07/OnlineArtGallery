public class Painting extends Art {
    private String type;

    public Painting(String title, String artist, double price, String type) {
        super(title, artist, price);
        this.type = type;
    }

    @Override
    public String display() {
        return super.display() +
                "<p>Type: " + type + "</p>";
    }
}