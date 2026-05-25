package com.itheima.pattern.singleton.demo7;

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

    //添加方法从而保护单例模式
    //进行反序列化时，会自动调用改方法，将该方法的返回值直接返回
    public Object readResolve(){
        return SingletonHolder.INSTANCE;
    }
}
