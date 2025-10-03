package io.github.lory1990.datocms.quarkus.service;

import io.github.lory1990.datocms.datocms.dto.GetDataRequestDTO;

import java.io.IOException;

public interface IDatoCmsService {

    <A> A getData(GetDataRequestDTO labelsDTO, Class<A> responseType) throws IOException, InterruptedException;
}
