public class novel {
    public static void main(String[] args) {
        
    }
    // Atribut
    private int ISBN;
    private String title;
    private String author;
    private String genre;
    private double price;

    // Constructor
    public novel(int ISBN, String title, String author, String genre, double price) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }

    // Getter dan Setter
    public int getISBN() { return ISBN; }
    public void setISBN(int ISBN) { this.ISBN = ISBN; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // Method display
    public void display() {
        System.out.println("ISBN   : " + ISBN);
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Genre  : " + genre);
        System.out.println("Price  : Rp" + price);
        System.out.println("------------------------------");
    }
}