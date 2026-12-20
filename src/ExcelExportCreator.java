public class ExcelExportCreator implements ReportExportCreator{

    @Override
    public ReportExporter createReportExport() {
        IO.println("Excel export created");
        return new ExcelExporter();
    }
}
