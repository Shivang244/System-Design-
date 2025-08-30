package LLD.Head_First_Design_Patterns.Chapter_3.EncryptionDecryptionDecorators;

public class Client {
    public static void main(String[] args) {
        String salaryRecords = "Name,Salary\nJohn Smith,100000\nSteven Jobs,912000";
        DataSource plain = new FileDataSource("out/OutputDemo.txt");
        DataSourceDecorator encoded = new EncryptionDecorator(plain);
        DataSourceDecorator compressed = new CompressionDecorator(encoded);
        
        compressed.writeData(salaryRecords);
        
        DataSource plainRead = new FileDataSource("out/OutputDemo.txt");
        System.out.println("- Input ----------------");
        System.out.println(salaryRecords);
        System.out.println("- Encoded --------------");
        System.out.println(plainRead.readData());
        System.out.println("- Decoded --------------");
        System.out.println(encoded.readData());
        System.out.println("- Decompressed ---------");
        System.out.println(compressed.readData());
    }
    
}
