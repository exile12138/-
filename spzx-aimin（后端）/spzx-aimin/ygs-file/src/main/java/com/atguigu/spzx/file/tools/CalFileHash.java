package com.atguigu.spzx.file.tools;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
@Slf4j
public class CalFileHash {
    public static String calculateMD5(MultipartFile file) {
        try (InputStream inputStream = file.getInputStream()) {
            long startTime = System.currentTimeMillis();
            // 获取 MD5 算法的 MessageDigest 实例
            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte[] buffer = new byte[8192];
            int bytesRead;
            // 从输入流中读取数据，并更新 MessageDigest 对象
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                digest.update(buffer, 0, bytesRead);
            }
            // 完成哈希计算，得到字节数组形式的哈希值
            byte[] hashBytes = digest.digest();

            // 将字节数组转换为十六进制字符串
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xFF & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            long endTime = System.currentTimeMillis();
            log.info("MD5计算耗时：" + (endTime - startTime) + "ms");
            return hexString.toString();
        } catch (Exception e) {
            log.error("MD5计算出错：" + e.getMessage());
            return null;
        }
    }
}

