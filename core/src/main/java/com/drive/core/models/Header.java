
package com.drive.core.models;

import java.util.List;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class Header {

    // GENERAL

    @ValueMapValue
    private String logoText;

    @ValueMapValue
    private String logoLink;

    @ValueMapValue
    private String ctaText;

    @ValueMapValue
    private String ctaLink;
    @ValueMapValue
    private String logoFileReference;

    @ValueMapValue
    private String logoAlt;

    // MAIN NAVIGATION PAGE LINKS

    @ValueMapValue
    private String aboutPageLink;

    @ValueMapValue
    private String servicesPageLink;

    @ValueMapValue
    private String resourcesPageLink;

    @ValueMapValue
    private String contactPageLink;


    // ABOUT MULTIFIELD

    @ChildResource
    private List<Resource> aboutLinks;

    @ValueMapValue
    private String aboutLabel;

    @ValueMapValue
    private String aboutHeading;

    @ValueMapValue
    private String aboutDescription;

    @ValueMapValue
    private String aboutImage;

    @ValueMapValue
    private String aboutImageAlt;

    @ValueMapValue
    private String aboutMainLink;

    @ValueMapValue
    private String aboutMainLinkText;


    // SERVICES MULTIFIELD

    @ChildResource
    private List<Resource> servicesLinks;

    @ValueMapValue
    private String servicesLabel;

    @ValueMapValue
    private String servicesHeading;

    @ValueMapValue
    private String servicesDescription;

    @ValueMapValue
    private String servicesImage;

    @ValueMapValue
    private String servicesImageAlt;

    @ValueMapValue
    private String servicesMainLink;

    @ValueMapValue
    private String servicesMainLinkText;


    // RESOURCES MULTIFIELD

    @ChildResource
    private List<Resource> resourcesLinks;

    @ValueMapValue
    private String resourcesLabel;

    @ValueMapValue
    private String resourcesHeading;

    @ValueMapValue
    private String resourcesDescription;

    @ValueMapValue
    private String resourcesImage;

    @ValueMapValue
    private String resourcesImageAlt;

    @ValueMapValue
    private String resourcesMainLink;

    @ValueMapValue
    private String resourcesMainLinkText;


    // CONTACT MULTIFIELD

    @ChildResource
    private List<Resource> contactLinks;

    @ValueMapValue
    private String contactLabel;

    @ValueMapValue
    private String contactHeading;

    @ValueMapValue
    private String contactDescription;

    @ValueMapValue
    private String contactImage;

    @ValueMapValue
    private String contactImageAlt;

    @ValueMapValue
    private String contactMainLink;

    @ValueMapValue
    private String contactMainLinkText;


    // GENERAL GETTERS

    public String getLogoText() {
        return logoText;
    }

    public String getLogoLink() {
        return logoLink;
    }

    public String getCtaText() {
        return ctaText;
    }

    public String getCtaLink() {
        return ctaLink;
    }

    public String getLogoFileReference() {
        return logoFileReference;
    }

    public String getLogoAlt() {
        return logoAlt;
    }

    // NAVIGATION PAGE LINK GETTERS

    public String getAboutPageLink() {
        return aboutPageLink;
    }

    public String getServicesPageLink() {
        return servicesPageLink;
    }

    public String getResourcesPageLink() {
        return resourcesPageLink;
    }

    public String getContactPageLink() {
        return contactPageLink;
    }


    // ABOUT GETTERS

    public List<Resource> getAboutLinks() {
        return aboutLinks;
    }

    public String getAboutLabel() {
        return aboutLabel;
    }

    public String getAboutHeading() {
        return aboutHeading;
    }

    public String getAboutDescription() {
        return aboutDescription;
    }

    public String getAboutImage() {
        return aboutImage;
    }

    public String getAboutImageAlt() {
        return aboutImageAlt;
    }

    public String getAboutMainLink() {
        return aboutMainLink;
    }

    public String getAboutMainLinkText() {
        return aboutMainLinkText;
    }


    // SERVICES GETTERS

    public List<Resource> getServicesLinks() {
        return servicesLinks;
    }

    public String getServicesLabel() {
        return servicesLabel;
    }

    public String getServicesHeading() {
        return servicesHeading;
    }

    public String getServicesDescription() {
        return servicesDescription;
    }

    public String getServicesImage() {
        return servicesImage;
    }

    public String getServicesImageAlt() {
        return servicesImageAlt;
    }

    public String getServicesMainLink() {
        return servicesMainLink;
    }

    public String getServicesMainLinkText() {
        return servicesMainLinkText;
    }


    // RESOURCES GETTERS

    public List<Resource> getResourcesLinks() {
        return resourcesLinks;
    }

    public String getResourcesLabel() {
        return resourcesLabel;
    }

    public String getResourcesHeading() {
        return resourcesHeading;
    }

    public String getResourcesDescription() {
        return resourcesDescription;
    }

    public String getResourcesImage() {
        return resourcesImage;
    }

    public String getResourcesImageAlt() {
        return resourcesImageAlt;
    }

    public String getResourcesMainLink() {
        return resourcesMainLink;
    }

    public String getResourcesMainLinkText() {
        return resourcesMainLinkText;
    }


    // CONTACT GETTERS

    public List<Resource> getContactLinks() {
        return contactLinks;
    }

    public String getContactLabel() {
        return contactLabel;
    }

    public String getContactHeading() {
        return contactHeading;
    }

    public String getContactDescription() {
        return contactDescription;
    }

    public String getContactImage() {
        return contactImage;
    }

    public String getContactImageAlt() {
        return contactImageAlt;
    }

    public String getContactMainLink() {
        return contactMainLink;
    }

    public String getContactMainLinkText() {
        return contactMainLinkText;
    }
}
