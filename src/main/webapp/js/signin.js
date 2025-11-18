window.onload = () => {
    const container = document.querySelector('.container');
    const title = document.querySelector('.welcome-title');
    const text = document.querySelector('.welcome-text');

    document.querySelector('.SignUpLink').onclick = () => {
        container.classList.add('active');
        title.textContent = "Hello Friend!";
        text.textContent = "Create your account";
    };

    document.querySelector('.LoginLink').onclick = () => {
        container.classList.remove('active');
        title.textContent = "Welcome Back!";
        text.textContent = "Login to continue";
    };
};