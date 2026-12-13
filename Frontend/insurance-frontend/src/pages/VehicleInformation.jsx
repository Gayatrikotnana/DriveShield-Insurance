
import { useState } from "react";
import { useNavigate } from "react-router-dom";

function VehicleInformation() {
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
      setError("Customer login details not found. Please login again.");
      return;
    }

    const formData = new FormData(event.target);

    const vehicleValue = Number(formData.get("vehicleValue"));

    if (!vehicleValue || vehicleValue <= 0) {
      setError("Please enter a valid vehicle value.");
      return;
    }

    // Save vehicle value before API call
    localStorage.setItem("vehicleValue", vehicleValue.toString());

    console.log("Form value:", formData.get("vehicleValue"));
    console.log("Saved value:", localStorage.getItem("vehicleValue"));

    const vehicleData = {
      customerId: customer.id,
      vehicleType: formData.get("vehicleType"),
      registrationNumber: formData.get("registrationNumber"),
      vin: formData.get("vin"),
      model: formData.get("model"),
      manufacturingYear: Number(formData.get("manufacturingYear"))
    };

    try {
      setLoading(true);

      const response = await fetch(
        "http://localhost:8088/api/v1/vehicles",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(vehicleData)
        }
      );

      const responseText = await response.text();

      let result = {};

      try {
        result = JSON.parse(responseText);
      } catch {
        result = { message: responseText };
      }

      if (!response.ok) {
        throw new Error(
          result.message || result.error || "Vehicle registration failed"
        );
      }

      localStorage.setItem("vehicle", JSON.stringify(result));

      alert("Vehicle registered successfully!");

      navigate("/driver-information");

    } catch (error) {
      setError(error.message || "Unable to connect to Vehicle Service");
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
          <h2>Step 2: Vehicle Information</h2>

          <div className="form-row">
            <label>Vehicle Type</label>
            <select name="vehicleType" required>
              <option value="">Select Vehicle Type</option>
              <option value="CAR">Car</option>
              <option value="BIKE">Bike</option>
            </select>
          </div>

          <div className="form-row">
            <label>Registration Number</label>
            <input
              type="text"
              name="registrationNumber"
              placeholder="Enter registration number"
              required
            />
          </div>

          <div className="form-row">
            <label>VIN</label>
            <input
              type="text"
              name="vin"
              placeholder="Enter VIN"
              required
            />
          </div>

          <div className="form-row">
            <label>Vehicle Model</label>
            <input
              type="text"
              name="model"
              placeholder="Enter vehicle model"
              required
            />
          </div>

          <div className="form-row">
            <label>Manufacturing Year</label>
            <input
              type="number"
              name="manufacturingYear"
              placeholder="Enter manufacturing year"
              required
            />
          </div>

          <div className="form-row">
            <label>Vehicle Value (₹)</label>
            <input
              type="number"
              name="vehicleValue"
              placeholder="Enter vehicle value"
              min="1"
              step="0.01"
              required
            />
          </div>
        </section>

        {error && (
          <p style={{ color: "red" }}>{error}</p>
        )}

        <div
          style={{
            display: "flex",
            justifyContent: "space-between",
            alignItems: "center",
            width: "100%",
            marginTop: "30px",
            padding: "15px 0"
          }}
        >
          <button
            type="button"
            onClick={() => navigate("/new-insurance")}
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

export default VehicleInformation;
