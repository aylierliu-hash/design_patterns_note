package com.itheima.principles.demo3.after;

public class ComputerDemo {
    public static void main(String[] args) {
        Computer c = new Computer();
        HardDisk hardDisk = new XiJieHardDisk();//这里重点注意，接口不能实例化（本质是抽象的）
        Cpu cpu = new IntelCpu();
        Memory memory = new KingstonMemory();

        c.setHardDisk(hardDisk);
        c.setCpu(cpu);
        c.setMemory(memory);

        c.run();

    }
}
