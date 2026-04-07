import java.util.List;

class ReportTemplate implements Cloneable{
    private String title, footer;
    private List<String> sections;

    public ReportTemplate(String title, String footer){
        this.title = title;
        this.footer = footer;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setFooter(String footer){
        this.footer = footer;
    }

   @Override
   public ReportTemplate clone () {
       try {
        return (ReportTemplate) super.clone();
       } catch (CloneNotSupportedException e) {
        System.out.println("Cannot clone object");
        return null;
       }
   }

   @Override
   public String toString() {
       return this.title + " - " + this.footer;
   }
}
public class Main{
    public static void main(String[] args) {
        ReportTemplate originTemplate = new ReportTemplate("Java Basic", "1");

        ReportTemplate copyTemplate1 = originTemplate.clone();
        ReportTemplate copyTemplate2 = originTemplate.clone();

        copyTemplate1.setTitle("Lập trình oop");
        copyTemplate2.setTitle("Design Pattern");

        copyTemplate1.setFooter("2");
        copyTemplate2.setFooter("3");

        System.out.println(originTemplate.toString());
        System.out.println(copyTemplate1.toString());
        System.out.println(copyTemplate2.toString());
    }
}