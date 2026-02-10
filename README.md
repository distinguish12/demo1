# Demo1

一个简单的 Java 示例项目，包含基础的字符串工具类。

## 项目结构

```
demo1/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── org/
                └── example/
                    ├── App.java          # 应用入口
                    └── StringUtils.java  # 字符串工具类
```

## 功能

- **StringUtils**: 提供字符串反转、回文判断、字符计数等实用方法

## 运行

```bash
mvn compile exec:java -Dexec.mainClass="org.example.App"
```
