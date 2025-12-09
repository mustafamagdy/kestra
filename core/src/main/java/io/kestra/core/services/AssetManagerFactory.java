package io.kestra.core.services;

import io.kestra.core.models.assets.Asset;
import io.kestra.core.models.assets.AssetIdentifier;
import io.kestra.core.runners.Assets;
import io.kestra.core.runners.RunContext;
import jakarta.inject.Singleton;

import java.util.Collections;
import java.util.List;

@Singleton
public class AssetManagerFactory {
    public Assets of(RunContext.FlowInfo flowInfo, RunContext.ExecutionInfo executionInfo) {
        return new Assets() {
            @Override
            public void upsert(Asset asset) {
                throw new UnsupportedOperationException();
            }

            @Override
            public List<Asset> outputs() {
                return Collections.emptyList();
            }
        };
    }
}
