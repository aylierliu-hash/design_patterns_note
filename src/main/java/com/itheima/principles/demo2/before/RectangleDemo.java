package com.itheima.principles.demo2.before;

public class RectangleDemo {

    public static void main(String[] args) {
        //创建长方形对象
        Rectangle r = new Rectangle();
        //设置长宽
        r.setLength(20);
        r.setWidth(10);
        //调用resize方法进行扩宽
        resize(r);
        //输出结果
        printLengthAndWidth(r);

        System.out.println("===============");

        //创建正方型对象
        Square s = new Square();
        s.setLength(10);

        resize(s);

        printLengthAndWidth(s);
        //注意这里，代码会一直运行直到溢出错误

    }

    //扩宽方法
    public static void resize(Rectangle rectangle){
        //如果宽比长小，进行拓宽操作
        /**
         * 这里的作用不太明细，不过只是一个案例就不管那么多了
         *弹幕里说可能有动画效果，我在想是不是例如手动改变截图框大小时，调用类似方法，达到逐步改变流畅动画的效果
         */
        while(rectangle.getLength() >= rectangle.getWidth()){
            rectangle.setWidth(rectangle.getWidth() + 1);
        }
    };

    //打印长宽
    public static void printLengthAndWidth(Rectangle rectangle){
        System.out.println(rectangle.getLength());
        System.out.println(rectangle.getWidth());
    }
}
