package com.zdzimi.ghc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ghc")
public class GhcController {

    private final GhcService ghcService;

    GhcController(GhcService ghcService) {
        this.ghcService = ghcService;
    }

    @GetMapping("/{ownerLogin}")
    public List<Repository> getUsersRepositories(@PathVariable String ownerLogin) {
        return ghcService.getUsersRepositories(ownerLogin);
    }

}
