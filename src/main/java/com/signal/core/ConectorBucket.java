package com.signal.core;

import com.signal.core.providers.S3Provider;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.Bucket;
import software.amazon.awssdk.services.s3.model.ListObjectsRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.model.S3Object;

import java.util.ArrayList;
import java.util.List;

public class ConectorBucket {

    private final S3Client s3Client;

    public ConectorBucket() {
        this.s3Client = new S3Provider().getS3Client();
    }

    public List<Bucket> listarBuckets() {
        List<Bucket> buckets = new ArrayList<>();

        try {
            buckets.addAll(s3Client.listBuckets().buckets());
        } catch (S3Exception e) {
            System.err.println("Erro ao listar buckets: " + e.getMessage());
        }

        return buckets;
    }

    public List<S3Object> listarObjetos(String bucketName) {
        List<S3Object> objetos = new ArrayList<>();

        try {
            ListObjectsRequest requisicao = ListObjectsRequest.builder()
                    .bucket(bucketName)
                    .build();

            objetos.addAll(s3Client.listObjects(requisicao).contents());
        } catch (S3Exception e) {
            System.err.println("Erro ao listar objetos no bucket: " + e.getMessage());
        }

        return objetos;
    }
}
