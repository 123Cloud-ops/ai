import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;

/**
 * 加密算法接口
 */
interface EncryptionAlgorithm {
    /**
     * 加密明文
     * @param plaintext 明文
     * @param key 密钥
     * @return 密文
     */
    String encrypt(String plaintext, String key) throws Exception;
    
    /**
     * 解密密文
     * @param ciphertext 密文
     * @param key 密钥
     * @return 明文
     */
    String decrypt(String ciphertext, String key) throws Exception;
    
    /**
     * 生成密钥
     * @return 密钥字符串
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
        keyGen.init(56, new SecureRandom()); // DES密钥长度56位
        SecretKey secretKey = keyGen.generateKey();
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    }
    
    @Override
    public String getAlgorithmName() {
        return "DES";
    }
    
    private SecretKey loadKey(String key) {
        byte[] decodedKey = Base64.getDecoder().decode(key);
        return new SecretKeySpec(decodedKey, ALGORITHM);
    }
}

/**
 * IDEA加密算法实现
 */
class IDEAAlgorithm implements EncryptionAlgorithm {
    private static final String ALGORITHM = "IDEA";
    private static final String TRANSFORMATION = "IDEA/ECB/PKCS5Padding";
    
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
        keyGen.init(128, new SecureRandom()); // IDEA密钥长度128位
        SecretKey secretKey = keyGen.generateKey();
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    }
    
    @Override
    public String getAlgorithmName() {
        return "IDEA";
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
 * DES算法工厂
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
 * IDEA算法工厂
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
 * 工厂提供者 - 用于获取具体工厂
 */
class EncryptionFactoryProvider {
    /**
     * 根据算法类型获取对应的工厂
     * @param algorithmType 算法类型
     * @return 加密算法工厂
     */
    public static EncryptionFactory getFactory(String algorithmType) {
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
    public static String[] getSupportedAlgorithms() {
        return new String[]{"DES", "IDEA"};
    }
}

/**
 * 加密系统演示类
 */
public class EncryptionSystem {
    public static void main(String[] args) {
        System.out.println("=== 加密算法系统演示 ===");
        
        try {
            // 演示DES算法
            demonstrateAlgorithm("DES");
            System.out.println("\n" + "=".repeat(50) + "\n");
            
            // 演示IDEA算法
            demonstrateAlgorithm("IDEA");
            
        } catch (Exception e) {
            System.err.println("系统运行出错: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 演示指定算法的使用
     * @param algorithmType 算法类型
     */
    private static void demonstrateAlgorithm(String algorithmType) throws Exception {
        System.out.println("演示 " + algorithmType + " 算法:");
        
        // 使用工厂创建算法实例
        EncryptionFactory factory = EncryptionFactoryProvider.getFactory(algorithmType);
        EncryptionAlgorithm algorithm = factory.createAlgorithm();
        
        // 生成密钥
        String key = algorithm.generateKey();
        System.out.println("生成的密钥: " + key);
        
        // 测试数据
        String originalText = "Hello, 这是一个加密测试消息! 123456";
        System.out.println("原始文本: " + originalText);
        
        // 加密
        String encryptedText = algorithm.encrypt(originalText, key);
        System.out.println("加密后: " + encryptedText);
        
        // 解密
        String decryptedText = algorithm.decrypt(encryptedText, key);
        System.out.println("解密后: " + decryptedText);
        
        // 验证加解密是否正确
        if (originalText.equals(decryptedText)) {
            System.out.println("✓ 加解密验证成功!");
        } else {
            System.out.println("✗ 加解密验证失败!");
        }
    }
}

/**
 * 高级加密工具类 - 提供更便捷的使用方式
 */
class EncryptionUtils {
    /**
     * 快速加密文本
     * @param algorithmType 算法类型
     * @param plaintext 明文
     * @param key 密钥（如果为null则自动生成）
     * @return 包含密文和密钥的数组 [ciphertext, key]
     */
    public static String[] quickEncrypt(String algorithmType, String plaintext, String key) 
            throws Exception {
        EncryptionFactory factory = EncryptionFactoryProvider.getFactory(algorithmType);
        EncryptionAlgorithm algorithm = factory.createAlgorithm();
        
        String usedKey = (key != null) ? key : algorithm.generateKey();
        String ciphertext = algorithm.encrypt(plaintext, usedKey);
        
        return new String[]{ciphertext, usedKey};
    }
    
    /**
     * 快速解密密文
     * @param algorithmType 算法类型
     * @param ciphertext 密文
     * @param key 密钥
     * @return 明文
     */
    public static String quickDecrypt(String algorithmType, String ciphertext, String key) 
            throws Exception {
        EncryptionFactory factory = EncryptionFactoryProvider.getFactory(algorithmType);
        EncryptionAlgorithm algorithm = factory.createAlgorithm();
        return algorithm.decrypt(ciphertext, key);
    }
}