package com.signal.core;

import com.signal.model.Filme;
import com.signal.model.Log;
import com.signal.modules.filmes.InseridorFilmes;
import com.signal.modules.filmes.LeitorFilmes;
import com.signal.modules.logs.InseridorLogs;
import software.amazon.awssdk.services.s3.model.Bucket;
import software.amazon.awssdk.services.s3.model.S3Object;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;
    private final ConectorBucket conectorBucket;
    private final InseridorLogs inseridorLogs;
    private List<Filme> filmesEmMemoria = new ArrayList<>();

    public ConsoleMenu(Scanner scanner, ConectorBucket conectorBucket) {
        this.scanner = scanner;
        this.conectorBucket = conectorBucket;
        this.inseridorLogs = new InseridorLogs();
    }

    public void iniciar() {
        int optionScope;

        do {
            System.out.println("\n=== O QUE VOCÊ DESEJA ACESSAR? ===");
            System.out.println("1 - Bucket S3");
            System.out.println("0 - Sair");
            optionScope = lerOpcao();

            switch (optionScope) {
                case 1 -> menuS3();
                case 0 -> System.out.println("Encerrando aplicação...");
                default -> System.out.println("Opção inválida! Tente novamente.");
            }
        } while (optionScope != 0);
    }

    private void menuS3() {
        int optionFunction;

        do {
            System.out.println("\n=== O QUE VOCÊ DESEJA FAZER NO BUCKET S3? ===");
            System.out.println("1 - Listar Buckets");
            System.out.println("2 - Listar Objetos de um Bucket");
            System.out.println("3 - Ler arquivo Excel");
            System.out.println("0 - Voltar ao menu principal");
            optionFunction = lerOpcao();

            switch (optionFunction) {
                case 1 -> exibirBuckets();
                case 2 -> exibirObjetos();
                case 3 -> lerArquivoExcel();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida! Tente novamente.");
            }
        } while (optionFunction != 0);
    }

    private void exibirBuckets() {
        System.out.println("\n>> Buscando buckets...");
        List<Bucket> buckets = conectorBucket.listarBuckets();

        if (buckets.isEmpty()) {
            System.out.println("Nenhum bucket encontrado.");
            inseridorLogs.inserirLog(new Log(
                    "WARN",
                    "Nenhum bucket encontrado na conta S3.",
                    "ConsoleMenu.exibirBuckets",
                    LocalDateTime.now().toString()
            ));
            return;
        }

        System.out.println("Buckets disponíveis:");
        for (Bucket bucket : buckets) {
            System.out.println(" - " + bucket.name());
        }

        inseridorLogs.inserirLog(new Log(
                "INFO",
                "Listados " + buckets.size() + " buckets do S3.",
                "ConsoleMenu.exibirBuckets",
                LocalDateTime.now().toString()
        ));
    }

    private void exibirObjetos() {
        System.out.print("Digite o nome do Bucket: ");
        String bucketName = scanner.nextLine().trim();

        if (bucketName.isEmpty()) {
            System.out.println("Erro: O nome do bucket não pode ser vazio.");
            return;
        }

        System.out.println("\n>> Buscando objetos em '" + bucketName + "'...");
        List<S3Object> objetos = conectorBucket.listarObjetos(bucketName);

        if (objetos.isEmpty()) {
            System.out.println("Nenhum objeto encontrado (ou bucket inexistente).");
            inseridorLogs.inserirLog(new Log(
                    "WARN",
                    "Nenhum objeto encontrado no bucket '" + bucketName + "'.",
                    "ConsoleMenu.exibirObjetos",
                    LocalDateTime.now().toString()
            ));
            return;
        }

        System.out.println("Objetos encontrados:");
        for (S3Object obj : objetos) {
            System.out.println(" - " + obj.key() + " (" + obj.size() + " bytes)");
        }

        inseridorLogs.inserirLog(new Log(
                "INFO",
                "Listados " + objetos.size() + " objetos no bucket '" + bucketName + "'.",
                "ConsoleMenu.exibirObjetos",
                LocalDateTime.now().toString()
        ));
    }

    private void lerArquivoExcel() {
        System.out.print("Digite o nome do Bucket: ");
        String bucketName = scanner.nextLine().trim();

        if (bucketName.isEmpty()) {
            System.out.println("Erro: O nome do bucket não pode ser vazio.");
            return;
        }

        System.out.print("Digite o caminho/chave do arquivo no bucket (ex: filmes.xlsx): ");
        String nomeArquivo = scanner.nextLine().trim();

        if (nomeArquivo.isEmpty()) {
            System.out.println("Erro: O nome/chave do arquivo não pode ser vazio.");
            return;
        }

        System.out.println("\n>> Lendo arquivo '" + nomeArquivo + "' do bucket '" + bucketName + "'...");

        LeitorFilmes leitorFilmes = new LeitorFilmes(bucketName);
        List<Filme> filmesLidos = leitorFilmes.extrairFilmes(nomeArquivo);

        if (filmesLidos == null || filmesLidos.isEmpty()) {
            System.out.println("Nenhum filme carregado na memória.");
            inseridorLogs.inserirLog(new Log(
                    "WARN",
                    "Nenhum filme carregado a partir de '" + nomeArquivo + "' no bucket '" + bucketName + "'.",
                    "ConsoleMenu.lerArquivoExcel",
                    LocalDateTime.now().toString()
            ));
            return;
        }

        this.filmesEmMemoria = new ArrayList<>(filmesLidos);
        System.out.println("Sucesso! " + filmesEmMemoria.size() + " filmes salvos em memória.");
        inseridorLogs.inserirLog(new Log(
                "INFO",
                filmesEmMemoria.size() + " filmes carregados em memória do arquivo '" + nomeArquivo + "'.",
                "ConsoleMenu.lerArquivoExcel",
                LocalDateTime.now().toString()
        ));

        System.out.print("Deseja salvar os filmes no banco de dados? (s/n): ");
        String resposta = scanner.nextLine().trim().toLowerCase();

        if (resposta.equals("s") || resposta.equals("sim")) {
            System.out.println("\n>> Salvando filmes no banco de dados...");
            InseridorFilmes inseridorFilmes = new InseridorFilmes();
            inseridorFilmes.inserirFilmes(filmesEmMemoria);
            System.out.println("Filmes enviados para o banco de dados!");
            inseridorLogs.inserirLog(new Log(
                    "INFO",
                    "Filmes do arquivo '" + nomeArquivo + "' enviados para o banco de dados.",
                    "ConsoleMenu.lerArquivoExcel",
                    LocalDateTime.now().toString()
            ));
        } else {
            System.out.println("Inserção no banco cancelada. Dados mantidos apenas em memória.");
            inseridorLogs.inserirLog(new Log(
                    "INFO",
                    "Inserção no banco cancelada para o arquivo '" + nomeArquivo + "'.",
                    "ConsoleMenu.lerArquivoExcel",
                    LocalDateTime.now().toString()
            ));
        }
    }

    private int lerOpcao() {
        System.out.print("Escolha uma opção: ");
        if (scanner.hasNextInt()) {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            return opcao;
        }
        System.out.println("Erro: Digite apenas números!");
        scanner.nextLine();
        return -1;
    }
}