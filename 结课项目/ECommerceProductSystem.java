// 测试主类
public class ECommerceProductSystem {
    public static void main(String[] args) {
        String filename = "products.txt";
        
        // 清空文件内容，重新开始
        Product.clearFile(filename);
        
        try {
            System.out.println("=== 电商系统商品类设计测试 ===\n");
            
            // 创建电子产品实例
            ElectronicProduct laptop = new ElectronicProduct(
                "E001", "笔记本电脑", 5999.99, 50, 
                "Dell", "XPS 13", 24, "AC"
            );
            
            ElectronicProduct smartphone = new ElectronicProduct(
                "E002", "智能手机", 3999.00, 100,
                "Huawei", "P50 Pro", 12, "Battery"
            );
            
            // 创建服装产品实例
            ClothingProduct tshirt = new ClothingProduct(
                "C001", "纯棉T恤", 89.90, 100,
                "M", "蓝色", "100%纯棉", "男", "夏季"
            );
            
            ClothingProduct jacket = new ClothingProduct(
                "C002", "牛仔夹克", 299.00, 50,
                "L", "深蓝色", "棉质牛仔布", "女", "春秋"
            );
            
            // 测试价格异常处理
            System.out.println("=== 价格异常处理测试 ===");
            try {
                ElectronicProduct invalidProduct = new ElectronicProduct(
                    "E003", "测试产品", -100, 10, "Test", "Model", 12, "AC"
                );
            } catch (PriceValidationException e) {
                System.err.println("创建商品时捕获异常: " + e.getMessage());
            }
            
            // 显示商品信息
            System.out.println("\n=== 商品详细信息 ===");
            System.out.println(laptop.generateDescription());
            System.out.println("\n" + smartphone.generateDescription());
            System.out.println("\n" + tshirt.generateDescription());
            System.out.println("\n" + jacket.generateDescription());
            
            // 测试特有方法
            System.out.println("\n=== 特有方法测试 ===");
            System.out.println("笔记本电脑品牌验证: " + laptop.isValidBrand());
            System.out.println("笔记本电脑电源验证: " + laptop.isValidPowerSupply());
            System.out.println("笔记本电脑保修信息: " + laptop.calculateWarrantyExpiry());
            System.out.println("格式化品牌: " + laptop.getFormattedBrand());
            
            System.out.println("\nT恤尺码验证: " + tshirt.isValidSize());
            System.out.println("T恤颜色格式化: " + tshirt.getFormattedColor());
            System.out.println("T恤尺码指南: " + tshirt.generateSizeGuide());
            System.out.println("T恤舒适度: " + tshirt.getComfortLevel());
            
            System.out.println("\n夹克舒适度: " + jacket.getComfortLevel());
            System.out.println("夹克尺码指南: " + jacket.generateSizeGuide());
            
            // 测试价格更新
            System.out.println("\n=== 价格更新测试 ===");
            laptop.updatePrice(5499.99);
            tshirt.updatePrice(-50); // 这会触发异常
            jacket.updatePrice(279.00);
            
            // 测试库存管理
            System.out.println("\n=== 库存管理测试 ===");
            tshirt.increaseStock(50);
            tshirt.decreaseStock(30);
            tshirt.decreaseStock(200); // 库存不足测试
            
            // 保存到文件
            System.out.println("\n=== 文件存储测试 ===");
            laptop.saveToFile(filename);
            smartphone.saveToFile(filename);
            tshirt.saveToFile(filename);
            jacket.saveToFile(filename);
            
            // 从文件读取
            Product.readProductsFromFile(filename);
            
            // 测试字符串处理方法
            System.out.println("\n=== 字符串处理测试 ===");
            ClothingProduct testClothing = new ClothingProduct(
                "C003", "测试服装", 199.00, 10,
                "XL", "DARK-RED", "棉纶混纺", "男", "冬季"
            );
            System.out.println("原始颜色: " + testClothing.getColor());
            System.out.println("格式化颜色: " + testClothing.getFormattedColor());
            System.out.println("舒适度评估: " + testClothing.getComfortLevel());
            
        } catch (PriceValidationException e) {
            System.err.println("程序执行过程中出现异常: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\n=== 测试完成 ===");
    }
}