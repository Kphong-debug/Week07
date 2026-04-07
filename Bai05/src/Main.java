public class Main {
    public static void main(String[] args) {
        //Logger
        Logger logger = Logger.getInstance();
        System.out.println(logger.toString());
        System.out.println();

        //PdfExport và ExcelExport
        AppFactory pdfFactory = new Pdf();
        AppFactory excelFactory = new Excel();
        AppExport pdf = new AppExport(pdfFactory);
        AppExport excel = new AppExport(excelFactory);
        
        pdf.Exporting();
        excel.Exporting();
        System.out.println();
        
        //Adapter
        Player player = new Adapter();
        player.play("Kphong");

        //Procotype
        System.out.println();
        Student student1 = new Student("001", "Nguyễn Văn A", 3.5);
        Student student2 = student1.clone();
        Student student3 = student1.clone();
        student2.setName("Trần Thị B");
        student3.setName("Lê Văn C");
        student3.setGpa(4.0);
        System.out.println(student1.toString());
        System.out.println(student2.toString());
        System.out.println(student3.toString());
    }   
}
