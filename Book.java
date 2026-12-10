class Book
{
    private String bookName;
    private String author;
    private int bookId;

    public void setBookName(String name)
    {
        bookName = name;
    }

    public void setAuthor(String a)
    {
        author = a;
    }

    public void setBookId(int id)
    {
        bookId = id;
    }

    public String getBookName()
    {
        return bookName;
    }

    public String getAuthor()
    {
        return author;
    }

    public int getBookId()
    {
        return bookId;
    }

    void displayBook()
    {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
    }
}