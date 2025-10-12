// Wedding Script JavaScript

// Add immediate console log to verify script loading
console.log('Wedding script loaded successfully!');

document.addEventListener('DOMContentLoaded', function() {
    console.log('DOM loaded, initializing wedding components...');
    // Initialize all components
    initCountdown();
    initSmoothScrolling();
    initNavbarScroll();
    initGalleryLightbox();
    initFormValidation();
    initAnimations();

    // Verify RSVP function is available
    console.log('scrollToRSVP function available:', typeof scrollToRSVP === 'function');
});

// Countdown Timer
function initCountdown() {
    // Set wedding date to July 4, 2026 at 12:00 PM (noon)
    const weddingDate = new Date('2026-07-04T12:00:00').getTime();

    function updateCountdown() {
        const now = new Date().getTime();
        const timeLeft = weddingDate - now;

        // Debug logging to check if countdown is working
        console.log('Current time:', new Date(now));
        console.log('Wedding date:', new Date(weddingDate));
        console.log('Time left (ms):', timeLeft);

        if (timeLeft > 0) {
            const days = Math.floor(timeLeft / (1000 * 60 * 60 * 24));
            const hours = Math.floor((timeLeft % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
            const minutes = Math.floor((timeLeft % (1000 * 60 * 60)) / (1000 * 60));
            const seconds = Math.floor((timeLeft % (1000 * 60)) / 1000);

            console.log(`Countdown: ${days}d ${hours}h ${minutes}m ${seconds}s`);

            // Safely update elements with null checks
            const daysElement = document.getElementById('days');
            const hoursElement = document.getElementById('hours');
            const minutesElement = document.getElementById('minutes');
            const secondsElement = document.getElementById('seconds');

            if (daysElement) {
                daysElement.textContent = days.toString();
                console.log('Updated days element:', days);
            } else {
                console.warn('Days element not found');
            }

            if (hoursElement) {
                hoursElement.textContent = hours.toString().padStart(2, '0');
                console.log('Updated hours element:', hours);
            } else {
                console.warn('Hours element not found');
            }

            if (minutesElement) {
                minutesElement.textContent = minutes.toString().padStart(2, '0');
                console.log('Updated minutes element:', minutes);
            } else {
                console.warn('Minutes element not found');
            }

            if (secondsElement) {
                secondsElement.textContent = seconds.toString().padStart(2, '0');
                console.log('Updated seconds element:', seconds);
            } else {
                console.warn('Seconds element not found');
            }

            // Make sure the countdown timer container is visible
            const countdownTimer = document.querySelector('.countdown-timer');
            if (countdownTimer) {
                countdownTimer.style.display = 'flex';
            }

        } else {
            console.log('Wedding day has arrived!');
            // Only show celebration message when the wedding day has actually arrived
            const daysElement = document.getElementById('days');
            const hoursElement = document.getElementById('hours');
            const minutesElement = document.getElementById('minutes');
            const secondsElement = document.getElementById('seconds');

            if (daysElement) daysElement.textContent = '00';
            if (hoursElement) hoursElement.textContent = '00';
            if (minutesElement) minutesElement.textContent = '00';
            if (secondsElement) secondsElement.textContent = '00';

            // Add celebration animation
            const countdownTimer = document.querySelector('.countdown-timer');
            if (countdownTimer) {
                countdownTimer.innerHTML =
                    '<div class="celebration-message"><h3>🎉 The Big Day is Here! 🎉</h3></div>';
            }
        }
    }

    // Initial update
    console.log('Initializing countdown...');
    updateCountdown();
    // Update every second
    const intervalId = setInterval(updateCountdown, 1000);

    // Store interval ID for potential cleanup
    window.countdownInterval = intervalId;
}

// Smooth Scrolling for Navigation
function initSmoothScrolling() {
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function (e) {
            e.preventDefault();

            const targetId = this.getAttribute('href');
            const target = document.querySelector(targetId);

            if (target) {
                const headerOffset = 80;
                const elementPosition = target.getBoundingClientRect().top;
                const offsetPosition = elementPosition + window.pageYOffset - headerOffset;

                window.scrollTo({
                    top: offsetPosition,
                    behavior: 'smooth'
                });

                // Update URL hash without jumping
                if (history.pushState) {
                    history.pushState(null, null, targetId);
                } else {
                    location.hash = targetId;
                }
            } else {
                console.warn(`Target element ${targetId} not found`);
            }
        });
    });

    // Also handle direct hash navigation on page load
    if (window.location.hash) {
        setTimeout(() => {
            const target = document.querySelector(window.location.hash);
            if (target) {
                const headerOffset = 80;
                const elementPosition = target.getBoundingClientRect().top;
                const offsetPosition = elementPosition + window.pageYOffset - headerOffset;

                window.scrollTo({
                    top: offsetPosition,
                    behavior: 'smooth'
                });
            }
        }, 100);
    }
}

