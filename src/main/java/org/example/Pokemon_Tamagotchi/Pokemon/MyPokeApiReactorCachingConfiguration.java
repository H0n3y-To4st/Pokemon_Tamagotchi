package org.example.Pokemon_Tamagotchi.Pokemon;


import io.netty.resolver.DefaultAddressResolverGroup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;
import skaro.pokeapi.PokeApiReactorCachingConfiguration;
import skaro.pokeapi.client.PokeApiClient;
import skaro.pokeapi.resource.pokemon.Pokemon;

import java.time.Duration;

@Configuration
@Import(PokeApiReactorCachingConfiguration.class)
public class MyPokeApiReactorCachingConfiguration {

    @Autowired
    private PokeApiClient pokeApiClient;

    public void printPokemon() {
        pokeApiClient.getResource(Pokemon.class, "pikachu")
                .map(pokemon -> String.format("%s has this id: %d", pokemon.getName(), pokemon.getId()))
                .subscribe(System.out::println);
    }

    @Bean
    public ConnectionProvider connectionProvider() {
        return ConnectionProvider.builder("Auto refresh & no connection limit")
                .maxIdleTime(Duration.ofSeconds(10))
                .maxConnections(500)
                .pendingAcquireMaxCount(-1)
                .build();
    }

    @Bean
    public HttpClient httpClient(ConnectionProvider connectionProvider) {
        return HttpClient.create(connectionProvider)
                .compress(true)
                .resolver(DefaultAddressResolverGroup.INSTANCE);
    }
}
