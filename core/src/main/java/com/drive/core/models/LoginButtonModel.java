
package com.drive.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import com.adobe.cq.wcm.core.components.models.datalayer.ComponentData;
import com.adobe.cq.wcm.core.components.models.datalayer.builder.DataLayerBuilder;
import com.adobe.cq.wcm.core.components.util.ComponentUtils;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class LoginButtonModel {

    @Self
    private Resource resource;

    @ValueMapValue
    private String buttonText;

    @ValueMapValue
    private String buttonLink;

    @ValueMapValue
    private String openInNewTab;

    public String getButtonText() {
        return buttonText != null && !buttonText.trim().isEmpty()
                ? buttonText
                : "Login";
    }

    public String getButtonLink() {
        return buttonLink;
    }

    public String getOpenInNewTab() {
        return openInNewTab != null ? openInNewTab : "false";
    }

    // ACDL component registration
    public ComponentData getData() {

        if (resource == null ||
                !ComponentUtils.isDataLayerEnabled(resource)) {
            return null;
        }

        return DataLayerBuilder.forComponent()
                .withId(() -> resource.getPath())
                .withType(() -> "drive/components/login-button")
                .withTitle(this::getButtonText)
                .withText(this::getButtonText)
                .withLinkUrl(this::getButtonLink)
                .build();
    }
}
