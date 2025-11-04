// -*- coding: utf-8 -*-
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;

/**
 * 加密算法接口 - 定义加密系统的标准操作
 */
interface EncryptionAlgorithm {
    /**
     * 加密明文
     * @param plaintext 明文
     * @param key 密钥
     * @return 加密后的Base64编码字符串
     * @throws Exception 加密过程中的异常
     */
    String encrypt(String plaintext, String key) throws Exception;
    
    /**
     * 解密密文
     * @param ciphertext Base64编码的密文
     * @param key 密钥
     * @return 解密后的明文
     * @throws Exception 解密过程中的异常
     */
    String decrypt(String ciphertext, String key) throws Exception;
    
    /**
     * 生成密钥
     * @return Base64编码的密钥
     * @throws Exception 密钥生成过程中的异常
     */
    String generateKey() throws Exception;
    
    /**
     * 获取算法名称
     * @return 算法名称
     */
    String getAlgorithmName();
}

/**
 * DES加密算法实现
 */
class DESAlgorithm implements EncryptionAlgorithm {
    private static final String ALGORITHM = "DES";
    private static final String TRANSFORMATION = "DES/ECB/PKCS5Padding";
    
    @Override
    public String encrypt(String plaintext, String key) throws Exception {
        SecretKey secretKey = loadKey(key);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
    
    @Override
    public String decrypt(String ciphertext, String key) throws Exception {
        SecretKey secretKey = loadKey(key);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decodedBytes = Base64.getDecoder().decode(ciphertext);
        byte[] decryptedBytes = cipher.doFinal(decodedBytes);
        return new String(decryptedBytes, "UTF-8");
    }
    
    @Override
    public String generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(56, new SecureRandom()); // DES密钥长度为56位
        SecretKey secretKey = keyGen.generateKey();
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    }
    
    @Override
    public String getAlgorithmName() {
        return ALGORITHM;
    }
    
    /**
     * 从Base64编码字符串加载密钥
     * @param key Base64编码的密钥字符串
     * @return SecretKey对象
     */
    private SecretKey loadKey(String key) {
        byte[] decodedKey = Base64.getDecoder().decode(key);
        return new SecretKeySpec(decodedKey, ALGORITHM);
    }
}

/**
 * IDEA加密算法实现
 * 注意：Java标准库不直接支持IDEA算法，实际使用需要引入第三方库如Bouncy Castle
 */
class IDEAAlgorithm implements EncryptionAlgorithm {
    private static final String ALGORITHM = "IDEA";
    private static final String TRANSFORMATION = "IDEA/ECB/PKCS5Padding";
    
    @Override
    public String encrypt(String plaintext, String key) throws Exception {
        // 注意：此处代码需要Bouncy Castle等第三方库支持
        // 为了演示，添加了模拟实现和说明
        try {
            SecretKey secretKey = loadKey(key);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes("UTF-8"));
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            throw new Exception("IDEA算法需要第三方库支持，如Bouncy Castle。错误信息: " + e.getMessage());
        }
    }
    
    @Override
    public String decrypt(String ciphertext, String key) throws Exception {
        // 注意：此处代码需要Bouncy Castle等第三方库支持
        try {
            SecretKey secretKey = loadKey(key);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decodedBytes = Base64.getDecoder().decode(ciphertext);
            byte[] decryptedBytes = cipher.doFinal(decodedBytes);
            return new String(decryptedBytes, "UTF-8");
        } catch (Exception e) {
            throw new Exception("IDEA算法需要第三方库支持，如Bouncy Castle。错误信息: " + e.getMessage());
        }
    }
    
    @Override
    public String generateKey() throws Exception {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
            keyGen.init(128, new SecureRandom()); // IDEA密钥长度为128位
            SecretKey secretKey = keyGen.generateKey();
            return Base64.getEncoder().encodeToString(secretKey.getEncoded());
        } catch (Exception e) {
            throw new Exception("IDEA算法需要第三方库支持，如Bouncy Castle。错误信息: " + e.getMessage());
        }
    }
    
    @Override
    public String getAlgorithmName() {
        return ALGORITHM;
    }
    
    private SecretKey loadKey(String key) {
        byte[] decodedKey = Base64.getDecoder().decode(key);
        return new SecretKeySpec(decodedKey, ALGORITHM);
    }
}

/**
 * 加密算法工厂接口
 */
interface EncryptionFactory {
    /**
     * 创建加密算法实例
     * @return 加密算法实例
     */
    EncryptionAlgorithm createAlgorithm();
    
    /**
     * 获取支持的算法类型
     * @return 算法类型
     */
    String getAlgorithmType();
}

/**
 * DES算法工厂 - 具体工厂类
 */
class DESFactory implements EncryptionFactory {
    @Override
    public EncryptionAlgorithm createAlgorithm() {
        return new DESAlgorithm();
    }
    
    @Override
    public String getAlgorithmType() {
        return "DES";
    }
}

/**
 * IDEA算法工厂 - 具体工厂类
 */
class IDEAFactory implements EncryptionFactory {
    @Override
    public EncryptionAlgorithm createAlgorithm() {
        return new IDEAAlgorithm();
    }
    
    @Override
    public String getAlgorithmType() {
        return "IDEA";
    }
}

/**
 * 工厂提供者 - 负责创建和管理工厂实例
 * 使用单例模式确保工厂实例的唯一性
 */
class EncryptionFactoryProvider {
    // 单例实例
    private static EncryptionFactoryProvider instance = null;
    
    // 私有构造函数防止外部实例化
    private EncryptionFactoryProvider() {}
    
    /**
     * 获取工厂提供者单例
     * @return 工厂提供者实例
     */
    public static synchronized EncryptionFactoryProvider getInstance() {
        if (instance == null) {
            instance = new EncryptionFactoryProvider();
        }
        return instance;
    }
    
