interface fileExport{
    void export();
}

class PdfExport implements fileExport{
    @Override
    public void export() {
        System.out.println("Exporting to Pdf's file");
    }
}
class ExcelExport implements fileExport{
    @Override
    public void export() {
        System.out.println("Exporting to Excel's file");
    }
}

interface AppFactory{
    fileExport createExport();
}

class Excel implements AppFactory{
    @Override
    public fileExport createExport() {
        return new ExcelExport();
    }
}

class Pdf implements AppFactory{
    @Override
    public fileExport createExport() {
        return new PdfExport();
    }
}
public class AppExport{

    private fileExport fileExport;

    public AppExport(AppFactory uiFactory){
        fileExport = uiFactory.createExport();
    }

    public void Exporting(){
        fileExport.export();
    }
}