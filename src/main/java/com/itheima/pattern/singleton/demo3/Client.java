package com.itheima.pattern.singleton.demo3;


public class Client {
    public static void main(String[] args) {
        //创建单例类的对象
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        //判断获取到的两个是不是同一个对象
        System.out.println(s1 == s2);
    }
}
