
import { Link, useNavigate } from "react-router-dom";

function Login() {
  const navigate = useNavigate();

  const handleLogin = async (event) => {
    event.preventDefault();

    const formData = new FormData(event.target);

    const loginData = {
      email: formData.get("email"),
      password: formData.get("password")
    };

    try {
      const response = await fetch(
        "http://localhost:8090/api/v1/customers/login",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(loginData)
        }
      );

      const result = await response.json();

      if (!response.ok) {
        throw new Error(
          result.message || result.error || "Invalid email or password"
        );
      }

      // Save customer details for the dashboard
      localStorage.setItem("customer", JSON.stringify(result));

      alert("Login successful!");

      navigate("/dashboard");

    } catch (error) {
      alert(error.message || "Unable to connect to server");
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-card">
        <h1>DriveShield Insurance</h1>
        <h2>Welcome to the Insurance Family!</h2>
        <p>Secure your life and protect your journey with us.</p>

        <form onSubmit={handleLogin}>
          <input
            type="email"
            name="email"
            placeholder="Email Address"
            required
          />

          <input
            type="password"
            name="password"
            placeholder="Password"
            required
          />

          <button type="submit">Login</button>
        </form>

        <p>
          New customer? <Link to="/register">Register here</Link>
        </p>
      </div>
    </div>
  );
}

export default Login;
