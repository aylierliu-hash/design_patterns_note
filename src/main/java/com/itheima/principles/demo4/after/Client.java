package com.itheima.principles.demo4.after;

import com.itheima.principles.demo4.before.HeimaSafetyDoor;

public class Client {
    public static void main(String[] args) {
        HeimaSafetyDoor door = new HeimaSafetyDoor();
        door.antiTheft();
        door.fireproof();
        door.waterproof();

        System.out.println("======================");

        ChuanzhiSafetyDoor chuanzhiSafetyDoor = new ChuanzhiSafetyDoor();
        chuanzhiSafetyDoor.fireProof();
        chuanzhiSafetyDoor.antiTheft();
    }
}
