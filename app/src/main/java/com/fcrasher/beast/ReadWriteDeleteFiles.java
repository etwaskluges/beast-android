package com.fcrasher.beast;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;

import android.content.Context;
public class ReadWriteDeleteFiles {
    private Context context;
    private FileOutputStream os = null;
    private Writer writer = null;
    private FileInputStream is = null;
    private InputStreamReader isr = null;
    private BufferedReader br = null;
    private String user;
    public ReadWriteDeleteFiles(Context context) {
        this.context = context;
    }
    public void writefile(String zuschreibendedaten,String filename) {
        try {
//FileOutputStream setzt den File Namen fest und die Zugriffsrechte
//Mode Private: Zugriff nur innerhalb dieser Anwendung erlaubt
//Mode Append: Daten an bestehender Datei anhängen
            os = context.getApplicationContext().openFileOutput(filename,
                    Context.MODE_PRIVATE);
            writer = new OutputStreamWriter(os);
            writer.write(zuschreibendedaten);
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public String readfile() {
        try {
//FileInputStream: Datei Zugriff
            is = context.getApplicationContext().openFileInput("eingabe");
//InputStreamReader: Unterstützung von Unicode (mehreren Sprachen)
            isr = new InputStreamReader(is);
//BufferedReader zum zeilenweise aus
            br = new BufferedReader(isr);
            user = br.readLine();
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
    public void deletefile(String filename) {

            context.deleteFile(filename);

    }
    public void addfile(String butinfo,String filename) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy;HH:mm:ss");
        String format = simpleDateFormat.format(new Date());
        try {
            File traceFile = new File (context.getApplicationContext().getExternalFilesDir(null),filename);
            BufferedWriter bw = new BufferedWriter(new FileWriter(traceFile, true));
            bw.write(butinfo+";"+format);
            bw.newLine();
            bw.close();
            System.out.println("WORKING");
        }
        catch (Exception e){
            System.out.println("ERROR-ADDING");
        }


    }
    public void addrating(String butinfo,String filename) {
        try {
            File traceFile = new File (context.getApplicationContext().getExternalFilesDir(null),filename);
            BufferedWriter bw = new BufferedWriter(new FileWriter(traceFile, true));
            bw.write("-"+butinfo+"-");
            bw.newLine();
            bw.close();
            System.out.println("WORKING");
        }
        catch (Exception e){
            System.out.println("ERROR-ADDING");
        }


    }
    public void deladdfile(String filename) {
        File file = new File (context.getApplicationContext().getExternalFilesDir(null),filename);
        file.delete();
        System.out.println("DELL_NICU");
    }


}