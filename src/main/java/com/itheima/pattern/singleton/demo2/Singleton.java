package com.itheima.pattern.singleton.demo2;

public class Singleton {
    //饿汉式，静态代码块的实现方式

    //私有构造方法
    private Singleton() {}

    //声明类的对象
    private static Singleton instance;

    //在静态代码块中进赋值
    static {
        instance = new Singleton();
    }
    //提供获取方法
    public static Singleton getInstance() {
        return instance;
    }
}
