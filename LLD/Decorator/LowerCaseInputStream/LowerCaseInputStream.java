package LLD.Head_First_Design_Patterns.Chapter_3.LowerCaseInputStream;

public class LowerCaseInputStream extends java.io.FilterInputStream {
    public LowerCaseInputStream(java.io.InputStream in) {
        super(in);
    }

    public int read() throws java.io.IOException {
        int c = in.read();
        return (c == -1 ? c : Character.toLowerCase((char) c));
    }

    public int read(byte b[], int off, int len) throws java.io.IOException {
        int result = in.read(b, off, len);
        for (int i = off; i < off + result; i++) {
            b[i] = (byte) Character.toLowerCase((char) b[i]);
        }
        return result;
    }
    
}
