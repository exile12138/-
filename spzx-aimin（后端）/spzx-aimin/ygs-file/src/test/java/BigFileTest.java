import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BigFileTest {
    @Test//分块测试
    public void testChunk() throws IOException {
        File soureFile = new File("E:\\view\\15 巴尔&神子 The Baddest .mp4");
        double size=(double) soureFile.length()/1024;
        System.out.println(size);
        String chunkFilePath = "E:\\view\\test\\";
        int chunkSize = 1024 * 1024 * 1;//分块大小
        int chunkNum = (int) Math.ceil(soureFile.length() * 1.0 / chunkSize);//分快数量
        //使用流从源文件读数据，向分块中写数据
        RandomAccessFile raf_r = new RandomAccessFile(soureFile, "r");
        //缓冲区
        byte[] bytes = new byte[1024];
        for (int i = 0; i < chunkNum; i++) {
            File chunkFile = new File(chunkFilePath + i);
            //分快文件的写入流
            RandomAccessFile raf_rw = new RandomAccessFile(chunkFile, "rw");
            int len = -1;
            while ((len = raf_r.read(bytes)) != -1) {
                raf_rw.write(bytes, 0, len);
                if (chunkFile.length() >= chunkSize) {
                    break;
                }
            }
            raf_rw.close();
        }
        raf_r.close();
    }

    @Test
    public void mergeChunk() throws IOException {
        //快文件目录
        File chunkFolder = new File("E:/view/test/");
        String name = "TESTFile";
        //合并后的文件
        File mergeFile = new File("E:\\view\\test\\" + name);
        //取出所有分块文件
        File[] files = chunkFolder.listFiles();
        //将文件数组转化成list，并排序
        List<File> fileList = Arrays.asList(files);
        Collections.sort(fileList, new Comparator<File>() {
            @Override
            public int compare(File o1, File o2) {
                return Integer.parseInt(o1.getName()) - Integer.parseInt(o2.getName());
            }
        });
        //向合并的文件写的流
        RandomAccessFile raf_rw = new RandomAccessFile(mergeFile, "rw");
        //缓冲区
        byte[] bytes = new byte[1024];
        //遍历分块文件向合并的文件去写
        for (File file : fileList) {
            //读分块的流
            RandomAccessFile raf_r = new RandomAccessFile(file, "r");
            int len = -1;
            while ((len = raf_r.read(bytes)) != -1) {
                raf_rw.write(bytes, 0, len);
            }
            raf_r.close();
        }
        raf_rw.close();

    }

}

