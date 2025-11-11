// 服装产品子类
public class ClothingProduct extends Product {
    private String size;
    private String color;
    private String material;
    private String gender;
    private String season;
    
    public ClothingProduct(String productId, String name, double price, int stock,
                          String size, String color, String material, String gender, String season) 
                          throws PriceValidationException {
        super(productId, name, price, stock);
        this.size = size;
        this.color = color;
        this.material = material;
        this.gender = gender;
        this.season = season;
    }
    
    // 重写获取详细信息方法
    @Override
    public String getDetailedInfo() {
        return String.format("类别: 服装 | 尺码: %s | 颜色: %s | 材质: %s | 适用性别: %s | 季节: %s", 
                           size, color, material, gender, season);
    }
    
    // 添加特有方法 - 尺码验证
    public boolean isValidSize() {
        String[] validSizes = {"XS", "S", "M", "L", "XL", "XXL", "XXXL"};
        for (String validSize : validSizes) {
            if (validSize.equalsIgnoreCase(size)) {
                return true;
            }
        }
        return false;
    }
    
    // 添加特有方法 - 生成尺码指南
    public String generateSizeGuide() {
        return String.format("尺码 %s 的%s装适合%s季穿着", size, gender, season);
    }
    
    // 添加特有方法 - 材质舒适度评估
    public String getComfortLevel() {
        if (material.contains("棉") || material.contains("Cotton") || material.contains("cotton")) {
            return "高舒适度（纯棉材质）";
        } else if (material.contains("丝") || material.contains("Silk") || material.contains("silk")) {
            return "奢华舒适（丝绸材质）";
        } else if (material.contains("涤纶") || material.contains("Polyester")) {
            return "中等舒适度（涤纶材质）";
        } else {
            return "一般舒适度";
        }
    }
    
    // 使用 String 类方法处理颜色信息
    public String getFormattedColor() {
        if (color != null && !color.isEmpty()) {
            String formatted = color.substring(0, 1).toUpperCase() + 
                             color.substring(1).toLowerCase();
            // 处理复合颜色，如 "dark-blue" -> "Dark-Blue"
            if (formatted.contains("-")) {
                String[] parts = formatted.split("-");
                StringBuilder result = new StringBuilder();
                for (String part : parts) {
                    if (result.length() > 0) result.append("-");
                    result.append(part.substring(0, 1).toUpperCase())
                          .append(part.substring(1).toLowerCase());
                }
                return result.toString();
            }
            return formatted;
        }
        return color;
    }
    
    // 重写文件字符串格式
    @Override
    public String toFileString() {
        return String.format("CLOTHING|%s|%s|%.2f|%d|%s|%s|%s|%s|%s", 
                           productId, name, price, stock, size, color, material, gender, season);
    }
    
    // Getter 方法
    public String getSize() { return size; }
    public String getColor() { return color; }
    public String getMaterial() { return material; }
    public String getGender() { return gender; }
    public String getSeason() { return season; }
    
    // Setter 方法
    public void setSize(String size) { this.size = size; }
    public void setColor(String color) { this.color = color; }
}