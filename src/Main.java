public class Main {
    public static void main(String[] args) {

        LibraryService library = LibraryService.getInstance();

        library.addBook(LibraryBookFactory.createBook("digital", "Effective Java"));
        library.addBook(LibraryBookFactory.createBook("print", "Design Patterns"));
        library.addBook(LibraryBookFactory.createBook("archive", "The Renaissance"));

        User user = new User("Kerolos", true);

        library.borrowBook("Effective Java", user);
        library.borrowBook("Design Patterns", user);
        library.borrowBook("The Renaissance", user);

        library.returnBook("Design Patterns");
    }
}