package com.signal.modules.filmes;

import com.signal.core.LeitorExcel;
import com.signal.model.Filme;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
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

    private final DataFormatter formatter = new DataFormatter();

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
            System.out.println("Total de abas: " + workbook.getNumberOfSheets()
                    + " | Nome aba 0: " + sheet.getSheetName()
                    + " | Ultima linha (getLastRowNum): " + sheet.getLastRowNum());
            for (Row row : sheet) {
                if (row == null || row.getRowNum() == 0 || isRowEmpty(row)) {
                    continue;
                }

                String id = lerCelula(row, 0);
                String categoria = lerCelula(row, 1);
                String titulo = lerCelula(row, 2);
                String diretor = lerCelula(row, 3);
                String elenco = lerCelula(row, 4);
                String pais = lerCelula(row, 5);
                String dataLancamento = lerCelula(row, 6);
                String nota = lerCelula(row, 7);
                String duracao = lerCelula(row, 8);
                String genero = lerCelula(row, 9);
                String descricao = lerCelula(row, 10);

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

            System.out.println(filmesExtraidos);

            return filmesExtraidos;
        } catch (IOException e) {
            return filmesExtraidos;
        }
    }

    private String lerCelula(Row row, int indice) {
        Cell cell = row.getCell(indice, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) {
            return "";
        }
        return formatter.formatCellValue(cell).trim();
    }

    private boolean isRowEmpty(Row row) {
        for (int i = 0; i <= 10; i++) {
            if (!lerCelula(row, i).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}