
import { useNavigate } from "react-router-dom";

function PaymentSuccess() {
  const navigate = useNavigate();

  const payment = JSON.parse(localStorage.getItem("payment") || "null");

  return (
    <div className="insurance-page">
      <header className="page-header">
        <h1>DriveShield Insurance</h1>
        <p>Vehicle Insurance Application</p>
      </header>

      <div className="insurance-form">
        <section className="form-section">
          <h2>Payment Successful!</h2>

          <h3>Thank you for choosing DriveShield Insurance.</h3>

          <p>Payment ID: {payment?.paymentId || "Not available"}</p>
          <p>Payment Method: {payment?.paymentMethod || "Not available"}</p>
          <p>Amount Paid: ₹{Number(payment?.amount || 0).toLocaleString("en-IN")}</p>
          <p>Payment Status: {payment?.paymentStatus || "Not available"}</p>

          <button
            type="button"
            onClick={() => navigate("/dashboard")}
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              border: "none",
              padding: "12px 25px",
              borderRadius: "6px",
              cursor: "pointer"
            }}
          >
            Go to Dashboard
          </button>
        </section>
      </div>
    </div>
  );
}

export default PaymentSuccess;
