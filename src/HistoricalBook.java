public class HistoricalBook extends Book {

    public HistoricalBook(String title) {
        super(title);
    }

    @Override
    public void borrowBook(User user) {
        System.out.println("Historical Book: " + getTitle() + " can only be viewed.");
    }
}