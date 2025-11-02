# 基础镜像使用java
FROM openjdk:8

# 将jar包添加到容器中并更名为zzyy_docker.jar
ADD englishapp-0.0.1-SNAPSHOT.jar /englishapp-0.0.1-SNAPSHOT.jar

# 运行jar包
ENTRYPOINT ["java","-jar","/englishapp-0.0.1-SNAPSHOT.jar"]

#暴露8080端口作为微服务
EXPOSE 8080