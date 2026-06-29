package serialization_and_deserialization.serialzation;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class deserial {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        String path="C:\\Users\\bhanu\\IdeaProjects\\Day\\src\\serialization_and_deserialization\\serialzation\\file1.txt";
        FileInputStream fis=new FileInputStream(path);
        ObjectInputStream ois=new ObjectInputStream(fis);
        seriali s= (seriali) ois.readObject();
        s.display();
        ois.close();
        fis.close();
    }
}
