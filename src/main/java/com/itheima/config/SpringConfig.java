/*
package com.itheima.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.stereotype.Controller;

@Configuration
//excludeFilters属性： 设置扫描加载到bean时，排出的过滤规则
//type属性：设置排除规则，当前使用按照bean定义的注解类型 进行排除
//ANNOTATION: 按照注解排除(重点记这个，其余了解)
//ASSIGNABLE_TYPE:按照指定的类型过滤
//ASPECTJ：按照Aspectj表达式排除，基本不用
//REGEX:按照正则表达式排除
//CUSTOM:按照自定义规则删除
//classes属性：设置排除的具体注解类，当前设置排除@Controller定义的bean
@ComponentScan(value = "com.itheima",excludeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION,classes = Controller.class))
public class SpringConfig {

}
*/
