package LLD.Head_First_Design_Patterns.Chapter_3.EncryptionDecryptionDecorators;

public interface DataSource {
    void writeData(String data);
    String readData();
    
}
