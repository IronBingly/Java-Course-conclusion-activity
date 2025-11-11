// 电子产品子类
public class ElectronicProduct extends Product {
    private String brand;
    private String model;
    private int warrantyMonths;
    private String powerSupply;
    
    public ElectronicProduct(String productId, String name, double price, int stock, 
                           String brand, String model, int warrantyMonths, String powerSupply) 
                           throws PriceValidationException {
        super(productId, name, price, stock);
        this.brand = brand;
        this.model = model;
        this.warrantyMonths = warrantyMonths;
        this.powerSupply = powerSupply;
    }
    
    // 重写获取详细信息方法
    @Override
    public String getDetailedInfo() {
        return String.format("类别: 电子产品 | 品牌: %s | 型号: %s | 保修: %d个月 | 电源: %s", 
                           brand, model, warrantyMonths, powerSupply);
    }
    
    // 添加特有方法 - 计算保修到期日
    public String calculateWarrantyExpiry() {
        return String.format("产品保修期: %d个月，建议妥善保管购买凭证", warrantyMonths);
    }
    
    // 添加特有方法 - 品牌信息验证
    public boolean isValidBrand() {
        return brand != null && !brand.trim().isEmpty() && brand.length() >= 2;
    }
    
    // 添加特有方法 - 电源类型验证
    public boolean isValidPowerSupply() {
        String[] validSupplies = {"AC", "DC", "Battery", "USB", "Wireless"};
        for (String supply : validSupplies) {
            if (supply.equalsIgnoreCase(powerSupply)) {
                return true;
            }
        }
        return false;
    }
    
    // 使用String类方法处理品牌名称
    public String getFormattedBrand() {
        if (brand != null && !brand.isEmpty()) {
            return brand.substring(0, 1).toUpperCase() + 
                   brand.substring(1).toLowerCase();
        }
        return brand;
    }
    
    // 重写文件字符串格式
    @Override
    public String toFileString() {
        return String.format("ELECTRONIC|%s|%s|%.2f|%d|%s|%s|%d|%s", 
                           productId, name, price, stock, brand, model, warrantyMonths, powerSupply);
    }
    
    // Getter 方法
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getWarrantyMonths() { return warrantyMonths; }
    public String getPowerSupply() { return powerSupply; }
    
    // Setter 方法
    public void setWarrantyMonths(int warrantyMonths) { 
        this.warrantyMonths = warrantyMonths; 
    }
}