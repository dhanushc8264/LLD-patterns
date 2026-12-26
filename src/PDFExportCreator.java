public class PDFExportCreator implements ReportExportCreator {
    @Override
    public ReportExporter createReportExport() {
        IO.println("PDF export created");
        return new PDFExporter();
    }
}
