package com.itheima.pattern.singleton.demo8;

import java.io.Serializable;

//静态内部类方法
public class Singleton implements Serializable {
    //私有构造方法
    private Singleton() {}

    private static class SingletonHolder {
        private static final Singleton INSTANCE = new Singleton();
    }

    //提供公共的访问对象
    public static Singleton getInstance() {
        return SingletonHolder.INSTANCE;
    }
}
