document.addEventListener("DOMContentLoaded", () => {
  const loginForm = document.getElementById("loginForm");
  const registerForm = document.getElementById("registerForm");
  const message = document.getElementById("message");
  if (loginForm) loginForm.addEventListener("submit", async e => {
    e.preventDefault(); message.textContent = "Please wait...";
    try {
      const result = await apiRequest("/auth/login", {method:"POST", body:JSON.stringify({
        email:document.getElementById("email").value.trim(),
        password:document.getElementById("password").value
      })});
      localStorage.setItem("bookstallUser", JSON.stringify(result));
      window.location.href = "index.html";
    } catch(err) { message.textContent = err.message; }
  });
  if (registerForm) registerForm.addEventListener("submit", async e => {
    e.preventDefault(); message.textContent = "Creating account...";
    try {
      const result = await apiRequest("/auth/register", {method:"POST", body:JSON.stringify({
        name:document.getElementById("name").value.trim(),
        email:document.getElementById("email").value.trim(),
        password:document.getElementById("password").value
      })});
      localStorage.setItem("bookstallUser", JSON.stringify(result));
      window.location.href = "index.html";
    } catch(err) { message.textContent = err.message; }
  });
});
