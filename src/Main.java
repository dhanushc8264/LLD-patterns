//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    ReportExportCreator exporter;
    String type = "EXCEL";

    if (type.equals("PDF")) {
        exporter = new PDFExportCreator();
    }
    else if (type.equals("EXCEL")) {
        exporter = new ExcelExportCreator();
    }
    else if (type.equals("CSV")) {
        exporter = new csvExportCreator();
    }
    else {
        throw new IllegalArgumentException("Invalid format");
    }

    exporter.export();
}
