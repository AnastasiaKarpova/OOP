//public class FileLogger {
//    void log(String msg){
//        System.out.println("FILE: " + msg);
//    }
//}
public class FileLogger implements Logger{
    @Override
    public void log(String msg){
        System.out.println("FILE: " + msg);
    }
}
