package com.itheima.principles.demo2.after;

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.setLength(20);
        r.setWidth(10);

        resize(r);
        printLengthAndWidth(r);
    }

    //扩宽的方法

    /**
     * 因为没有继承关系，所以正方形传入不了，所以没有刚刚的问题
     * @param rectangle
     */
    public static void resize(Rectangle rectangle){
        while(rectangle.getLength() >= rectangle.getWidth()){
            rectangle.setWidth(rectangle.getWidth() + 1);
        }
    }

    //打印长和宽
    public static void printLengthAndWidth(Quadrilateral quadrilateral){
        System.out.println(quadrilateral.getLength());
        System.out.println(quadrilateral.getWidth());
    }
}