    /**
     * 根据算法类型获取对应的工厂
     * @param algorithmType 算法类型
     * @return 加密算法工厂
     */
    public EncryptionFactory getFactory(String algorithmType) {
        if (algorithmType == null || algorithmType.trim().isEmpty()) {
            throw new IllegalArgumentException("算法类型不能为空");
        }
        
        switch (algorithmType.toUpperCase()) {
            case "DES":
                return new DESFactory();
            case "IDEA":
                return new IDEAFactory();
            default:
                throw new IllegalArgumentException("不支持的加密算法类型: " + algorithmType);
        }
    }
    
    /**
     * 获取所有支持的算法类型
     * @return 支持的算法类型数组
     */
    public String[] getSupportedAlgorithms() {
        return new String[]{"DES", "IDEA"};
    }
}

/**
 * 加密工具类 - 提供便捷的加密操作方法
 */
class EncryptionUtils {
    /**
     * 快速加密文本
     * @param algorithmType 算法类型
     * @param plaintext 明文
     * @param key 密钥（如果为null则自动生成）
     * @return 包含密文和密钥的数组 [ciphertext, key]
     * @throws Exception 加密过程中的异常
     */
    public static String[] quickEncrypt(String algorithmType, String plaintext, String key) 
            throws Exception {
        if (plaintext == null) {
            throw new IllegalArgumentException("明文不能为空");
        }
        
        EncryptionFactory factory = EncryptionFactoryProvider.getInstance().getFactory(algorithmType);
        EncryptionAlgorithm algorithm = factory.createAlgorithm();
        
        String usedKey = (key != null && !key.trim().isEmpty()) ? key : algorithm.generateKey();
        String ciphertext = algorithm.encrypt(plaintext, usedKey);
        
        return new String[]{ciphertext, usedKey};
    }
    
    /**
     * 快速解密密文
     * @param algorithmType 算法类型
     * @param ciphertext 密文
     * @param key 密钥
     * @return 明文
     * @throws Exception 解密过程中的异常
     */
    public static String quickDecrypt(String algorithmType, String ciphertext, String key) 
            throws Exception {
        if (ciphertext == null || key == null || ciphertext.trim().isEmpty() || key.trim().isEmpty()) {
            throw new IllegalArgumentException("密文和密钥不能为空");
        }
        
        EncryptionFactory factory = EncryptionFactoryProvider.getInstance().getFactory(algorithmType);
        EncryptionAlgorithm algorithm = factory.createAlgorithm();
        return algorithm.decrypt(ciphertext, key);
    }
}

/**
 * 加密系统演示类 - 程序入口
 */
public class EncryptionSystem {
    public static void main(String[] args) {
        System.out.println("=== 加密算法系统演示 ===");
        System.out.println("支持的算法: " + String.join(", ", EncryptionFactoryProvider.getInstance().getSupportedAlgorithms()));
        
        // 接收用户输入的文本
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String userInput = "";
        
        // 验证用户输入
        while (true) {
            System.out.print("请输入要加密的文本: ");
            userInput = scanner.nextLine();
            
            // 检查输入是否为空
            if (userInput == null || userInput.trim().isEmpty()) {
                System.out.println("错误: 输入内容不能为空，请重新输入。");
            } else {
                // 输入有效，退出循环
                System.out.println("输入验证通过，开始加密演示...");
                break;
            }
        }
        
        try {
            // 演示DES算法（Java标准库支持）
            System.out.println("\n--- DES 算法演示 ---");
            demonstrateAlgorithm("DES", userInput);
            
            // 演示IDEA算法（需要第三方库支持）
            System.out.println("\n--- IDEA 算法演示 ---");
            try {
                demonstrateAlgorithm("IDEA", userInput);
            } catch (Exception e) {
                System.out.println("注意: " + e.getMessage());
                System.out.println("提示: 要使用IDEA算法，请添加Bouncy Castle等第三方安全库依赖");
            }
            
        } catch (Exception e) {
            System.err.println("系统运行出错: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
    
    private static void demonstrateAlgorithm(String algorithmType, String originalText) throws Exception {
        // 使用工厂创建算法实例
        EncryptionFactory factory = EncryptionFactoryProvider.getInstance().getFactory(algorithmType);
        EncryptionAlgorithm algorithm = factory.createAlgorithm();
        
        System.out.println("使用算法: " + algorithm.getAlgorithmName());
        
        // 生成密钥
        String key = algorithm.generateKey();
        System.out.println("生成的密钥: " + key);
        System.out.println("原始文本: " + originalText);
        
        // 加密
        System.out.println("开始加密...");
        String encryptedText = algorithm.encrypt(originalText, key);
        System.out.println("加密后: " + encryptedText);
        
        // 解密
        System.out.println("开始解密...");
        String decryptedText = algorithm.decrypt(encryptedText, key);
        System.out.println("解密后: " + decryptedText);
        
        // 验证加解密是否正确
        boolean isValid = originalText.equals(decryptedText);
        System.out.println("验证结果: " + (isValid ? "✓ 加解密验证成功!" : "✗ 加解密验证失败!"));
        
        // 演示工具类使用
        System.out.println("\n演示工具类快速操作:");
        String[] result = EncryptionUtils.quickEncrypt(algorithmType, originalText, null);
        System.out.println("快速加密 - 密文: " + result[0]);
        System.out.println("快速加密 - 密钥: " + result[1]);
        String quickDecryptResult = EncryptionUtils.quickDecrypt(algorithmType, result[0], result[1]);
        System.out.println("快速解密 - 结果: " + quickDecryptResult);
    }
}