// Navbar Scroll Effect
function initNavbarScroll() {
    window.addEventListener('scroll', function() {
        const navbar = document.querySelector('.navbar');
        if (window.scrollY > 100) {
            navbar.classList.add('scrolled');
            navbar.style.background = 'rgba(255, 255, 255, 0.95)';
            navbar.style.backdropFilter = 'blur(10px)';
        } else {
            navbar.classList.remove('scrolled');
            navbar.style.background = 'rgba(255, 255, 255, 1)';
            navbar.style.backdropFilter = 'none';
        }
    });
}

// Gallery Lightbox Effect
function initGalleryLightbox() {
    const galleryItems = document.querySelectorAll('.gallery-item img');

    galleryItems.forEach(img => {
        img.addEventListener('click', function() {
            createLightbox(this.src, this.alt);
        });

        img.style.cursor = 'pointer';
    });
}

function createLightbox(src, alt) {
    const lightbox = document.createElement('div');
    lightbox.className = 'lightbox';
    lightbox.innerHTML = `
        <div class="lightbox-content">
            <span class="lightbox-close">&times;</span>
            <img src="${src}" alt="${alt}" class="lightbox-image">
            <div class="lightbox-caption">${alt}</div>
        </div>
    `;

    // Add lightbox styles
    lightbox.style.cssText = `
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background: rgba(0, 0, 0, 0.9);
        display: flex;
        align-items: center;
        justify-content: center;
        z-index: 10000;
        opacity: 0;
        transition: opacity 0.3s ease;
    `;

    document.body.appendChild(lightbox);

    // Trigger animation
    setTimeout(() => {
        lightbox.style.opacity = '1';
    }, 10);

    // Store original overflow value
    const originalOverflow = document.body.style.overflow;

    // Close functionality
    const closeBtn = lightbox.querySelector('.lightbox-close');
    const closeLightbox = () => {
        lightbox.style.opacity = '0';

        // Immediately restore scrolling
        document.body.style.overflow = originalOverflow;

        setTimeout(() => {
            if (document.body.contains(lightbox)) {
                document.body.removeChild(lightbox);
            }
        }, 300);
    };

    closeBtn.addEventListener('click', closeLightbox);
    lightbox.addEventListener('click', function(e) {
        if (e.target === lightbox) {
            closeLightbox();
        }
    });

    // Add keyboard support for closing with Escape key
    const handleKeyDown = (e) => {
        if (e.key === 'Escape') {
            closeLightbox();
            document.removeEventListener('keydown', handleKeyDown);
        }
    };
    document.addEventListener('keydown', handleKeyDown);

    // Prevent body scroll only after storing original value
    document.body.style.overflow = 'hidden';
}

// Form Validation and Enhancement
function initFormValidation() {
    const rsvpForm = document.getElementById('rsvpForm');
    if (rsvpForm) {
        rsvpForm.addEventListener('submit', function(e) {
            if (!validateForm(this)) {
                e.preventDefault();
            } else {
                // Show loading state
                const submitBtn = this.querySelector('button[type="submit"]');
                const originalText = submitBtn.textContent;
                submitBtn.innerHTML = '<span class="loading"></span> Sending...';
                submitBtn.disabled = true;

                // Re-enable after 3 seconds (in case of error)
                setTimeout(() => {
                    submitBtn.textContent = originalText;
                    submitBtn.disabled = false;
                }, 3000);
            }
        });

        // Real-time validation
        const inputs = rsvpForm.querySelectorAll('input, select, textarea');
        inputs.forEach(input => {
            input.addEventListener('blur', function() {
                validateField(this);
            });
        });
    }
}

function validateForm(form) {
    let isValid = true;
    const requiredFields = form.querySelectorAll('[required]');

    requiredFields.forEach(field => {
        if (!validateField(field)) {
            isValid = false;
        }
    });

    return isValid;
}

function validateField(field) {
    const value = field.value.trim();
    let isValid = true;
    let message = '';

    // Check if required field is empty
    if (field.hasAttribute('required') && !value) {
        isValid = false;
        message = 'This field is required';
    }

    // Email validation
    if (field.type === 'email' && value) {
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(value)) {
            isValid = false;
            message = 'Please enter a valid email address';
        }
    }

    // Show/hide error message
    let errorDiv = field.parentNode.querySelector('.error-message');
    if (!isValid) {
        if (!errorDiv) {
            errorDiv = document.createElement('div');
            errorDiv.className = 'error-message';
            errorDiv.style.cssText = 'color: #ff6b6b; font-size: 0.8rem; margin-top: 5px;';
            field.parentNode.appendChild(errorDiv);
        }
        errorDiv.textContent = message;
        field.style.borderColor = '#ff6b6b';
    } else {
        if (errorDiv) {
            errorDiv.remove();
        }
        field.style.borderColor = '';
    }

    return isValid;
}

