package io.kestra.core.models.assets;

import io.micronaut.core.annotation.Introspected;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Introspected
public class AssetsDeclaration {
    private List<AssetIdentifier> inputs;

    private List<Asset> outputs;
}
