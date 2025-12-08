package io.kestra.core.runners;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.kestra.core.models.assets.AssetIdentifier;
import io.kestra.core.models.assets.AssetSource;
import io.kestra.core.queues.QueueException;

public interface Assets {
    void assetUsed(AssetIdentifier assetId) throws JsonProcessingException, QueueException;

    AssetSource upsert(AssetSource asset) throws QueueException;
}
