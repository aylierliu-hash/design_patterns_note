package com.itheima.principles.demo3.before;

public class XiJieHardDisk {
    //存储数据的方法
    public void save(String data){
        System.out.println("使用希捷硬盘存储的数据为："+ data);
    }
    public String get(){
        System.out.println("使用希捷硬盘获得数据：");
        return "数据";
    }
}
