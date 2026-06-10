public class Sculpture extends Art {
    private String material;

    public Sculpture(String title, String artist, double price, String material) {
        super(title, artist, price);
        this.material = material;
    }

    @Override
    public String display() {
        return super.display() +
                "<p>Material: " + material + "</p>";
    }
}