package com.itheima.principles.demo5;

public class Client {
    public static void main(String[] args) {
        Agent agent = new Agent();
        //创建明星对象并设置
        Star star = new Star("刘德华");
        agent.setStar(star);
        //创建粉丝对象
        Fans fans = new Fans("张三");
        agent.setFans(fans);
        //创建媒体对象
        Company company = new Company("黑马媒体公司");
        agent.setCompany(company);

        agent.meeting();
        agent.business();
    }
}
