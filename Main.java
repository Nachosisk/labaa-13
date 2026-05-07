
public class Main {
    public static void main(String[] args) {
        Milk z = new Milk("Молоко", "88", "2");
        Yogurt o = new Yogurt("Донисима ","67","6");
        Cheese v = new Cheese("Комомбер","100","8");
        People p = new People("Шурыгин Андрей Алексеевич ",16," Школьник ");
        Teacher p1 = new Teacher("Соловьева Е. А.", 31, "Зам директора ");
        Student p2 = new Student("Асанов П. П. ", 19, "староста");
        Pocupatel p3 = new Pocupatel("Конденсатор","1998","12","Кипишинов В. И", 21, "Инжинер");

    }
}
interface Tovar
{
    void  f (String name ,String price, String top );
}
interface  User
{
    void  f1 (String login, String pasvord);
}
class Milk implements  Tovar {
    String name;
    String prise;
    String top;

    Milk(String name, String prise, String top) {
        this.name = name;
        this.prise = prise;
        this.top = top;
    }

    public void f(String name, String prise, String top) {
        System.out.println("название -" + name + ", цена -" + prise + ", рейтинг -" + top);
    }
}
class  Yogurt extends  Milk{
    Yogurt(String name , String prise , String top){super(name, prise, top);}
    @Override
    public void f(String name, String prise, String top) {
        System.out.println("название -" + name + ", цена -" + prise + ", рейтинг -" + top);
    }
}
class Cheese extends  Milk {
    Cheese(String name , String prise , String top){super(name, prise, top);}
    @Override
    public void f(String name, String prise, String top) {
        System.out.println("название -" + name + ", цена -" + prise + ", рейтинг -" + top);
    }
}
class  People implements  User{
    String fio;
    int age ;
    String post;
    People (String fio, int age,String post) {
        this.fio = fio;
        this.age = age;
        this.post = post;
    }

    public void f1(String login, String pasvord){
        System.out.println("login" + login + ", pasvord "  + pasvord);
    }
}
class  Teacher extends  People
{
    Teacher (String fio , int age , String post){super( fio , age , post);}
    @Override
    public void f1(String login, String pasvord){
        System.out.println("login" + login + ", pasvord "  + pasvord);
    }

}
class  Student extends  People
{
    Student (String fio , int age , String post){super( fio , age , post);}
    @Override
    public void f1(String login, String pasvord){
        System.out.println("login" + login + ", pasvord "  + pasvord);
    }
}
class Pocupatel implements  Tovar, User {
    String name;
    String prise;
    String top;
    String fio;
    int age ;
    String post;

    Pocupatel (String name,String prise , String top, String fio , int age , String post )
    {
        this.name = name;
        this.prise = prise;
        this.top = top;
        this.fio = fio;
        this.age = age;
        this.post = post;

    }
    public void f(String name, String prise, String top) {
        System.out.println("название -" + name + ", цена -" + prise + ", рейтинг -" + top);
    }
    public void f1(String login, String pasvord) {
        System.out.println("login" + login + ", pasvord " + pasvord);
    }
    public  void  e (String name ,String fio)
    {
        System.out.printf("покупатель %s купил товар %S" ,fio , name);
    }
}