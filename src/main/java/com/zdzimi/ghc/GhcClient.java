package com.zdzimi.ghc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
class GhcClient {

    private final RestClient restClient = RestClient.create();
    @Value("${github.url}")
    private String gitHubUrl;

    List<Repository> findRepositories(String username) {
        return restClient.get()
                .uri("%s/users/%s/repos".formatted(gitHubUrl, username))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    List<Branch> findBranches(String ownerLogin, String repositoryName) {
        return restClient.get()
                .uri("%s/repos/%s/%s/branches".formatted(gitHubUrl, ownerLogin, repositoryName))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

}
