import org.junit.jupiter.api.Test;

import java.io.*;

public class FileChunkingWithThreads {
    @Test
    public void testChunk() throws IOException {
        long startTime = System.nanoTime(); // 记录程序开始执行的时间
        File sourceFile = new File("E:\\view\\IPX-471   .mp4");
        String chunkFilePath = "E:\\view\\test\\";
        int chunkSize = 1024 * 1024 * 1; // 分块大小
        int chunkNum = (int) Math.ceil((double) sourceFile.length() / chunkSize); // 分块数量

        // 创建分块的线程数组
        Thread[] threads = new Thread[chunkNum];

        // 创建并启动线程来处理每个分块的写入
        for (int i = 0; i < chunkNum; i++) {
            int chunkIndex = i;
            threads[i] = new Thread(() -> {
                try {
                    writeChunk(chunkFilePath, sourceFile, chunkSize, chunkIndex);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            threads[i].start();
        }

        // 等待所有线程执行完毕
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long endTime = System.nanoTime(); // 记录程序结束执行的时间
        double executionTimeInSeconds = (endTime - startTime) / 1_000_000_000.0; // 计算执行时间（以秒为单位）

        System.out.println("所有分块都已成功写入。");
        System.out.println("程序执行时间：" + executionTimeInSeconds + " 秒");
    }

    // 写入单个分块的方法
    private static void writeChunk(String chunkFilePath, File sourceFile, int chunkSize, int chunkIndex) throws IOException {
        byte[] bytes = new byte[1024];

        // 计算分块的起始位置和结束位置
        long startPosition = chunkIndex * chunkSize;
        long endPosition = Math.min(startPosition + chunkSize, sourceFile.length());

        try (RandomAccessFile raf_r = new RandomAccessFile(sourceFile, "r")) {
            raf_r.seek(startPosition); // 定位到分块的起始位置

            File chunkFile = new File(chunkFilePath + chunkIndex);
            try (RandomAccessFile raf_rw = new RandomAccessFile(chunkFile, "rw")) {
                int len;
                while (raf_r.getFilePointer() < endPosition && (len = raf_r.read(bytes)) != -1) {
                    raf_rw.write(bytes, 0, len);
                }
            }
        }

        System.out.println("第" + chunkIndex + "个分块已写入完成。");
    }
}
