package com.itheima.controller;

import com.itheima.domain.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;

@Controller//设定SpringMvc的核心控制器bean
//@RequestMapping("/user")
public class UserController {

    /*@RequestMapping("/save")
    @ResponseBody//设置当前控制器方法响应内容为当前返回值，无需解析
    public String save(){
        System.out.println("user save ...");
        return "{'module':'user save'}";
    }

    @RequestMapping("/delete")
    @ResponseBody
    public String delete(){
        System.out.println("user delete ...");
        return "{'module':'user delete'}";
    }*/

   /* //GET/POST返回参数
    @RequestMapping("/commonParam")
    @ResponseBody
    public String commonParam(String name,int age){
        //Get发送单个请求
        System.out.println("普通参数传递 name ==> "+name);
        //Get发送多个参数
        System.out.println("普通参数传递 age ==> "+age);
        return "{'module':'commonParam'}";
    }*/

    /*//普通参数: 形参与地址参数名不一致的情况
    @RequestMapping("/commonParamDifferentName")
    @ResponseBody
    //形参和请求参数名不一致时，使用@RequestParam指定参数名
    public String commonParamDifferentName(@RequestParam("name") String userName, int age){
        System.out.println("普通参数传递 userName ==> "+userName);
        System.out.println("普通参数传递 age ==> "+age);
        return "{'module':'common param differentname'}";
    }*/

    /*//POJO参数：请求参数与形参对象中的属性对应即可完成参数传递
    @RequestMapping("/pojoParam")
    @ResponseBody
    public String pojoParam(User user){
        System.out.println("pojo参数传递 user ==> "+user);
        return "{'module':'pojo param'}";
    }*/

   /* //嵌套POJO参数：请求参数与形参对象中的属性对应即可完成参数传递
    //注意：请求参数key的名称要和POJO中的属性的名称一致，否则无法封装
    @RequestMapping("/pojoParam")
    @ResponseBody
    public String pojoParam(User user){
        System.out.println("pojo参数传递 user ==> "+user);
        return "{'module':'pojo param'}";
    }*/

   /* //数组参数：同名请求参数可以直接映射到对应名称的形参组对象中
    @RequestMapping("/arrayParam")
    @ResponseBody
    public String arrayParam(String[] likes){
        System.out.println("数组参数传递 likes ==> "+ Arrays.toString(likes));
        return "{'module':'array param'}";
    }*/

    //集合参数：同名请求参数可以使用@RequestParam注解映射到对应名称集合对象中作为数据
    //注意：集合保存普通参数：请求参数名与形参集合对象名相同且请求参数为多个，@RequestParam绑定参数关系
    //对于简单数据类型使用数组比集合简单点
    @RequestMapping("/listParam")
    @ResponseBody
    public String listParam(@RequestParam List<String> likes){
        System.out.println("集合参数传递 likes ==> "+likes);
        return "{'module':'list param'}";
    }

}
