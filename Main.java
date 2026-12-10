public class Main
{
    public static void main(String args[])
    {
        Book b1 = new Book();

        b1.setBookId(101);
        b1.setBookName("Java Programming");
        b1.setAuthor("James");

        Library l1 = new Library();

        l1.addBook(b1);

        User u1 = new User();

        u1.userId = 1;
        u1.userName = "Thamarai";

        u1.borrowBook();
        u1.returnBook();
    }
}