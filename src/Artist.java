public class Artist {
    private String name;
    private String country;

    public Artist(String name, String country) {
        this.name = name;
        this.country = country;
    }

    public String getDetails() {
        return name + " (" + country + ")";
    }
}