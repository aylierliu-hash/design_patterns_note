package com.itheima.pattern.singleton.demo4;

//懒汉式，方式二
public class Singleton {

    //私有构造方法
    private Singleton() {
    }

    //声明单例类变量
    private static volatile Singleton instance;

    //提供一个public的访问方式，让外界可以获取该对象
    public static Singleton getInstance() {
        if (instance == null) {
            //通过两个if语句，实现初始化和读操作的“分类执行”
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

