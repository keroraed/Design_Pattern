public class LibraryBookFactory {

    public static BookInterface createBook(String type, String title) {

        switch (type.toLowerCase()) {
            case "digital":
            case "ebook":
                return new EBook(title);

            case "print":
            case "physical":
                return new PhysicalBook(title);

            case "archive":
            case "historical":
                return new HistoricalBook(title);

            default:
                throw new IllegalArgumentException("Unsupported book type: " + type);
        }
    }
}