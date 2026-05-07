package com.demo;

// 学生实体类，封装学号和姓名
public class Student {
    // 私有成员变量
    private String sno;
    private String name;

    // 无参构造
    public Student() {}

    // 有参构造
    public Student(String sno, String name) {
        this.sno = sno;
        this.name = name;
    }

    // get/set方法
    public String getSno() {
        return sno;
    }

    public void setSno(String sno) {
        this.sno = sno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}