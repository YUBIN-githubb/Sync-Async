package org.example.asynchronous.Async_NonBlocking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class Async_NonBlocking {

    private final WebClient webClient;

    @GetMapping("/async/nonblocking")
    public Mono<String> getData() {
        System.out.println("[Controller] 요청 시작 스레드: " + Thread.currentThread().getName());

        return webClient.get()
                .uri("/todos/1")
                .retrieve()
                .bodyToMono(String.class)
                .map(response -> {
                    // 이 블록은 WebClient가 응답을 받았을 때 실행됨
                    System.out.println("[Worker] 응답 처리 스레드: " + Thread.currentThread().getName());
                    return "결과: " + response;
                });
    }
}
