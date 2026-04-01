package classAndObject;

public class isbook {//instance variable
    static int totalNoOfbooks;
    String tittle;

    String author;
    float isbn;
    boolean isBorrowed;

    // static variable;
    static{
        totalNoOfbooks = 0;

    }
    {
        totalNoOfbooks++;
    }
    public isbook(String tittle,String author,float isbn){
        this.tittle = tittle;
        this.author = author;
        this.isbn = isbn;

    }
    isbook(String tittle){
        this(tittle,"Unknown",00);

    }
    static int getTotalNoOfbooks(){
        return totalNoOfbooks;

    }
    void borrowBook(){
        if(isBorrowed){
            System.out.println("your book is already borrowed");

        }else{
            isBorrowed = true;

            System.out.println("enjoy your "+tittle);
        }

    }
    void returnBook (){
        if(isBorrowed){
            this.isBorrowed = false;
            System.out.println("hope you enjoy the book");
        }else{

            System.out.println("already book in the library");
        }

    }
    public static void main(String[]args){
        isbook book = new isbook("tree","sahil",2);
        isbook book1 = new isbook("my first book");
        System.out.println(isbook.getTotalNoOfbooks());
        book.borrowBook();
        book1.borrowBook();
        book1.returnBook();
        book.borrowBook();
        book.returnBook();
        book.returnBook();

    }
}
