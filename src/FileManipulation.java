import java.io.*;

class FileManipulation
{
    static void main() {
        String Brackets = "File.txt";
        String Content = "Hello World";

        wrtingFile (Brackets, Content);

        String readedContent = readFile(Brackets);

        System.out.println("Content read: " +
                readedContent);
    }
     public static void wrtingFile (String Brackets, String Content)
     {
        try
        {
            FileWriter write = new FileWriter(Brackets);
            write.write(Content);
            write.close();
            System.out.println("File successively wrote");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

     }

    public static String readFile(String  Content)
    {
        StringBuilder inside = new StringBuilder();
        try
        {
            FileReader read =  new FileReader(Content);
            int data;

            while ((data = read.read()) != -1)
            {
                inside.append((char) data);

            }
            read.close();


        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return inside.toString();
    }


}



