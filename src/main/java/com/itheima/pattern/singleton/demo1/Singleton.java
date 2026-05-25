package com.itheima.pattern.singleton.demo1;
//饿汉式，静态成员变量的实现方式
public class Singleton {

    //1.私有构造方法
    private Singleton() {
    }

    //2.在本类中创建本类对象
    //这里使用静态是因为第三项使用了静态，而静态方法不能访问非静态方法，这是出于Java逻辑考虑设计
    private static  Singleton instance = new Singleton();

    //3.提供一个public的访问方式，让外界可以获取该对象
    //静态方法，因为要通过类访问，而不能通过对象访问
    public static Singleton getInstance() {
        return instance;
    }
}
