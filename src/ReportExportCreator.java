public interface ReportExportCreator {

        public ReportExporter createReportExport();

         default void export()
        {
            ReportExporter exporter = createReportExport();
            exporter.export();
        }

}
