import java.io.*;
class FileCopy {
  public static void main(String args[]){
    try{
        FileReader fr=new FileReader("source.txt");
        FileWriter fw=new FileWriter("dest.tx");
        int ch;
        while((ch=fr.read())!=-1){
            fw.write(ch);
        }
        fr.close();
        fw.close();
    } catch(IOException e){
        System.out.println(e);
    }
  }
}
