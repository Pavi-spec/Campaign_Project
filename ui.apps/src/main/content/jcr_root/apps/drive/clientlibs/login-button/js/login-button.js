
(function () {
    "use strict";

    // Attach the ACDL listener only once
    function attachACDLListener() {

        if (!window.adobeDataLayer ||
            typeof window.adobeDataLayer.addEventListener !== "function") {
            console.warn("ACDL is not available.");
            return;
        }

        if (window.__loginButtonACDLListenerAttached) {
            return;
        }

        window.__loginButtonACDLListenerAttached = true;

        // Listen to the standard AEM click event
        window.adobeDataLayer.addEventListener(
            "cmp:click",
            function (event) {

                const path = event.eventInfo &&
                             event.eventInfo.path;

                if (!path) {
                    return;
                }

                // Get the AEM component ID from the event path
                const componentId =
                    path.replace(/^component\./, "");

                // Find the matching Login Button component
                const container = Array.from(
                    document.querySelectorAll(
                        "[data-login-component-path]"
                    )
                ).find(function (element) {
                    return element.getAttribute(
                        "data-login-component-path"
                    ) === componentId;
                });

                // Ignore clicks from other components
                if (!container) {
                    return;
                }

                const button = container.querySelector(
                    "[data-login-submit]"
                );

                if (!button) {
                    return;
                }

                const buttonText =
                    button.textContent.trim();

                const destination =
                    button.getAttribute(
                        "data-login-destination"
                    );

                const openInNewTab =
                    button.getAttribute(
                        "data-login-new-tab"
                    ) === "true";

                // Capture click details without pushing another event
                console.log("ACDL Login Button Click:", {
                    event: "cmp:click",
                    componentId: componentId,
                    buttonText: buttonText,
                    buttonLink: destination,
                    openInNewTab: openInNewTab
                });

            }
        );

        console.log("ACDL Login Button listener attached.");
    }

    // Existing navigation functionality
    function initializeLoginButtons() {

        document.querySelectorAll(
            "[data-login-submit]"
        ).forEach(function (button) {

            if (button.dataset.navigationHandlerAttached === "true") {
                return;
            }

            button.dataset.navigationHandlerAttached = "true";

            button.addEventListener("click", function (event) {

                // Login form buttons are handled by Login JS
                if (button.closest("[data-login-form]")) {
                    return;
                }

                event.preventDefault();

                const destination =
                    button.getAttribute(
                        "data-login-destination"
                    );

                const openInNewTab =
                    button.getAttribute(
                        "data-login-new-tab"
                    ) === "true";

                if (!destination || !destination.trim()) {
                    console.error("Configure Button Link in the dialog.");
                    return;
                }

                if (openInNewTab) {
                    window.open(destination, "_blank", "noopener,noreferrer");
                } else {
                    window.location.assign(destination);
                }
            });
        });
    }

    function initialize() {
        attachACDLListener();
        initializeLoginButtons();
    }

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", initialize);
    } else {
        initialize();
    }

})();
