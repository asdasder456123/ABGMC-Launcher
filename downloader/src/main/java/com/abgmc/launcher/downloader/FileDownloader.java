package com.abgmc.launcher.downloader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Objects;
import java.util.function.Consumer;

public final class FileDownloader {

    private final HttpClient client;
    private final Consumer<DownloadProgress> progressListener;

    public FileDownloader() {
        this(null);
    }

    public FileDownloader(Consumer<DownloadProgress> progressListener) {
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        this.progressListener = progressListener;
    }

    public DownloadResult download(DownloadRequest request)
            throws DownloadException {

        Objects.requireNonNull(request, "request");

        Path destination = request.destination().toAbsolutePath().normalize();
        Path parent = destination.getParent();

        try {
            if (parent != null) {
                Files.createDirectories(parent);
            }

            Path temporary = destination.resolveSibling(
                    destination.getFileName() + ".part"
            );

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(request.uri())
                    .timeout(Duration.ofMinutes(10))
                    .GET()
                    .build();

            HttpResponse<InputStream> response =
                    client.send(httpRequest, HttpResponse.BodyHandlers.ofInputStream());

            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                response.body().close();
                throw new DownloadException(
                        "HTTP download failed: " + response.statusCode()
                );
            }

            long total = response.headers()
                    .firstValueAsLong("Content-Length")
                    .orElse(-1L);

            long downloaded = 0;

            try (InputStream input = response.body();
                 OutputStream output = Files.newOutputStream(temporary)) {

                byte[] buffer = new byte[64 * 1024];
                int read;

                while ((read = input.read(buffer)) != -1) {
                    output.write(buffer, 0, read);
                    downloaded += read;

                    if (progressListener != null) {
                        progressListener.accept(
                                new DownloadProgress(downloaded, total)
                        );
                    }
                }
            }

            if (!HashVerifier.matchesSha1(
                    temporary,
                    request.expectedSha1())) {

                Files.deleteIfExists(temporary);

                throw new DownloadException(
                        "SHA-1 verification failed for " + destination
                );
            }

            Files.move(
                    temporary,
                    destination,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
            );

            return new DownloadResult(
                    destination,
                    Files.size(destination),
                    HashVerifier.sha1(destination)
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new DownloadException("Download interrupted", e);

        } catch (IOException e) {
            throw new DownloadException(
                    "Failed to download " + request.uri(),
                    e
            );
        }
    }

    public DownloadResult download(URI uri, Path destination)
            throws DownloadException {

        return download(new DownloadRequest(uri, destination, null));
    }
}
