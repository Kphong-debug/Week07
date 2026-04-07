class Report{
    private String title, content;

    public Report(String title, String content){
        this.title = title;
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public String getTitle() {
        return title;
    }
}


interface ReportFormatter{
    String format(Report report);
}

class JsonMatter implements ReportFormatter{
    @Override
    public String format(Report report) {
        return "{\n" +
               "  \"title\": \"" + report.getTitle() + "\",\n" +
               "  \"content\": \"" + report.getContent() + "\"\n" +
               "}";
    }
}

class XmlMatter implements ReportFormatter{
    @Override
    public String format(Report report) {
        return "<Report>\n" +
               "  <Title>" + report.getTitle() + "</Title>\n" +
               "  <Content>" + report.getContent() + "</Content>\n" +
               "</Report>";
    }
}

class ReportService{
    private ReportFormatter reportFormatter;
    public ReportService(ReportFormatter reportFormatter){
        this.reportFormatter = reportFormatter;
    }
    
    public void export(Report data){
        System.out.println(reportFormatter.format(data));
    }
}
public class Main {
    public static void main(String[] args) {

        Report myReport = new Report("Báo cáo tiến độ bài tập lớn", "Hoàn thành 60%");

        ReportFormatter jsonexpert = new JsonMatter();
        ReportService jsonService = new ReportService(jsonexpert);
        jsonService.export(myReport);

        System.out.println();

        ReportFormatter xmlexpert = new XmlMatter();
        ReportService xmlService = new ReportService(xmlexpert);
        xmlService.export(myReport);

    }
}
