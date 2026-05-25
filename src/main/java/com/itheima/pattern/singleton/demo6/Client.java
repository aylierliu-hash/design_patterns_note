package com.itheima.pattern.singleton.demo6;



public class Client {
    static void main(String[] args) {
        Singleton s1 = Singleton.INSTANCE;
        Singleton s2 = Singleton.INSTANCE;

        System.out.println(s1 == s2);
    }
}
