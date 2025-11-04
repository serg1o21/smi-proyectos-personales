package com.smidev.appclientesconsumer.repository;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.specialized.AppendBlobClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.CompletableFuture;

@Repository
@RequiredArgsConstructor
public class BlobRepository {

    private final BlobContainerClient containerClient;

    public CompletableFuture<Void> saveEventAsync(String eventJson) {
        return CompletableFuture.runAsync(() -> {
            try {
                //Formato de fecha y hora
                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                String logEntry = String.format("[%s] trama: %s%n", timestamp, eventJson);

                //Nombre del archivo .log diario
                String logFileName = "appclientes-operaciones-"+new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + ".log";

                //Crear o obtener el AppendBlobClient
                AppendBlobClient appendBlobClient = containerClient
                        .getBlobClient(logFileName)
                        .getAppendBlobClient();

                //Si el blob no existe, crearlo
                if (!appendBlobClient.exists()) {
                    appendBlobClient.create();
                }
                //se agrega el nuevo evento al log al final
                byte[] logBytes = logEntry.getBytes(StandardCharsets.UTF_8);
                appendBlobClient.appendBlock(new ByteArrayInputStream(logBytes), logBytes.length);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
