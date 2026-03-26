public class PhysicalBook extends Book {

    public PhysicalBook(String title) {
        super(title);
    }

    @Override
    public void borrowBook(User user) {
        if (isAvailable()) {
            markBorrowed();
            System.out.println(user.getName() + " borrowed Physical Book: " + getTitle());
        } else {
            System.out.println(getTitle() + " is not available.");
        }
    }
}