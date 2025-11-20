function markInvalid(input) {
    input.style.borderColor = "#dc2626";
    input.style.boxShadow = "0 0 5px rgba(220, 38, 38, 0.4)";
}

function clearInvalid(input) {
    input.style.borderColor = "#d1d5db";
    input.style.boxShadow = "none";
}

function smoothScrollToTop() {
    window.scrollTo({ top: 0, behavior: "smooth" });
}

document.addEventListener("DOMContentLoaded", () => {
    const loginForm = document.querySelector("form[action='/login']");
    if (loginForm) {
        const email = loginForm.querySelector("input[name='username']");
        const pass = loginForm.querySelector("input[name='password']");
        loginForm.addEventListener("submit", (e) => {
            let ok = true;
            if (!email.value.trim()) { markInvalid(email); ok = false; }
            if (!pass.value.trim()) { markInvalid(pass); ok = false; }
            if (!ok) e.preventDefault();
        });
        email.addEventListener("input", () => clearInvalid(email));
        pass.addEventListener("input", () => clearInvalid(pass));
    }

    const registerForm = document.querySelector("form[action='/register']");
    if (registerForm) {
        const email = registerForm.querySelector("input[type='email']");
        const pass = registerForm.querySelector("input[type='password']");
        registerForm.addEventListener("submit", (e) => {
            let ok = true;
            if (!email.value.includes("@")) { markInvalid(email); ok = false; }
            if (pass.value.length < 4) {
                markInvalid(pass);
                alert("Password must be at least 4 characters.");
                ok = false;
            }
            if (!ok) { e.preventDefault(); smoothScrollToTop(); }
        });
        email.addEventListener("input", () => clearInvalid(email));
        pass.addEventListener("input", () => clearInvalid(pass));
    }

    const reviewForm = document.querySelector("form[action^='/user/add-review']");
    if (reviewForm) {
        const textarea = reviewForm.querySelector("textarea");
        reviewForm.addEventListener("submit", (e) => {
            if (textarea.value.trim().length < 5) {
                markInvalid(textarea);
                alert("Review must be at least 5 characters long.");
                e.preventDefault();
            }
        });
        textarea.addEventListener("input", () => clearInvalid(textarea));
    }

    const addBookForm = document.querySelector("form[action='/admin/add-book']");
    if (addBookForm) {
        const title = addBookForm.querySelector("input[name='title']");
        const author = addBookForm.querySelector("input[name='author']");
        addBookForm.addEventListener("submit", (e) => {
            let ok = true;
            if (!title.value.trim()) { markInvalid(title); ok = false; }
            if (!author.value.trim()) { markInvalid(author); ok = false; }
            if (!ok) { e.preventDefault(); smoothScrollToTop(); }
        });
        title.addEventListener("input", () => clearInvalid(title));
        author.addEventListener("input", () => clearInvalid(author));
    }
});

