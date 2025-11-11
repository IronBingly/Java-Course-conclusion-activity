import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.text.SimpleDateFormat;
import java.util.Date;

// 商品基类（抽象类）
public abstract class Product {
    protected String productId;
    protected String name;
    protected double price;
    protected int stock;
    protected Date createDate;
    
    // 构造方法
    public Product(String productId, String name, double price, int stock) throws PriceValidationException {
        validatePrice(price);
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.createDate = new Date();
    }
    
    // 价格验证方法
    protected void validatePrice(double price) throws PriceValidationException {
        if (price < 0) {
            throw new PriceValidationException("商品价格不能为负数: " + price);
        }
        if (price > 1000000) {
            throw new PriceValidationException("商品价格过高，请检查: " + price);
        }
    }
    
    // 公共方法 - 获取商品基本信息
    public String getBasicInfo() {
        return String.format("商品ID: %s | 名称: %s | 价格: %.2f | 库存: %d", 
                           productId, name, price, stock);
    }
    
    // 抽象方法 - 获取商品详细信息（子类必须实现）
    public abstract String getDetailedInfo();
    
    // 公共方法 - 生成商品描述
    public String generateDescription() {
        StringBuilder description = new StringBuilder();
        description.append("=== 商品信息 ===\n");
        description.append(getBasicInfo()).append("\n");
        description.append(getDetailedInfo()).append("\n");
        description.append("上架时间: ").append(
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(createDate)
        );
        return description.toString();
    }
    
    // 公共方法 - 更新价格（包含异常处理）
    public void updatePrice(double newPrice) {
        try {
            validatePrice(newPrice);
            double oldPrice = this.price;
            this.price = newPrice;
            System.out.println(String.format("价格更新成功: %s [%.2f -> %.2f]", 
                name, oldPrice, newPrice));
        } catch (PriceValidationException e) {
            System.err.println("价格更新失败: " + e.getMessage());
        }
    }
    
    // 库存管理方法
    public void increaseStock(int quantity) {
        if (quantity > 0) {
            this.stock += quantity;
            System.out.println(String.format("库存增加成功: %s +%d → %d", 
                name, quantity, stock));
        }
    }
    
    public boolean decreaseStock(int quantity) {
        if (quantity > 0 && stock >= quantity) {
            this.stock -= quantity;
            System.out.println(String.format("库存减少成功: %s -%d → %d", 
                name, quantity, stock));
            return true;
        } else {
            System.err.println("库存不足: " + name + " 当前库存 " + stock);
            return false;
        }
    }
    
    // Getter 和 Setter 方法
    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public Date getCreateDate() { return createDate; }
    
    // 文件存储相关方法
    public void saveToFile(String filename) {
        Path path = Paths.get(filename);
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(this.toFileString());
            writer.newLine();
            System.out.println("商品信息已保存到文件: " + filename);
        } catch (IOException e) {
            System.err.println("文件保存失败: " + e.getMessage());
        }
    }
    
    // 抽象方法 - 转换为文件字符串格式
    public abstract String toFileString();
    
    // 静态方法 - 从文件读取商品信息
    public static void readProductsFromFile(String filename) {
        Path path = Paths.get(filename);
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            System.out.println("\n=== 从文件读取的商品信息 ===");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("文件读取失败: " + e.getMessage());
        }
    }
    
    // 静态方法 - 清空文件内容
    public static void clearFile(String filename) {
        Path path = Paths.get(filename);
        try {
            Files.write(path, new byte[0], StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("文件内容已清空: " + filename);
        } catch (IOException e) {
            System.err.println("文件清空失败: " + e.getMessage());
        }
    }
}