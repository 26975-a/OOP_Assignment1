package _26975.q8;

public class Book extends Section {
    private String title;
    private String author;
    private String ISBN;

    public Book(int id, String libraryName, String location, String phoneNumber,
                String sectionName, String sectionCode,
                String title, String author, String ISBN) throws LibraryDataException {
        super(id, libraryName, location, phoneNumber, sectionName, sectionCode);
        if(title == null || title.isEmpty()) throw new LibraryDataException("Book title required");
        if(author == null || author.isEmpty()) throw new LibraryDataException("Author required");
        if(ISBN == null || ISBN.length() < 10) throw new LibraryDataException("ISBN invalid");
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getISBN() { return ISBN; }
}