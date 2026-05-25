package com.itheima.principles.demo1;

/**
 * 测试类
 */
public class Client {
    public static void main(String[] args) {
        //创建搜狗输入法对象
        SougouInput input = new SougouInput();
        //创建默认皮肤
        DefaultSkin skin = new DefaultSkin();
        //创建黑马皮肤
        HeimaSkin heimaSkin = new HeimaSkin();

        //使用默认皮肤
        input.setSkin(skin);
        input.display();

        System.out.println("-------------------------");

        //使用黑马皮肤
        input.setSkin(heimaSkin);
        input.display();
    }
}
