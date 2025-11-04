// -*- coding: utf-8 -*-

/**
 * 抽象产品接口 - 人类
 */
interface Human {
    String getSkinColor();
    void speak();
    String getGender();
}

/**
 * 抽象产品接口 - 男性
 */
interface Male extends Human {
    void beard();
    String getGender();
}

/**
 * 抽象产品接口 - 女性
 */
interface Female extends Human {
    void makeup();
    String getGender();
}

/**
 * 具体产品类 - 黄色男性
 */
class YellowMale implements Male {
    @Override
    public String getSkinColor() {
        return "黄色";
    }
    
    @Override
    public void speak() {
        System.out.println("黄色男性在说话");
    }
    
    @Override
    public void beard() {
        System.out.println("黄色男性在刮胡子");
    }
    
    @Override
    public String getGender() {
        return "男性";
    }
    
    @Override
    public String toString() {
        return "YellowMale{skinColor='黄色', gender='男性'}";
    }
}

/**
 * 具体产品类 - 黄色女性
 */
class YellowFemale implements Female {
    @Override
    public String getSkinColor() {
        return "黄色";
    }
    
    @Override
    public void speak() {
        System.out.println("黄色女性在说话");
    }
    
    @Override
    public void makeup() {
        System.out.println("黄色女性在化妆");
    }
    
    @Override
    public String getGender() {
        return "女性";
    }
    
    @Override
    public String toString() {
        return "YellowFemale{skinColor='黄色', gender='女性'}";
    }
}

/**
 * 具体产品类 - 黑色男性
 */
class BlackMale implements Male {
    @Override
    public String getSkinColor() {
        return "黑色";
    }
    
    @Override
    public void speak() {
        System.out.println("黑色男性在说话");
    }
    
    @Override
    public void beard() {
        System.out.println("黑色男性在刮胡子");
    }
    
    @Override
    public String getGender() {
        return "男性";
    }
    
    @Override
    public String toString() {
        return "BlackMale{skinColor='黑色', gender='男性'}";
    }
}

/**
 * 具体产品类 - 黑色女性
 */
class BlackFemale implements Female {
    @Override
    public String getSkinColor() {
        return "黑色";
    }
    
    @Override
    public void speak() {
        System.out.println("黑色女性在说话");
    }
    
    @Override
    public void makeup() {
        System.out.println("黑色女性在化妆");
    }
    
    @Override
    public String getGender() {
        return "女性";
    }
    
    @Override
    public String toString() {
        return "BlackFemale{skinColor='黑色', gender='女性'}";
    }
}

/**
 * 具体产品类 - 白色男性
 */
class WhiteMale implements Male {
    @Override
    public String getSkinColor() {
        return "白色";
    }
    
    @Override
    public void speak() {
        System.out.println("白色男性在说话");
    }
    
    @Override
    public void beard() {
        System.out.println("白色男性在刮胡子");
    }
    
    @Override
    public String getGender() {
        return "男性";
    }
    
    @Override
    public String toString() {
        return "WhiteMale{skinColor='白色', gender='男性'}";
    }
}

/**
 * 具体产品类 - 白色女性
 */
class WhiteFemale implements Female {
    @Override
    public String getSkinColor() {
        return "白色";
    }
    
    @Override
    public void speak() {
        System.out.println("白色女性在说话");
    }
    
    @Override
    public void makeup() {
        System.out.println("白色女性在化妆");
    }
    
    @Override
    public String getGender() {
        return "女性";
    }
    
    @Override
    public String toString() {
        return "WhiteFemale{skinColor='白色', gender='女性'}";
    }
}

/**
 * 抽象工厂接口 - 人类工厂
 */
interface HumanFactory {
    Male createMale();
    Female createFemale();
    String getFactoryType();
}

/**
 * 具体工厂类 - 黄色人种工厂
 */
class YellowHumanFactory implements HumanFactory {
    @Override
    public Male createMale() {
        return new YellowMale();
    }
    
    @Override
    public Female createFemale() {
        return new YellowFemale();
    }
    
    @Override
    public String getFactoryType() {
        return "黄色人种";
    }
}

/**
 * 具体工厂类 - 黑色人种工厂
 */
class BlackHumanFactory implements HumanFactory {
    @Override
    public Male createMale() {
        return new BlackMale();
    }
    
    @Override
    public Female createFemale() {
        return new BlackFemale();
    }
    
    @Override
    public String getFactoryType() {
        return "黑色人种";
    }
}

/**
 * 具体工厂类 - 白色人种工厂
 */
class WhiteHumanFactory implements HumanFactory {
    @Override
    public Male createMale() {
        return new WhiteMale();
    }
    
    @Override
    public Female createFemale() {
        return new WhiteFemale();
    }
    
    @Override
    public String getFactoryType() {
        return "白色人种";
    }
}

/**
 * 工具类 - 工厂提供者
 */
