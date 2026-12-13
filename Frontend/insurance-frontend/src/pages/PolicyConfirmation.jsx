
import { useNavigate } from "react-router-dom";

function PolicyConfirmation() {
  const navigate = useNavigate();

  const customer = JSON.parse(localStorage.getItem("customer") || "null");
  const vehicle = JSON.parse(localStorage.getItem("vehicle") || "null");
  const driver = JSON.parse(localStorage.getItem("driver") || "null");
  const quote = JSON.parse(localStorage.getItem("quote") || "null");

  const vehicleValue = localStorage.getItem("vehicleValue");

  const getValue = (value) => value ?? "Not available";

  const formatAmount = (value) => {
    if (value === null || value === undefined) {
      return "Not available";
    }

    return `₹${Number(value).toLocaleString("en-IN")}`;
  };

  const gst = quote?.finalPremium != null
    ? Number(quote.finalPremium) * 0.18
    : null;

  const handleSubmit = (event) => {
    event.preventDefault();
    navigate("/payment");
  };

  return (
    <div className="insurance-page">
      <header className="page-header">
        <h1>DriveShield Insurance</h1>
        <p>Vehicle Insurance Application</p>
      </header>

      <form className="insurance-form" onSubmit={handleSubmit}>
        <section className="form-section">
          <h2>Step 6: Policy Confirmation</h2>

          <h3>Review Your Application</h3>
          <p>Please verify all your details before confirming.</p>

          <div className="form-row">
            <label>Step 1: Customer Information</label>
            <p>Full Name: {getValue(customer?.fullName)}</p>
            <p>Email: {getValue(customer?.email)}</p>
            <p>Phone Number: {getValue(customer?.phoneNumber)}</p>
            <p>Date of Birth: {getValue(customer?.dateOfBirth)}</p>
            <p>Address: {getValue(customer?.address)}</p>
            <p>City: {getValue(customer?.city)}</p>
            <p>State: {getValue(customer?.state)}</p>
            <p>Pincode: {getValue(customer?.pincode)}</p>
          </div>

          <div className="form-row">
            <label>Step 2: Vehicle Information</label>
            <p>Vehicle Type: {getValue(vehicle?.vehicleType)}</p>
            <p>Registration Number: {getValue(vehicle?.registrationNumber)}</p>
            <p>VIN: {getValue(vehicle?.vin)}</p>
            <p>Model: {getValue(vehicle?.model)}</p>
            <p>Manufacturing Year: {getValue(vehicle?.manufacturingYear)}</p>
            <p>Vehicle Value: {formatAmount(vehicleValue)}</p>
          </div>

          <div className="form-row">
            <label>Step 3: Driver Information</label>
            <p>Driver Name: {getValue(driver?.fullName)}</p>
            <p>Date of Birth: {getValue(driver?.dateOfBirth)}</p>
            <p>Licence Number: {getValue(driver?.licenseNumber)}</p>
            <p>Licence Type: {getValue(driver?.licenseType)}</p>
            <p>Licence Expiry Date: {getValue(driver?.licenseExpiryDate)}</p>
            <p>Driving Experience: {getValue(driver?.experienceYears)} Years</p>
          </div>

          <div className="form-row">
            <label>Step 4: Insurance History</label>
            <p>Insurance history details will appear here once saved.</p>
          </div>

          <div className="form-row">
            <label>Step 5: Premium Details</label>
            <p>Base Premium: {formatAmount(quote?.basePremium)}</p>
            <p>Risk Adjustment: {formatAmount(quote?.riskAdjustment)}</p>
            <p>GST (18%): {formatAmount(gst)}</p>
            <p>
              <strong>
                Total Premium: {formatAmount(
                  quote?.finalPremium != null && gst != null
                    ? Number(quote.finalPremium) + gst
                    : null
                )}
              </strong>
            </p>
          </div>

          <div className="form-row">
            <label>
              <input type="checkbox" required />
              I confirm that all the information provided above is correct.
            </label>
          </div>
        </section>

        <div
          style={{
            display: "flex",
            justifyContent: "space-between",
            marginTop: "30px"
          }}
        >
          <button
            type="button"
            onClick={() => navigate("/quote")}
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              border: "none",
              padding: "12px 25px",
              borderRadius: "6px",
              cursor: "pointer"
            }}
          >
            Previous
          </button>

          <button
            type="submit"
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              border: "none",
              padding: "12px 25px",
              borderRadius: "6px",
              cursor: "pointer"
            }}
          >
            Confirm Policy
          </button>
        </div>
      </form>
    </div>
  );
}

export default PolicyConfirmation;
