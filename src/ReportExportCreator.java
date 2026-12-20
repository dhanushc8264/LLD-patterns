public interface ReportExportCreator {

        public ReportExporter createReportExport();

         default void export(String type)
        {
            ReportExporter exporter = createReportExport();
            exporter.export();
        }

}
