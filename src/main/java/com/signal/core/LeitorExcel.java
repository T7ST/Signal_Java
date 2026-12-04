package com.signal.core;

import com.signal.core.providers.S3Provider;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import software.amazon.awssdk.services.s3.S3Client;

import java.io.IOException;
import java.io.InputStream;

public class LeitorExcel {

    private final S3Client s3Client;
    private final String caminho;

    public LeitorExcel(String caminho) {
        this.s3Client = new S3Provider().getS3Client();
        this.caminho = caminho;
    }

    protected boolean isValidFormat(String key) {
        return key != null && (key.toLowerCase().endsWith(".xls") || key.toLowerCase().endsWith(".xlsx"));
    }


    protected Workbook criarWorkbook(String nomeArquivo, InputStream stream) throws IOException {
        if (nomeArquivo.toLowerCase().endsWith(".xlsx")) {
            return new XSSFWorkbook(stream);
        }
        return new HSSFWorkbook(stream);
    }

    public S3Client getS3Client() {
        return s3Client;
    }

    public String getCaminho() {
        return caminho;
    }
}