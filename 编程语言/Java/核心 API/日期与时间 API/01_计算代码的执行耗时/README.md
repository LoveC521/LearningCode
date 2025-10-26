# README
## 题目
分别使用 System.currentTimeMillis() 和 System.nanoTime() 方法计算以下代码的执行耗时。
```java
long sum = 0;
for(long i = 1; i < 100_000; i++) {
    sum += i * i;
}
System.out.printf("1 到 100000 的平方和: %d\n", sum);
```
## 源代码
[使用 System.currentTimeMillis() 计算代码的执行耗时](src/Main1.java)

[使用 System.nanoTime() 计算代码的执行耗时](src/Main2.java)

## 运行示例程序
JDK 版本：java 25 2025-09-16 LTS

编译并运行程序
```bash
# 编译
javac -encoding UTF-8 -sourcepath src -d out src/*.java
# 运行
# 使用 System.currentTimeMillis() 计算代码的执行耗时
java -classpath out Main1 
# 使用 System.nanoTime() 计算代码的执行耗时
java -classpath out Main2 
```