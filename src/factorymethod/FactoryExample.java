package factorymethod;

public class FactoryExample {
    public static void main(String[] args) {
        DocumentFactory factory = new WordDocumentFactory();
        Document word = factory.createDocument();
        word.open();
        word.save();

        factory = new PdfDocumentFactory();
        Document pdf = factory.createDocument();
        pdf.open();
        pdf.save();
    }
}
