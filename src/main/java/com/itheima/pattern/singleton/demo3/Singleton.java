package com.itheima.pattern.singleton.demo3;
//懒汉式，方式一，线程不安全
public class Singleton {

    //私有构造方法
    private Singleton() {
    }

    //声明单例类变量
    private static Singleton instance ;

    //提供一个public的访问方式，让外界可以获取该对象
    public static synchronized Singleton getInstance() {

        //判断instance是否为null，若为真，则还未创建，则可以创建
        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }
}
