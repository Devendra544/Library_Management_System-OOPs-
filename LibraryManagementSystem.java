import java.util.*;
class Main {
    public static void main(String[] args) {
        
        Library cityLib=new Library("City Library");
        Library schoolLib=new Library("School Library");
        Book book1=new Book("Core java","Liyakhath",cityLib);
        Book book2=new Book("DSA"," Santhosh",cityLib);
        
        Member stuMem=new StudentMember("Deva",64);
        Member facMem=new FacultyMember("Ravindra","CSE");
        
        OnlineLibraryService onl=new OnlineLibraryService();
        onl.borrowBook(book1,stuMem);
        onl.borrowBook(book2,facMem);
        
        PhysicalLibraryService ph=new PhysicalLibraryService();
        ph.borrowBook(book1,stuMem);
        
        cityLib.allAvailableBooks();
        schoolLib.allAvailableBooks();
        
        LibrarySystem libSys=new LibrarySystem();
        libSys.allAvailableLibraries();
        
        libSys.searchBook("Core Java");

    }
}
class LibrarySystem
{
    private static List<Library> allLibraries=new ArrayList<>();
    public static void registerLibrary(Library library)
    {
        allLibraries.add(library);
    }
    public void allAvailableLibraries()
    {
        System.out.println("All Avaliable Libraries are: ");
        for(Library lib: allLibraries)
        {
            System.out.println("==> "+lib.getLibraryName());
        }
    }
    
    public void searchBook(String title)
    {
        for(Library lib:allLibraries)
        {
            Book found=lib.findBook(title);
            if(found!=null)
            {
                System.out.println("The Book: "+found.getTitle()+" was found in: "+lib.getLibraryName());
                break;
            }
            else
            {
                System.out.println("The Book was not Found");
            }
        }
    }
}
class Library
{
    private String libraryName;
    List<Book> booksList=new ArrayList<>();
    public Library(String libraryName)
    {
        this.libraryName=libraryName;
        LibrarySystem.registerLibrary(this);
    }
    public String getLibraryName()
    {
        return libraryName;
    }
    public void addBook(Book book)
    {
        booksList.add(book);
    }
    public void allAvailableBooks()
    {
        System.out.println("The Books that are Available are: ");
        for(Book b:booksList)
        {
            System.out.println("==> Book Name: "+b.getTitle()+" and Author is : "+b.getAuthor());
        }
    }
    public Book findBook(String title)
    {
        for(Book b:booksList)
        {
            if(b.getTitle().equalsIgnoreCase(title))
            {
                return b;
            }
        }
        return null;
    }
}
abstract class LibraryService
{
    abstract void borrowBook(Book book,Member member);
    abstract void returnBook(Book book);
}
class Book
{
    private String title;
    private String author;
    private Member borrowedBy;
    
    
    public Book(String title,String author,Library library)
    {
        this.title=title;
        this.author=author;
        this.borrowedBy=null;
        library.addBook(this);
    }
    public String getTitle()
    {
        return title;
    }
    public String getAuthor()
    {
        return author;
    }
    public Member getBorrowedBy()
    {
        return borrowedBy;
    }
    public void setBorrowedBy(Member borrowedBy)
    {
        this.borrowedBy=borrowedBy;
    }
    public boolean isAvailable()
    {
        return borrowedBy==null;
    }
}
class Member
{
   private String name;
   public Member(String name)
   {
       this.name=name;
   }
   public String getName()
   {
       return name;
   }
   public void payFees()
   {
       System.out.println("Member Payes Fees");
   }
   
}
class StudentMember extends Member
{
    private int rollNo;
    public StudentMember(String name,int rollNo)
    {
        super(name);
        this.rollNo=rollNo;
    }
    public void payFees()
    {
        System.out.println(getName()+" has Payed fees(Student Discount)");
    }
}
class FacultyMember extends Member
{
    private String dept;
    public FacultyMember(String name,String dept)
    {
        super(name);
        this.dept=dept;
    }
    public void payFees()
    {
        System.out.println(getName()+" took freely under Faculty Section");
    }
    
}
class OnlineLibraryService extends LibraryService
{
    public void borrowBook(Book book,Member member)
    {
        if(book.isAvailable())
        {
            book.setBorrowedBy(member);
            System.out.println("The Book: "+book.getTitle()+" is taking by: "+book.getBorrowedBy().getName()+" from Online Library service");
        }
        else
        {
            System.out.println("The Booked is already Borrowed by : "+book.getBorrowedBy().getName());
        }
    }
    public void returnBook(Book book)
    {
        if(!book.isAvailable())
        {
            System.out.println("The "+book.getTitle()+" book is returning by "+book.getBorrowedBy().getName()+" to Online Library Service");
            book.setBorrowedBy(null);
        }
        else
        {
            System.out.println("The book is not taken by anyone, the book is still Available at Online Library Service");
        }
    }
}
class PhysicalLibraryService extends LibraryService
{
    public void borrowBook(Book book,Member member)
    {
        if(book.isAvailable())
        {
            book.setBorrowedBy(member);
            System.out.println("The Book: "+book.getTitle()+" is taking by: "+book.getBorrowedBy().getName()+" from Physical Library Service");
        }
        else
        {
            System.out.println("The Book is already Borrowed by : "+book.getBorrowedBy().getName());
        }
    }
    public void returnBook(Book book)
    {
        if(!book.isAvailable())
        {
            System.out.println("The "+book.getTitle()+" book is returning by "+book.getBorrowedBy().getName()+" to Physical Library Service");
            book.setBorrowedBy(null);
        }
        else
        {
            System.out.println("The book is not taken by anyone, the book is still Available in Phisical Library Service");
        }
    }
}
