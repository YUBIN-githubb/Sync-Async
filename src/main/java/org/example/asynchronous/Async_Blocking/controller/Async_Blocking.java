package org.example.asynchronous.Async_Blocking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequiredArgsConstructor
public class Async_Blocking {

    private final WebClient webClient;

    @GetMapping("/async/blocking")
    public Mono<String> getData() {
        System.out.println("[Controller] 요청 시작 스레드: " + Thread.currentThread().getName());

        return Mono.fromCallable(() -> {
                    System.out.println("[Worker] 블로킹 작업 시작 스레드: " + Thread.currentThread().getName());

                    String response = webClient.get()
                            .uri("/todos/1")
                            .retrieve()
                            .bodyToMono(String.class)
                            .block();

                    System.out.println("[Worker] 블로킹 작업 완료");
                    return "결과: " + response;
                })
                // 블로킹 작업을 전용 스레드 풀에 위임
                .subscribeOn(Schedulers.boundedElastic());
    }
}