// Scroll Animations
function initAnimations() {
    // Intersection Observer for fade-in animations
    const observerOptions = {
        threshold: 0.1,
        rootMargin: '0px 0px -50px 0px'
    };

    const observer = new IntersectionObserver(function(entries) {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
            }
        });
    }, observerOptions);

    // Add animation styles and observe elements
    const animatedElements = document.querySelectorAll('.detail-card, .gallery-item, .timeline-item');
    animatedElements.forEach((el, index) => {
        el.style.opacity = '0';
        el.style.transform = 'translateY(30px)';
        el.style.transition = `opacity 0.6s ease ${index * 0.1}s, transform 0.6s ease ${index * 0.1}s`;
        observer.observe(el);
    });
}

// RSVP Scroll Function - This is the missing function that the HTML button calls
function scrollToRSVP(event) {
    console.log('scrollToRSVP function called');
    if (event) {
        event.preventDefault();
    }

    const target = document.getElementById('rsvp');
    if (target) {
        const headerOffset = 80;
        const elementPosition = target.getBoundingClientRect().top;
        const offsetPosition = elementPosition + window.pageYOffset - headerOffset;

        window.scrollTo({
            top: offsetPosition,
            behavior: 'smooth'
        });

        console.log('Successfully scrolled to RSVP section');

        // Optional: Focus on the first form input after scrolling
        setTimeout(() => {
            const firstInput = target.querySelector('input');
            if (firstInput) {
                firstInput.focus();
            }
        }, 800);
    } else {
        console.error('RSVP section not found!');
    }
}

// Make scrollToRSVP function globally available
window.scrollToRSVP = scrollToRSVP;

// Utility Functions
function showNotification(message, type = 'success') {
    const notification = document.createElement('div');
    notification.className = `alert alert-${type} alert-dismissible fade show position-fixed`;
    notification.style.cssText = 'top: 70px; right: 20px; z-index: 9999; min-width: 300px;';
    notification.innerHTML = `
        ${message}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    `;

    document.body.appendChild(notification);

    // Auto-remove after 5 seconds
    setTimeout(() => {
        if (notification.parentNode) {
            notification.classList.remove('show');
            setTimeout(() => {
                if (notification.parentNode) {
                    notification.parentNode.removeChild(notification);
                }
            }, 150);
        }
    }, 5000);
}

// Guest List Modal Functions (if needed)
function populateViewModal(guestData) {
    document.getElementById('viewFirstName').textContent = guestData.guest1 || 'N/A';
    document.getElementById('viewLastName').textContent = guestData.guest2 || 'N/A';
    document.getElementById('viewEmail').textContent = guestData.email || 'N/A';
    document.getElementById('viewPhone').textContent = guestData.phone || 'N/A';
    document.getElementById('viewAttending').textContent = guestData.attending ? 'Yes' : 'No';
    document.getElementById('viewGuestCount').textContent = guestData.kidsAmount || '0';
    document.getElementById('viewMessage').textContent = guestData.additionalComment || 'No message';
}

function populateEditModal(guestData) {
    document.getElementById('editGuestId').value = guestData.guestId;
    document.getElementById('editFirstName').value = guestData.guest1 || '';
    document.getElementById('editLastName').value = guestData.guest2 || '';
    document.getElementById('editEmail').value = guestData.email || '';
    document.getElementById('editPhone').value = guestData.phone || '';
    document.getElementById('editAttending').value = guestData.attending ? 'true' : 'false';
    document.getElementById('editGuestCount').value = guestData.kidsAmount || '';
    document.getElementById('editMessage').value = guestData.additionalComment || '';
}

// Add custom styles for lightbox
const lightboxStyles = `
    .lightbox-content {
        position: relative;
        max-width: 90%;
        max-height: 90%;
        display: flex;
        flex-direction: column;
        align-items: center;
    }

    .lightbox-close {
        position: absolute;
        top: -40px;
        right: -40px;
        color: white;
        font-size: 40px;
        cursor: pointer;
        z-index: 10001;
        width: 40px;
        height: 40px;
        display: flex;
        align-items: center;
        justify-content: center;
        background: rgba(0, 0, 0, 0.5);
        border-radius: 50%;
        transition: background 0.3s ease;
    }

    .lightbox-close:hover {
        background: rgba(0, 0, 0, 0.8);
    }

    .lightbox-image {
        max-width: 100%;
        max-height: 80vh;
        border-radius: 10px;
        box-shadow: 0 20px 60px rgba(0, 0, 0, 0.5);
    }

    .lightbox-caption {
        color: white;
        margin-top: 20px;
        font-size: 1.2rem;
        text-align: center;
    }

    .celebration-message {
        text-align: center;
        animation: bounce 2s infinite;
    }

    @keyframes bounce {
        0%, 20%, 50%, 80%, 100% { transform: translateY(0); }
        40% { transform: translateY(-10px); }
        60% { transform: translateY(-5px); }
    }
`;

// Inject styles
const styleSheet = document.createElement('style');
styleSheet.textContent = lightboxStyles;
document.head.appendChild(styleSheet);
