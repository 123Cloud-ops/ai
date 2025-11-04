// -*- coding: utf-8 -*-
import java.util.HashMap;
import java.util.Map;

/**
 * 抽象产品接口 - 人
 */
interface Person {
    String getGender();
    String getSkinColor();
    String getDescription();
}

/**
 * 具体产品类 - 白种人
 */
class WhitePerson implements Person {
    private final String gender;
    
    public WhitePerson(String gender) {
        this.gender = gender;
    }
    
    @Override
    public String getGender() {
        return gender;
    }
    
    @Override
    public String getSkinColor() {
        return "白";
    }
    
    @Override
    public String getDescription() {
        return gender + "性白种人";
    }
}

/**
 * 具体产品类 - 黑种人
 */
class BlackPerson implements Person {
    private final String gender;
    
    public BlackPerson(String gender) {
        this.gender = gender;
    }
    
    @Override
    public String getGender() {
        return gender;
    }
    
    @Override
    public String getSkinColor() {
        return "黑";
    }
    
    @Override
    public String getDescription() {
        return gender + "性黑种人";
    }
}

/**
 * 具体产品类 - 黄种人
 */
class YellowPerson implements Person {
    private final String gender;
    
    public YellowPerson(String gender) {
        this.gender = gender;
    }
    
    @Override
    public String getGender() {
        return gender;
    }
    
    @Override
    public String getSkinColor() {
        return "黄";
    }
    
    @Override
    public String getDescription() {
        return gender + "性黄种人";
    }
}

/**
 * 抽象工厂接口 - 人物工厂
 */
interface PersonFactory {
    Person createWhitePerson();
    Person createBlackPerson();
    Person createYellowPerson();
    String getFactoryGender();
}

/**
 * 具体工厂类 - 男性工厂
 */
class MaleFactory implements PersonFactory {
    private static final String GENDER = "男";
    
    @Override
    public Person createWhitePerson() {
        return new WhitePerson(GENDER);
    }
    
    @Override
    public Person createBlackPerson() {
        return new BlackPerson(GENDER);
    }
    
    @Override
    public Person createYellowPerson() {
        return new YellowPerson(GENDER);
    }
    
    @Override
    public String getFactoryGender() {
        return GENDER;
    }
}

/**
 * 具体工厂类 - 女性工厂
 */
class FemaleFactory implements PersonFactory {
    private static final String GENDER = "女";
    
    @Override
    public Person createWhitePerson() {
        return new WhitePerson(GENDER);
    }
    
    @Override
    public Person createBlackPerson() {
        return new BlackPerson(GENDER);
    }
    
    @Override
    public Person createYellowPerson() {
        return new YellowPerson(GENDER);
    }
    
    @Override
    public String getFactoryGender() {
        return GENDER;
    }
}

/**
 * 工厂提供者类 - 负责创建并返回相应的工厂实例
 */
class PersonFactoryProvider {
    private static final Map<String, PersonFactory> factories = new HashMap<>();
    
    static {
        // 初始化工厂实例
        factories.put("男", new MaleFactory());
        factories.put("女", new FemaleFactory());
    }
    
    /**
     * 根据性别获取对应的人物工厂
     * @param gender 性别
     * @return 对应的人物工厂实例
     */
    public static PersonFactory getFactory(String gender) {
        PersonFactory factory = factories.get(gender);
        if (factory == null) {
            throw new IllegalArgumentException("不支持的性别类型: " + gender);
        }
        return factory;
    }
    
    /**
     * 获取所有支持的性别类型
     * @return 支持的性别类型数组
     */
    public static String[] getSupportedGenders() {
        return factories.keySet().toArray(new String[0]);
    }
}

/**
 * 人物系统演示类 - 程序入口
 */
public class PersonSystem {
    public static void main(String[] args) {
        System.out.println("=== 抽象工厂模式演示 - 人物等级结构 ===");
        System.out.println("支持的性别: " + String.join(", ", PersonFactoryProvider.getSupportedGenders()));
        System.out.println("支持的肤色: 白, 黑, 黄");
        
        // 演示男性工厂
        PersonFactory maleFactory = PersonFactoryProvider.getFactory("男");
        System.out.println("\n--- " + maleFactory.getFactoryGender() + "性人物演示 ---");
        displayPerson(maleFactory.createWhitePerson());
        displayPerson(maleFactory.createBlackPerson());
        displayPerson(maleFactory.createYellowPerson());
        
        // 演示女性工厂
        PersonFactory femaleFactory = PersonFactoryProvider.getFactory("女");
        System.out.println("\n--- " + femaleFactory.getFactoryGender() + "性人物演示 ---");
        displayPerson(femaleFactory.createWhitePerson());
        displayPerson(femaleFactory.createBlackPerson());
        displayPerson(femaleFactory.createYellowPerson());
        
        // 输出图表结构对应关系
        System.out.println("\n=== 等级结构图对应关系 ===");
        System.out.println("\t肤色");
        System.out.println("\t↑");
        System.out.println("\t黄 - " + femaleFactory.createYellowPerson().getDescription() + " | " + maleFactory.createYellowPerson().getDescription());
        System.out.println("\t黑 - " + femaleFactory.createBlackPerson().getDescription() + " | " + maleFactory.createBlackPerson().getDescription());
        System.out.println("\t白 - " + femaleFactory.createWhitePerson().getDescription() + " | " + maleFactory.createWhitePerson().getDescription());
        System.out.println("\t└────────────────→ 性别");
        System.out.println("\t\t  女        男");
    }
    
    /**
     * 显示人物信息
     * @param person 人物实例
     */
    private static void displayPerson(Person person) {
        System.out.println("- " + person.getDescription() + " [性别: " + person.getGender() + ", 肤色: " + person.getSkinColor() + "]");
    }
}