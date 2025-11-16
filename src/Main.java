import java.io.*;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String File_foto = "C:\\Users\\d5ysu\\Documents\\Lab\\foto.txt";
    private static final String Foto1 = "https://wallpapers.com/images/hd/welsh-cute-corgi-puppy-ywlt5fl2w927y6gy.jpg";
    private static final String Foto2 = "https://i.pinimg.com/736x/72/10/ce/7210cef5448648970e90646f0667545b.jpg";
    private static final String Foto3 = "https://i.pinimg.com/originals/66/13/06/6613061f237a064ba451d262ecfe55e1.jpg";
    private static final String PathFoto = "all_foto/";
    private static final ProcessHandle currentProcess = ProcessHandle.current();
    private static final List<Integer> process = new ArrayList<>();
    private static Process Foto1_1 = null;
    private static Process Foto2_2 = null;
    private static Process Foto3_3 = null;
    public static void main(String[] args) throws IOException{
        System.out.println("Скачивание фото");
        System.out.println("1. Скачать все фото");
        System.out.println("2. Скачать фото собачки");
        System.out.println("3. Скачать фото кошечки");
        System.out.println("4. Скачать фото ежика ");

        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();
        new File(PathFoto).mkdirs();

        if (input == 1) {
            Downloading(File_foto, PathFoto);
        } else if (input == 2) {
            DownloadingOne(Foto1, PathFoto +"foto1.jpg");
            Foto1_1 =open(PathFoto +"foto1.jpg", "Собачка");
        } else if (input == 3) {
            DownloadingOne(Foto2, PathFoto + "foto2.jpg");
            Foto2_2 = open(PathFoto + "foto2.jpg" , "Кошечка");
        } else if (input == 4) {
            DownloadingOne(Foto3, PathFoto + "foto3.jpg");
            Foto3_3 = open(PathFoto + "foto3.jpg", "Ежин");
        }else {
            System.out.println("Неверный ввод данных");
        }
        showProcessInfo();
    }
    static void Downloading (String way, String PathFoto){
        try(BufferedReader inFile = new BufferedReader(new FileReader(way))) {
            String url;
            int count = 0;
            while ((url = inFile.readLine())!= null){
                if(!url.trim().isEmpty()){
                    try{
                        String fileName = PathFoto + "foto"+ count + ".jpg";
                        downloadUsingNIO(url,fileName);
                        System.out.println("Успешно скачено: "+ fileName);
                        count ++;
                    }catch (Exception e){
                        System.err.println("Ошибка!");
                    }
                }
            }
            System.out.println("Всего скачено фото "+ count);
        }catch (IOException e){
            System.out.println("Ошибка при чтении файла "+ e.getMessage());
        }
    }
    static void DownloadingOne (String way,String PathFoto){
        try {
            downloadUsingNIO(way,PathFoto);
            System.out.println("Фото успешно скачено "+ PathFoto);
        }catch (IOException e ){
            System.err.println("Ошибка при загрузки файла "+ e.getMessage());
            e.printStackTrace();
        }
    }
    private static void downloadUsingNIO(String strUrl, String file) throws IOException{
        URL url = new URL(strUrl);
        try(ReadableByteChannel byteChannel = Channels.newChannel(url.openStream());
            FileOutputStream stream = new FileOutputStream(file)){
            stream.getChannel().transferFrom(byteChannel, 0,Long.MAX_VALUE);
        }
    }
    private static Process open(String filePath, String Name) throws IOException {
        File file = new File(filePath);
        if(file.exists()){
            ProcessBuilder pb = new ProcessBuilder();
            pb. command("cmd.exe", "/c", "start",filePath);
            System.out.println("Открыта фотография " + Name);
            return pb.start();
        }else {
            System.out.println("Файл не найден "+ filePath);
            return null;
        }
    }
    private static void showProcessInfo(){
        System.out.println("Информация о текущих процессах:");

        if(Foto1_1 != null && Foto1_1.isAlive()){
            System.out.println("Процесс 1, Собачка");
            System.out.println("PID : "+ Foto1_1.pid());
            process.add((int) Foto1_1.pid());
            System.out.println("Активен : " + Foto1_1.isAlive());
        }
        if(Foto2_2 != null && Foto2_2.isAlive()){
            System.out.println("Процесс 2, Кошечка");
            System.out.println("PID : "+ Foto2_2.pid());
            process.add((int) Foto2_2.pid());
            System.out.println("Активен : " + Foto2_2.isAlive());
        }
        if(Foto3_3!= null && Foto3_3.isAlive()){
            System.out.println("Процесс 3, Ежик");
            System.out.println("PID : "+ Foto3_3.pid());
            process.add((int) Foto3_3.pid());
            System.out.println("Активен : " + Foto3_3.isAlive());
        }
        System.out.println("Текущий PID: " + currentProcess.pid());
        System.out.println("Активен: " + currentProcess.isAlive());
        System.out.println("Дочерние процессы: " + currentProcess.children().count());
        System.out.println("Информация: " + currentProcess.info());
        System.out.println("Список PID процессов: " + process);
    }
}