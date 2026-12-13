
import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";

function Register() {
  const navigate = useNavigate();

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleRegister = async (e) => {
    e.preventDefault();

    setLoading(true);
    setError("");

    const formData = new FormData(e.target);

    const password = formData.get("password");
    const confirmPassword = formData.get("confirmPassword");

    if (password !== confirmPassword) {
      setError("Passwords do not match");
      setLoading(false);
      return;
    }

    if (password.length < 8) {
      setError("Password must contain at least 8 characters");
      setLoading(false);
      return;
    }

    const customerData = {
      fullName: formData.get("fullName"),
      email: formData.get("email"),
      phoneNumber: formData.get("phoneNumber"),
      dateOfBirth: formData.get("dateOfBirth"),
      address: formData.get("address"),
      city: formData.get("city"),
      state: formData.get("state"),
      pincode: formData.get("pincode"),
      password: password,
    };

    try {
      const response = await fetch(
        "http://localhost:8090/api/v1/customers",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify(customerData),
        }
      );

      const result = await response.json().catch(() => ({}));

      if (!response.ok) {
        throw new Error(
          result.message ||
          result.error ||
          "Registration failed. Please check your details."
        );
      }

      alert("Registration successful! Please login.");

      navigate("/", {
        state: { registrationSuccess: true },
      });

    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-card">

        <h1>DriveShield Insurance</h1>
        <h2>Welcome to the Insurance Family!</h2>
        <p>Secure your life and protect your journey with us.</p>
        <p>Create your customer account.</p>

        {error && (
          <p style={{ color: "red" }}>{error}</p>
        )}

        <form onSubmit={handleRegister}>

          <input
            type="text"
            name="fullName"
            placeholder="Full Name"
            required
          />

          <input
            type="email"
            name="email"
            placeholder="Email Address"
            required
          />

          <input
            type="tel"
            name="phoneNumber"
            placeholder="10-digit Phone Number"
            pattern="[0-9]{10}"
            maxLength="10"
            required
          />

          <label>Date of Birth</label>
          <input
            type="date"
            name="dateOfBirth"
            max={new Date().toISOString().split("T")[0]}
            required
          />

          <input
            type="text"
            name="address"
            placeholder="Address"
            required
          />

          <input
            type="text"
            name="city"
            placeholder="City"
            required
          />

          <input
            type="text"
            name="state"
            placeholder="State"
            required
          />

          <input
            type="text"
            name="pincode"
            placeholder="6-digit Pincode"
            pattern="[0-9]{6}"
            maxLength="6"
            required
          />

          <input
            type="password"
            name="password"
            placeholder="Create Password (minimum 8 characters)"
            minLength="8"
            required
          />

          <input
            type="password"
            name="confirmPassword"
            placeholder="Confirm Password"
            minLength="8"
            required
          />

          <button type="submit" disabled={loading}>
            {loading ? "Registering..." : "Register"}
          </button>

        </form>

        <p>
          Already registered? <Link to="/">Login here</Link>
        </p>

      </div>
    </div>
  );
}

export default Register;
