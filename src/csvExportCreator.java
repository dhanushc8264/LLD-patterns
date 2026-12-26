public class csvExportCreator implements ReportExportCreator{

    @Override
    public ReportExporter createReportExport() {
        IO.println("CSV export created");
        return new CSVExporter();
    }
}
