package io.kestra.core.services;

import io.kestra.core.models.assets.Asset;
import io.kestra.core.models.assets.AssetIdentifier;
import io.kestra.core.models.assets.AssetSource;
import io.kestra.core.runners.Assets;
import io.kestra.core.runners.RunContext;
import io.micronaut.context.ApplicationContext;
import jakarta.inject.Singleton;

@Singleton
public class AssetManagerFactory {
    public Assets of(ApplicationContext applicationContext, RunContext.FlowInfo flowInfo, RunContext.ExecutionInfo executionInfo) {
        return new Assets() {
            @Override
            public void assetUsed(AssetIdentifier assetId) {
                throw new UnsupportedOperationException();
            }

            @Override
            public AssetSource upsert(AssetSource asset) {
                throw new UnsupportedOperationException();
            }
        };
    }
}
