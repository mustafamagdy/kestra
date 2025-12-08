package io.kestra.core.models.assets;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector;
import io.kestra.core.models.HasSource;
import io.kestra.core.serializers.JacksonMapper;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Represents a persistent Asset entity with the source.
 */
@Getter
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public class AssetSource extends Asset implements HasSource {
    private static final ObjectMapper YAML_MAPPER = JacksonMapper.ofYaml().copy()
        .setAnnotationIntrospector(new JacksonAnnotationIntrospector() {
            @Override
            public boolean hasIgnoreMarker(final AnnotatedMember m) {
                List<String> exclusions = Arrays.asList("deleted", "source");
                return exclusions.contains(m.getName()) || super.hasIgnoreMarker(m);
            }
        })
        .setDefaultPropertyInclusion(JsonInclude.Include.NON_DEFAULT);

    @Accessors(fluent = true)
    private String source;

    public AssetSource(String source, Asset asset) {
        super(
            asset.getTenantId(),
            asset.getNamespace(),
            asset.getId(),
            asset.getType(),
            asset.getDisplayName(),
            asset.getDescription(),
            asset.getMetadata(),
            asset.getCreated(),
            asset.getUpdated(),
            asset.isDeleted()
        );

        this.source = source;
    }

    @JsonCreator
    public AssetSource(String tenantId, String namespace, String id, String type, String displayName, String description, Map<String, Object> metadata, Instant created, Instant updated, boolean deleted, String source) {
        super(tenantId, namespace, id, type, displayName, description, metadata, created, updated, deleted);
        this.source = source;
    }

    public static AssetSource of(Asset asset) throws JsonProcessingException {
        return new AssetSource(
            asset.getTenantId(),
            asset.getNamespace(),
            asset.getId(),
            asset.getType(),
            asset.getDisplayName(),
            asset.getDescription(),
            asset.getMetadata(),
            asset.getCreated(),
            asset.getUpdated(),
            asset.isDeleted(),
            YAML_MAPPER.writeValueAsString(asset)
        );
    }
}
