package com.signal.modules.filmes;

import com.signal.core.LeitorExcel;
import com.signal.model.Filme;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LeitorFilmes extends LeitorExcel {

    public LeitorFilmes(String caminho) {
        super(caminho);
    }

    public List<Filme> extrairFilmes(String nomeArquivo) {

        if (!super.isValidFormat(nomeArquivo)) {
            System.out.println("O arquivo deve ser xls ou xlsx");

            return null;
        }

        List<Filme> filmesExtraidos = new ArrayList<>();

        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(super.getCaminho())
                .key(nomeArquivo)
                .build();

        try (
                ResponseInputStream<GetObjectResponse> s3Stream = super.getS3Client().getObject(request);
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
}
