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
        System.out.println("[Controller] 요청 시작 스레드: " + Thread.currentThread().getName() + " - WebClient 호출 시작");

        Mono<String> apiCallMono = webClient.get()
                .uri("/todos/1")
                .retrieve()
                .bodyToMono(String.class);

        System.out.println("[Controller] 메인 스레드는 API 응답을 기다리지 않고 다른 작업 수행 중...");
        System.out.println("[Controller] 다른 작업 완료: " + Thread.currentThread().getName());

        return apiCallMono.map(response -> {
            System.out.println("[Worker] 응답 처리 스레드: " + Thread.currentThread().getName());
            return "결과: " + response;
        });
    }
}
