
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
function NewInsurance() {
  const [customer, setCustomer] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const navigate = useNavigate();
  useEffect(() => {
    const fetchCustomer = async () => {
      try {
        const loggedInCustomer = JSON.parse(
          localStorage.getItem("customer") || "null"
        );

        if (!loggedInCustomer?.id) {
          throw new Error("Please login again to continue.");
        }

        const response = await fetch(
          `http://localhost:8090/api/v1/customers/${loggedInCustomer.id}`
        );

        if (!response.ok) {
          throw new Error("Unable to fetch customer information.");
        }

        const data = await response.json();
        setCustomer(data);

      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchCustomer();
  }, []);

  if (loading) {
    return <div className="insurance-page">Loading customer information...</div>;
  }

  if (error) {
    return <div className="insurance-page">{error}</div>;
  }

  return (
    <div className="insurance-page">

      <header className="page-header">
        <h1>DriveShield Insurance</h1>
        <p>Vehicle Insurance Application</p>
      </header>

      <form className="insurance-form">

        <section className="form-section">
          <h2>Step 1: Customer Information</h2>
          <p>Your registered customer details are displayed below.</p>

          <div className="form-row">
            <label>Customer ID</label>
            <input type="text" value={customer.id} readOnly />
          </div>

          <div className="form-row">
            <label>Full Name</label>
            <input type="text" value={customer.fullName || ""} readOnly />
          </div>

          <div className="form-row">
            <label>Email Address</label>
            <input type="email" value={customer.email || ""} readOnly />
          </div>

          <div className="form-row">
            <label>Phone Number</label>
            <input type="tel" value={customer.phoneNumber || ""} readOnly />
          </div>

          <div className="form-row">
            <label>Date of Birth</label>
            <input type="date" value={customer.dateOfBirth || ""} readOnly />
          </div>

          <div className="form-row">
            <label>Address</label>
            <textarea value={customer.address || ""} readOnly />
          </div>

          <div className="form-row">
            <label>City</label>
            <input type="text" value={customer.city || ""} readOnly />
          </div>

          <div className="form-row">
            <label>State</label>
            <input type="text" value={customer.state || ""} readOnly />
          </div>

          <div className="form-row">
            <label>Pincode</label>
            <input type="text" value={customer.pincode || ""} readOnly />
          </div>

          <div className="form-row">
            <label>Customer Status</label>
            <input type="text" value={customer.status || ""} readOnly />
          </div>

        </section>

        <p className="form-note">
          Please verify your registered customer information.
        </p>
        <div className="form-actions">
  <button
    type="button"
    onClick={() => navigate("/vehicle-information")}
  >
    Next
  </button>
</div>

      </form>
    </div>
  );
}

export default NewInsurance;
