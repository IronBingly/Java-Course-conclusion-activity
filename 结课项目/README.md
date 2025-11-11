# 电商系统商品类设计 — 实验报告

## 实验目的
- 学习面向对象设计思想：抽象类、继承、方法重写与扩展。
- 使用自定义异常处理价格验证，提高程序健壮性。
- 熟练使用 `String` 类和 `StringBuilder` 处理商品描述信息。
- 实现简单的文件持久化（UTF-8 编码），保存与读取商品数据。
- 综合运用 Java IO、格式化输出与基本单元测试思路验证功能。

## 实验要求
1. 设计一个商品基类，包含公共属性与方法（商品编号、名称、价格等）。
2. 设计至少两个商品子类，体现继承关系。
3. 在子类中重写或添加特有方法（例如电子产品的品牌/保修，服装的尺码/材质）。
4. 设计价格验证的异常处理机制（当价格非法时抛出异常）。
5. 合理使用 `String` 类处理商品描述信息（格式化、大小写、拆分处理复合颜色等）。
6. 文件存储（使用 UTF-8 编码），实现保存与读取商品信息的基本功能。

## 编译与运行
运行成功后会在项目目录生成或追加 `products.txt`，其中保存了每个商品的一行文本格式记录。

## 实验过程与设计流程
1. 需求分析：识别商品共有属性（id、name、price、stock、createDate）与各类特有属性。
2. 设计类结构：抽象类 `Product` 作为基类；`ElectronicProduct`、`ClothingProduct` 作为子类。
3. 异常设计：`PriceValidationException` 用于价格校验失败。
4. 实现功能：实现构造、验证、格式化描述、库存管理、文件持久化等功能。
5. 测试：在 `ECommerceProductSystem.main` 中创建示例对象，测试异常、方法、文件读写。

### 设计流程图（Mermaid）
```mermaid
flowchart TD
  A[开始]
  A --> B[读取/设置控制台编码]
  B --> C[创建商品对象（子类）]
  C --> D{价格验证}
  D -- 合法 --> E[对象创建成功]
  D -- 非法 --> F[抛出 PriceValidationException]
  E --> G[调用特有方法/生成描述]
  G --> H[保存 toFileString() 到 products.txt (UTF-8)]
  H --> I[从文件读取并打印]
  I --> J[测试库存/价格更新]
  J --> K[结束]
```

## 核心代码（摘录）
下面列出实验中若干核心代码片段，便于理解实现要点。

- `Product`（基类，价格验证、描述、文件读写）

```java
// 价格验证
protected void validatePrice(double price) throws PriceValidationException {
    if (price < 0) {
        throw new PriceValidationException("商品价格不能为负数: " + price);
    }
    if (price > 1000000) {
        throw new PriceValidationException("商品价格过高，请检查: " + price);
    }
}

// 生成基础信息（已去掉货币符号）
public String getBasicInfo() {
    return String.format("商品ID: %s | 名称: %s | 价格: %.2f | 库存: %d",
                         productId, name, price, stock);
}

// 保存到文件（UTF-8）
public void saveToFile(String filename) {
    Path path = Paths.get(filename);
    try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8,
            StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
        writer.write(this.toFileString());
        writer.newLine();
    } catch (IOException e) {
        System.err.println("文件保存失败: " + e.getMessage());
    }
}
```

- `ElectronicProduct`（电子产品）

```java
@Override
public String getDetailedInfo() {
    return String.format("类别: 电子产品 | 品牌: %s | 型号: %s | 保修: %d个月 | 电源: %s",
                       brand, model, warrantyMonths, powerSupply);
}

@Override
public String toFileString() {
    return String.format("ELECTRONIC|%s|%s|%.2f|%d|%s|%s|%d|%s",
                       productId, name, price, stock, brand, model, warrantyMonths, powerSupply);
}
```

- `ClothingProduct`（服装）示例：

```java
@Override
public String getDetailedInfo() {
    return String.format("类别: 服装 | 尺码: %s | 颜色: %s | 材质: %s | 适用性别: %s | 季节: %s",
                       size, color, material, gender, season);
}

public String getFormattedColor() {
    if (color != null && !color.isEmpty()) {
        String formatted = color.substring(0, 1).toUpperCase() +
                         color.substring(1).toLowerCase();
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
```

## 系统运行结构与结果（说明）
- 运行流程：主类 `ECommerceProductSystem` 负责演示用例，创建若干商品对象，测试价格异常处理、调用子类特有方法、库存管理，并将商品写入 `products.txt`。
- 文件持久化：`products.txt` 使用 UTF-8 编码，每个商品占一行，格式以 `|` 分隔，第一段表示类型（`ELECTRONIC` 或 `CLOTHING`），后续字段为属性值。
- 控制台输出示例（部分）：

```
=== 电商系统商品类设计测试 ===

=== 价格异常处理测试 ===
创建商品时捕获异常: 商品价格不能为负数: -100.0

=== 商品详细信息 ===
=== 商品信息 ===
商品ID: E001 | 名称: 笔记本电脑 | 价格: 5999.99 | 库存: 50
类别: 电子产品 | 品牌: Dell | 型号: XPS 13 | 保修: 24个月 | 电源: AC
...

=== 文件存储测试 ===
商品信息已保存到文件: products.txt
...

=== 测试完成 ===
```

## 感想与总结
通过本次实验，巩固了 Java 面向对象的设计方法，理解了抽象类和继承的使用场景。自定义异常提升了系统健壮性，字符串处理（格式化、大小写转换、拆分重组）在商品描述与展示中非常实用。此外，文件读写与编码问题是实际工程中常见痛点。

本项目是一个良好的起点，后续可以扩展：
- 增加反序列化：将 `products.txt` 中的行解析回对象实例；
- 改为 JSON 或 CSV 存储，方便互操作；
- 增加日志框架替代 `System.out/err`；
- 添加单元测试（JUnit）来覆盖关键逻辑。
