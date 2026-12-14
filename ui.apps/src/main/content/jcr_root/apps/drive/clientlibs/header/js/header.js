document.addEventListener("DOMContentLoaded", function () {

    const popupItems = document.querySelectorAll(".popup-item");
    const triggers = document.querySelectorAll(".popup-trigger");

    // Open and close navigation popup
    triggers.forEach(function (trigger) {

        trigger.addEventListener("click", function (event) {

            event.stopPropagation();

            const currentItem = trigger.closest(".popup-item");

            const isOpen = currentItem.classList.contains("popup-open");

            // Close all popup menus
            popupItems.forEach(function (item) {

                item.classList.remove("popup-open");

                const button = item.querySelector(".popup-trigger");

                button.setAttribute("aria-expanded", "false");

            });

            // Open selected popup
            if (!isOpen) {

                currentItem.classList.add("popup-open");

                trigger.setAttribute("aria-expanded", "true");

            }

        });

    });

    // Close popup when clicking outside
    document.addEventListener("click", function (event) {

        if (!event.target.closest(".popup-item")) {

            popupItems.forEach(function (item) {

                item.classList.remove("popup-open");

                const button = item.querySelector(".popup-trigger");

                button.setAttribute("aria-expanded", "false");

            });

        }

    });

    // Escape key
    document.addEventListener("keydown", function (event) {

        if (event.key === "Escape") {

            popupItems.forEach(function (item) {

                item.classList.remove("popup-open");

                const button = item.querySelector(".popup-trigger");

                button.setAttribute("aria-expanded", "false");

            });

        }

    });

    // Mobile navigation
    const mobileToggle = document.querySelector(".mobile-menu-toggle");
    const navigation = document.querySelector(".main-navigation");

    if (mobileToggle && navigation) {

        mobileToggle.addEventListener("click", function () {

            const isOpen = navigation.classList.toggle("mobile-open");

            mobileToggle.setAttribute("aria-expanded", isOpen);

        });

    }

});