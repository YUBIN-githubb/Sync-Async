package org.example.asynchronous.Sync_NonBlocking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.concurrent.Future;

@RestController
@RequiredArgsConstructor
public class Sync_NonBlocking {

    private final WebClient webClient;

    @GetMapping("/sync/nonblocking")
    public String getData() throws Exception {
        System.out.println("[Controller] 요청 시작: " + Thread.currentThread().getName());

        Future<String> future = webClient.get()
                .uri("todos/1")
                .retrieve()
                .bodyToMono(String.class)
                .toFuture();

        // 작업이 완료될 때까지 계속 확인 (polling)
        while (!future.isDone()) {
            System.out.println("작업 완료 여부 확인 중...");
            //Thread.sleep(100);
        }

        String result = future.get();
        System.out.println("[Controller] 요청 완료: " + Thread.currentThread().getName());
        return "결과: " + result;
    }
}


