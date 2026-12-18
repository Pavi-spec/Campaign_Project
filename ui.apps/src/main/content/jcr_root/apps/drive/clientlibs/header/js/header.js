
document.addEventListener("DOMContentLoaded", function () {

    const popupItems = document.querySelectorAll(".popup-item");
    const triggers = document.querySelectorAll(".popup-trigger");

    // Close all dropdown popups
    function closeAllPopups() {

        popupItems.forEach(function (item) {

            item.classList.remove("popup-open");

            const button = item.querySelector(".popup-trigger");

            if (button) {
                button.setAttribute("aria-expanded", "false");
            }

        });

    }

    // Open and close dropdown using arrow button only
    triggers.forEach(function (trigger) {

        trigger.addEventListener("click", function (event) {

            event.preventDefault();
            event.stopPropagation();

            const currentItem = trigger.closest(".popup-item");

            if (!currentItem) return;

            const isOpen = currentItem.classList.contains("popup-open");

            closeAllPopups();

            if (!isOpen) {

                currentItem.classList.add("popup-open");

                trigger.setAttribute("aria-expanded", "true");

            }

        });

    });

    // Close dropdown when clicking outside header popups
    document.addEventListener("click", function (event) {

        if (!event.target.closest(".popup-item")) {
            closeAllPopups();
        }

    });

    // Close dropdown using Escape key
    document.addEventListener("keydown", function (event) {

        if (event.key === "Escape") {
            closeAllPopups();
        }

    });

    // Mobile navigation
    const mobileToggle = document.querySelector(".mobile-menu-toggle");
    const navigation = document.querySelector(".main-navigation");

    if (mobileToggle && navigation) {

        mobileToggle.addEventListener("click", function () {

            const isOpen = navigation.classList.toggle("mobile-open");

            mobileToggle.setAttribute("aria-expanded", String(isOpen));

            if (!isOpen) {
                closeAllPopups();
            }

        });

    }

    // Reset mobile navigation when resizing to desktop
    window.addEventListener("resize", function () {

        if (window.innerWidth > 900 && navigation) {

            navigation.classList.remove("mobile-open");

            if (mobileToggle) {
                mobileToggle.setAttribute("aria-expanded", "false");
            }

            closeAllPopups();

        }

    });

});
