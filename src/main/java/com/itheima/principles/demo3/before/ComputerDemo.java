package com.itheima.principles.demo3.before;

public class ComputerDemo {
    public static void main(String[] args) {
        Computer c  = new Computer();
        XiJieHardDisk hardDisk = new XiJieHardDisk();
        IntelCpu cpu = new IntelCpu();
        KingstonMemory memory = new KingstonMemory();
        c.setHardDisk(hardDisk);
        c.setCpu(cpu);
        c.setMemory(memory);

        //运行计算机
        c.run();
    }
}
