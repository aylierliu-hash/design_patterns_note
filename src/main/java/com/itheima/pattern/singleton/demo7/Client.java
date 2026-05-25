package com.itheima.pattern.singleton.demo7;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

//用序列化反序列化破坏单例
public class Client {
    static void main(String[] args) throws  Exception{
//        writeObject2File();
        readObjectFromFile();
        readObjectFromFile();

    }

    //向文件中读数据（对象）
    public static  void readObjectFromFile() throws Exception{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("C:\\Users\\Aylier\\Desktop\\a.txt"));
        Singleton instance = (Singleton) ois.readObject();
        System.out.println(instance);
        ois.close();
    }
    //向文件中写数据（对象）
    public static void writeObject2File() throws  Exception{
        //获取S对象
        Singleton s  = Singleton.getInstance();
        //创建对象输出流对象
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("C:\\Users\\Aylier\\Desktop\\a.txt"));
        //写对象
        oos.writeObject(s);
        //释放资源
        oos.close();
    }
}