class HumanFactoryProvider {
    private static final java.util.Map<String, HumanFactory> factories = new java.util.HashMap<>();
    
    static {
        // 初始化工厂实例
        factories.put("黄色", new YellowHumanFactory());
        factories.put("黑色", new BlackHumanFactory());
        factories.put("白色", new WhiteHumanFactory());
    }
    
    /**
     * 根据肤色类型获取对应的人类工厂
     * @param type 肤色类型
     * @return 对应的人类工厂实例
     */
    public static HumanFactory getFactory(String type) {
        HumanFactory factory = factories.get(type);
        if (factory == null) {
            throw new IllegalArgumentException("不支持的肤色类型: " + type);
        }
        return factory;
    }
    
    /**
     * 获取所有支持的肤色类型
     * @return 支持的肤色类型数组
     */
    public static String[] getSupportedTypes() {
        return factories.keySet().toArray(new String[0]);
    }
}

/**
 * 工具类 - 人类创建器
 */
class HumanCreator {
    /**
     * 根据肤色和性别创建人类
     * @param skinColor 肤色
     * @param gender 性别
     * @return 创建的人类实例
     */
    public static Human createHuman(String skinColor, String gender) {
        HumanFactory factory = HumanFactoryProvider.getFactory(skinColor);
        if ("男性".equals(gender)) {
            return factory.createMale();
        } else if ("女性".equals(gender)) {
            return factory.createFemale();
        } else {
            throw new IllegalArgumentException("不支持的性别类型: " + gender);
        }
    }
    
    /**
     * 创建一对同肤色的男女
     * @param skinColor 肤色
     * @return 人类数组，包含男性和女性
     */
    public static Human[] createHumanPair(String skinColor) {
        HumanFactory factory = HumanFactoryProvider.getFactory(skinColor);
        return new Human[] { factory.createMale(), factory.createFemale() };
    }
}

/**
 * 演示类 - 程序入口
 */
public class HumanSystem {
    /**
     * 演示特定工厂的功能
     * @param type 肤色类型
     */
    private static void demonstrateFactory(String type) {
        System.out.println("\n--- 演示 " + type + " 工厂 ---");
        HumanFactory factory = HumanFactoryProvider.getFactory(type);
        System.out.println("工厂类型: " + factory.getFactoryType());
        
        // 创建并演示男性
        Male male = factory.createMale();
        System.out.println("\n创建男性:");
        System.out.println("- 信息: " + male.toString());
        System.out.println("- 肤色: " + male.getSkinColor());
        System.out.println("- 性别: " + male.getGender());
        male.speak();
        male.beard();
        
        // 创建并演示女性
        Female female = factory.createFemale();
        System.out.println("\n创建女性:");
        System.out.println("- 信息: " + female.toString());
        System.out.println("- 肤色: " + female.getSkinColor());
        System.out.println("- 性别: " + female.getGender());
        female.speak();
        female.makeup();
    }
    
    public static void main(String[] args) {
        System.out.println("=== 抽象工厂模式演示 - 肤色与性别产品等级结构 ===");
        System.out.println("支持的肤色类型: " + java.util.Arrays.toString(HumanFactoryProvider.getSupportedTypes()));
        System.out.println("支持的性别类型: 男性, 女性");
        
        // 演示各个工厂
        for (String type : HumanFactoryProvider.getSupportedTypes()) {
            demonstrateFactory(type);
        }
        
        // 演示HumanCreator工具类
        System.out.println("\n=== 演示HumanCreator工具类 ===");
        
        // 创建单个指定肤色和性别的人类
        System.out.println("\n1. 创建单个指定肤色和性别的人类:");
        Human human = HumanCreator.createHuman("黄色", "男性");
        System.out.println("创建结果: " + human.toString());
        if (human instanceof Male) {
            ((Male)human).beard();
        } else if (human instanceof Female) {
            ((Female)human).makeup();
        }
        
        // 创建一对同肤色的男女
        System.out.println("\n2. 创建一对同肤色的男女:");
        Human[] pair = HumanCreator.createHumanPair("黑色");
        System.out.println("男性: " + pair[0].toString());
        System.out.println("女性: " + pair[1].toString());
        
        // 输出等级结构图对应关系
        System.out.println("\n=== 等级结构图对应关系 ===");
        System.out.println("\t肤色");
        System.out.println("\t↑");
        System.out.println("\t黄色 - " + HumanCreator.createHuman("黄色", "女性").toString() + " | " + HumanCreator.createHuman("黄色", "男性").toString());
        System.out.println("\t黑色 - " + HumanCreator.createHuman("黑色", "女性").toString() + " | " + HumanCreator.createHuman("黑色", "男性").toString());
        System.out.println("\t白色 - " + HumanCreator.createHuman("白色", "女性").toString() + " | " + HumanCreator.createHuman("白色", "男性").toString());
        System.out.println("\t└────────────────→ 性别");
        System.out.println("\t\t  女性        男性");
    }
}