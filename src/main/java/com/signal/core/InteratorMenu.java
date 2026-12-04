package com.signal.core;

import software.amazon.awssdk.services.s3.model.Bucket;
import software.amazon.awssdk.services.s3.model.S3Object;

import java.util.List;
import java.util.Scanner;

public class InteratorMenu {
    private final Scanner scanner;
    private final ConectorBucket conectorBucket;

    public InteratorMenu(Scanner scanner, ConectorBucket conectorBucket) {
        this.scanner = scanner;
        this.conectorBucket = conectorBucket;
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
            System.out.println("0 - Voltar ao menu principal");
            optionFunction = lerOpcao();

            switch (optionFunction) {
                case 1 -> exibirBuckets();
                case 2 -> exibirObjetos();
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
            return;
        }

        System.out.println("Buckets disponíveis:");
        for (Bucket bucket : buckets) {
            System.out.println(" - " + bucket.name());
        }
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
            return;
        }

        System.out.println("Objetos encontrados:");
        for (S3Object obj : objetos) {
            System.out.println(" - " + obj.key() + " (" + obj.size() + " bytes)");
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
