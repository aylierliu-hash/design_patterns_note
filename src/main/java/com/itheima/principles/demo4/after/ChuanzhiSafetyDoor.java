package com.itheima.principles.demo4.after;

public class ChuanzhiSafetyDoor implements AntiTheft, FireProof{

    @Override
    public void antiTheft() {
        System.out.println("防盗");
    }

    @Override
    public void fireProof() {
        System.out.println("防火");
    }
}
