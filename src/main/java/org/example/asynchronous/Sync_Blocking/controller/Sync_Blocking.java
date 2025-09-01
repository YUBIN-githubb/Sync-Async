package org.example.asynchronous.Sync_Blocking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class Sync_Blocking {

    private final WebClient webClient;

    @GetMapping("/sync/blocking")
    public String getData() throws InterruptedException {
        System.out.println("[Controller] 요청 시작: " + Thread.currentThread().getName());

        Thread.sleep(2000);

        String response = webClient.get()
                .uri("todos/1")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        System.out.println("[Controller] 메인 스레드는 API 응답을 기다려야만 다음 작업 수행 가능");

        System.out.println("[Controller] 요청 완료: " + Thread.currentThread().getName());
        return "결과: " + response;
    }
}
