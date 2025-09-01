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

        Mono<String> blockingTaskMono = Mono.fromCallable(() -> {
            System.out.println("[Worker] 블로킹 작업 시작 스레드: " + Thread.currentThread().getName());

            // WebClient 호출 결과를 블로킹해서 기다리는 부분
            String response = webClient.get()
                    .uri("/todos/1")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            System.out.println("[Worker] 블로킹 작업 완료. 결과 수신.");
            return response;
        }).subscribeOn(Schedulers.boundedElastic()); // <-- 블로킹 작업을 별도 스레드로 위임

        System.out.println("[Controller] 메인 스레드는 블로킹 작업을 기다리지 않고 다른 작업 수행 중...");
        System.out.println("[Controller] 다른 작업 완료: " + Thread.currentThread().getName());


        return blockingTaskMono.map(result -> "결과: " + result);
    }
}
