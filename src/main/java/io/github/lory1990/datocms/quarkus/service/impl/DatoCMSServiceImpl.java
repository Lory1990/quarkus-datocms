package io.github.lory1990.datocms.quarkus.service.impl;

import io.github.lory1990.datocms.quarkus.service.IDatoCmsService;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import io.github.lory1990.datocms.datocms.DatoCMSClient;
import io.github.lory1990.datocms.datocms.dto.GetDataRequestDTO;

import java.io.IOException;

@ApplicationScoped
public class DatoCMSServiceImpl implements IDatoCmsService {

    @ConfigProperty(name = "datocms.api-key")
    private String apiKey;

    @ConfigProperty(name = "datocms.environment")
    private String environment;

    @Override
    public <A> A getData(GetDataRequestDTO labelsDTO, Class<A> responseType) throws IOException, InterruptedException {
        return new DatoCMSClient(apiKey, environment).getData(labelsDTO, responseType);
    }


}
