import java.io.File ;
import java.io.FileNotFoundException ;
import java.util.Scanner;
public class ReadFile{
public static void main(String[] args){
try{
File file = new File("ReadFile.java");
Scanner sc = new Scanner(file);
while(sc.hasNextLine()){
String Line = sc.nextLine();
System.out.println(Line);
}}catch(FileNotFoundException e){
System.out.print("file not found");
}
}}