package com.abgmc.launcher.downloader;

import java.net.URI;
import java.nio.file.Path;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class DownloadManager implements AutoCloseable {

    private final FileDownloader downloader;
    private final ExecutorService executor;

    public DownloadManager() {
        this.downloader = new FileDownloader();
        this.executor = Executors.newVirtualThreadPerTaskExecutor();
    }

    public DownloadManager(FileDownloader downloader) {
        this.downloader = Objects.requireNonNull(downloader);
        this.executor = Executors.newVirtualThreadPerTaskExecutor();
    }

    public DownloadResult download(DownloadRequest request)
            throws DownloadException {

        return downloader.download(request);
    }

    public Future<DownloadResult> downloadAsync(
            DownloadRequest request) {

        return executor.submit(() -> downloader.download(request));
    }

    public DownloadResult download(
            URI uri,
            Path destination) throws DownloadException {

        return downloader.download(uri, destination);
    }

    @Override
    public void close() {
        executor.close();
    }
}
