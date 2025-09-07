package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @GetMapping("/count")
    public Integer getCount(){
        return 20;
    }

    @GetMapping(value="/count-reactive", produces = "text/event-stream")
    public Mono<Integer> getReactiveCount(){
        return Mono.just(20);
    }

    @GetMapping("/all")
    public List<Integer> getAll() throws InterruptedException {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            list.add(i);
            Thread.sleep(500);
        }
        return list;
    }

    @GetMapping(value = "/all-reactive", produces = "text/event-stream")
    public Flux<Integer> getReactiveAll()  {

        return Flux.create(listFluxSink -> {
            for (int i = 0; i < 20; i++) {
                listFluxSink.next(i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }
            listFluxSink.complete();
        });
    }


}
