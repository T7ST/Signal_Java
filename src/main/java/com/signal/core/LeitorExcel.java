package com.signal.core;

import com.signal.model.Filme;
import com.signal.core.providers.S3Provider;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class LeitorExcel {

    private final S3Client s3Client;
    private final String caminho;

    public LeitorExcel(String caminho) {
        this.s3Client = new S3Provider().getS3Client();
        this.caminho = caminho;
    }

    private boolean isValidFormat(String key) {
        return key != null && (key.toLowerCase().endsWith(".xls") || key.toLowerCase().endsWith(".xlsx"));
    }

    public List<Filme> extrairFilmes(String nomeArquivo) {

        if (!isValidFormat(nomeArquivo)) {
            System.out.println("O arquivo deve ser xls ou xlsx");

            return null;
        }

        List<Filme> filmesExtraidos = new ArrayList<>();

        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(this.caminho)
                .key(nomeArquivo)
                .build();

        try (
                ResponseInputStream<GetObjectResponse> s3Stream = s3Client.getObject(request);
                Workbook workbook = criarWorkbook(nomeArquivo, s3Stream)
            ) {

            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {

                String id = row.getCell(0).getStringCellValue();
                String categoria = row.getCell(1).getStringCellValue();
                String titulo = row.getCell(2).getStringCellValue();
                String diretor = row.getCell(3).getStringCellValue();
                String elenco = row.getCell(4).getStringCellValue();
                String pais = row.getCell(5).getStringCellValue();
                String dataLancamento = row.getCell(6).getStringCellValue();
                String nota = row.getCell(7).getStringCellValue();
                String duracao = row.getCell(8).getStringCellValue();
                String genero = row.getCell(9).getStringCellValue();
                String descricao = row.getCell(10).getStringCellValue();

                Filme filme = new Filme(
                        id,
                        categoria,
                        titulo,
                        diretor,
                        elenco,
                        pais,
                        dataLancamento,
                        nota,
                        duracao,
                        genero,
                        descricao
                );

                filmesExtraidos.add(filme);
            }

            return filmesExtraidos;
        } catch (IOException e) {
            return filmesExtraidos;
        }
    }

    private Workbook criarWorkbook(String nomeArquivo, InputStream stream) throws IOException {
        if (nomeArquivo.toLowerCase().endsWith(".xlsx")) {
            return new XSSFWorkbook(stream);
        }
        return new HSSFWorkbook(stream);
    }
}