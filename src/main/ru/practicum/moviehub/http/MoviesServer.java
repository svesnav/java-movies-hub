package ru.practicum.moviehub.http;

import com.sun.net.httpserver.HttpServer;
import ru.practicum.moviehub.store.MoviesStore;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.logging.Logger; // Я думаю, что использовать логгер будет более правильным решением, чем println()

public class MoviesServer {
    private final HttpServer server;
    private final Logger logger = Logger.getLogger("MoviesServer");

    public MoviesServer(MoviesStore moviesStore, int port) {
        try {
            server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/movies", new MoviesHandler(moviesStore));
        } catch (IOException e) {
            throw new RuntimeException("Не удалось создать HTTP-сервер", e);
        }
    }

    public void start() {

        server.start();
        logger.info("HTTP Сервер запущен на порте: " + server.getAddress().getPort());
    }

    public void stop() {
        server.stop(0);
        logger.info("HTTP Сервер остановлен!");
    }
}