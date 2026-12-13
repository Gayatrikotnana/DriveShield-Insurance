
import { useState } from "react";
import { useNavigate } from "react-router-dom";

function DriverInformation() {
  const navigate = useNavigate();

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleSubmit = async (event) => {
    event.preventDefault();
    setError("");

    const customer = JSON.parse(
      localStorage.getItem("customer") || "null"
    );

    if (!customer?.id) {
      setError("Customer details not found. Please login again.");
      return;
    }

    const formData = new FormData(event.target);

    const driverData = {
      customerId: customer.id,
      fullName: formData.get("fullName"),
      dateOfBirth: formData.get("dateOfBirth"),
      licenseNumber: formData.get("licenseNumber"),
      licenseType: formData.get("licenseType"),
      licenseExpiryDate: formData.get("licenseExpiryDate"),
      experienceYears: Number(formData.get("experienceYears"))
    };

    try {
      setLoading(true);

      const response = await fetch(
        "http://localhost:8089/api/v1/drivers",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(driverData)
        }
      );

      const responseText = await response.text();

      let result = {};

      try {
        result = responseText ? JSON.parse(responseText) : {};
      } catch {
        result = { message: responseText };
      }

      if (!response.ok) {
        throw new Error(
          result.message || result.error || "Driver registration failed"
        );
      }

      localStorage.setItem("driver", JSON.stringify(result));

      alert("Driver registered successfully!");

      navigate("/insurance-history");

    } catch (error) {
      setError(error.message || "Unable to connect to Driver Service");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="insurance-page">
      <header className="page-header">
        <h1>DriveShield Insurance</h1>
        <p>Vehicle Insurance Application</p>
      </header>

      <form className="insurance-form" onSubmit={handleSubmit}>
        <section className="form-section">
          <h2>Step 3: Driver Information</h2>

          <div className="form-row">
            <label>Driver Full Name</label>
            <input type="text" name="fullName" placeholder="Enter driver name" required />
          </div>

          <div className="form-row">
            <label>Date of Birth</label>
            <input type="date" name="dateOfBirth" required />
          </div>

          <div className="form-row">
            <label>Driving License Number</label>
            <input type="text" name="licenseNumber" placeholder="Enter license number" required />
          </div>

          <div className="form-row">
            <label>License Type</label>
            <select name="licenseType" required>
              <option value="">Select License Type</option>
              <option value="LMV">LMV</option>
              <option value="MCWG">MCWG</option>
              <option value="HMV">HMV</option>
            </select>
          </div>

          <div className="form-row">
            <label>License Expiry Date</label>
            <input type="date" name="licenseExpiryDate" required />
          </div>

          <div className="form-row">
            <label>Driving Experience (Years)</label>
            <input type="number" name="experienceYears" min="0" placeholder="Enter experience" required />
          </div>
        </section>

        {error && <p style={{ color: "red" }}>{error}</p>}

        <div
          style={{
            display: "flex",
            justifyContent: "space-between",
            marginTop: "30px"
          }}
        >
          <button
            type="button"
            onClick={() => navigate("/vehicle-information")}
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              padding: "12px 25px",
              border: "none",
              borderRadius: "6px",
              cursor: "pointer",
              minWidth: "120px"
            }}
          >
            Previous
          </button>

          <button
            type="submit"
            disabled={loading}
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              padding: "12px 25px",
              border: "none",
              borderRadius: "6px",
              cursor: "pointer",
              minWidth: "120px"
            }}
          >
            {loading ? "Saving..." : "Next"}
          </button>
        </div>
      </form>
    </div>
  );
}

export default DriverInformation;
