package serialization_and_deserialization.serialzation;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class main {
    public static void main(String[] args) throws IOException{
        seriali s=new seriali(1,"Bhanu");
        s.display();
        String path="C:\\Users\\bhanu\\IdeaProjects\\Day\\src\\serialization_and_deserialization\\serialzation\\file1.txt";
        FileOutputStream fos=new FileOutputStream(path);
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        oos.writeObject(s);
        oos.close();
        fos.close();
    }
}
