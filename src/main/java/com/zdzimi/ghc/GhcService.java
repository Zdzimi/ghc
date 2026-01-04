package com.zdzimi.ghc;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
class GhcService {

    private final GhcClient ghcClient;

    GhcService(GhcClient ghcClient) {
        this.ghcClient = ghcClient;
    }

    List<Repository> getUsersRepositories(String ownerLogin) {
        List<Repository> repositories = ghcClient.findRepositories(ownerLogin).stream()
                .filter(r -> r.getFork() == false)
                .collect(Collectors.toList());

        for (Repository repository : repositories) {
            repository.setBranches(
                    ghcClient.findBranches(ownerLogin, repository.getName())
            );
        }

        return repositories;
    }

}
