
import { useNavigate } from "react-router-dom";
import { useState } from "react";

function Payment() {
  const navigate = useNavigate();

  const [paymentMethod, setPaymentMethod] = useState("UPI");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const quote = JSON.parse(localStorage.getItem("quote") || "null");
  const customer = JSON.parse(localStorage.getItem("customer") || "null");
  const vehicle = JSON.parse(localStorage.getItem("vehicle") || "null");

  // Backend policy premium is the actual payment amount
  const totalAmount = quote?.finalPremium
    ? Number(quote.finalPremium)
    : 0;

  const handlePayment = async () => {
    if (loading) return;

    if (
      !quote ||
      quote.id == null ||
      quote.finalPremium == null ||
      !customer ||
      customer.id == null ||
      !vehicle
    ) {
      setError("Required application details are missing. Please check your application.");
      return;
    }

    setLoading(true);
    setError("");

    try {
      let policy = JSON.parse(
        localStorage.getItem("pendingPolicy") || "null"
      );

      // Reuse pending policy if payment previously failed
      if (
        !policy ||
        String(policy.quoteId) !== String(quote.id) ||
        String(policy.customerId) !== String(customer.id)
      ) {
        const policyResponse = await fetch(
          "http://localhost:8092/api/v1/policies",
          {
            method: "POST",
            headers: {
              "Content-Type": "application/json"
            },
            body: JSON.stringify({
              quoteId: quote.id,
              customerId: customer.id,
              startDate: new Date().toLocaleDateString("en-CA")
            })
          }
        );

        const policyData = await policyResponse.json();

        if (!policyResponse.ok) {
          throw new Error(
            policyData.message || "Unable to create policy."
          );
        }

        policy = policyData;

        localStorage.setItem(
          "pendingPolicy",
          JSON.stringify(policy)
        );
      }

      // Make payment using the generated policy ID
      const paymentResponse = await fetch(
        "http://localhost:8093/api/v1/payments",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            policyId: policy.id,
            customerId: customer.id,
            paymentMethod: paymentMethod
          })
        }
      );

      const paymentData = await paymentResponse.json();

      if (!paymentResponse.ok) {
        throw new Error(
          paymentData.message || "Payment failed. Please try again."
        );
      }

      if (paymentData.paymentStatus !== "SUCCESS") {
        throw new Error("Payment was not successful.");
      }

      // Save payment response for Payment Success page
      const payment = {
        paymentId: paymentData.transactionId || paymentData.id,
        id: paymentData.id,
        transactionId: paymentData.transactionId,
        amount: paymentData.amount,
        paymentMethod: paymentData.paymentMethod,
        paymentStatus: paymentData.paymentStatus,
        paymentDate: paymentData.paymentDate
      };

      localStorage.setItem(
        "payment",
        JSON.stringify(payment)
      );

      // Save policy history for existing Dashboard
      const savedPolicy = {
        policyId: policy.id,
        policyNumber: policy.policyNumber,
        customerId: policy.customerId,
        customerName: customer.fullName,
        vehicleModel: vehicle.model,
        registrationNumber: vehicle.registrationNumber,
        vehicleId: vehicle.id,
        quoteId: policy.quoteId,
        premiumAmount: paymentData.amount,
        paymentId: payment.paymentId,
        paymentStatus: paymentData.paymentStatus,
        policyStatus: policy.status,
        createdAt: policy.createdAt
      };

      const policies = JSON.parse(
        localStorage.getItem("policies") || "[]"
      );

      const alreadySaved = policies.some(
        (item) => String(item.policyId) === String(policy.id)
      );

      if (!alreadySaved) {
        policies.push(savedPolicy);
      }

      localStorage.setItem(
        "policies",
        JSON.stringify(policies)
      );

      localStorage.removeItem("pendingPolicy");

      navigate("/payment-success");

    } catch (err) {
      console.error("Payment Error:", err);
      setError(err.message || "Something went wrong. Please try again.");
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

      <div className="insurance-form">
        <section className="form-section">
          <h2>Step 7: Payment</h2>

          <h3>Premium Payment</h3>

          <div className="form-row">
            <label>Total Premium Amount</label>
            <h2>₹{totalAmount.toLocaleString("en-IN")}</h2>
          </div>

          <div className="form-row">
            <label>Select Payment Method</label>

            <select
              value={paymentMethod}
              onChange={(e) => setPaymentMethod(e.target.value)}
              disabled={loading}
            >
              <option value="UPI">UPI</option>
              <option value="CARD">Debit / Credit Card</option>
              <option value="NET_BANKING">Net Banking</option>
            </select>
          </div>

          <p>
            This is a demo payment. No actual money will be charged.
          </p>

          {error && (
            <p style={{ color: "red" }}>
              {error}
            </p>
          )}

          <div
            style={{
              display: "flex",
              justifyContent: "space-between",
              marginTop: "30px"
            }}
          >
            <button
              type="button"
              onClick={() => navigate("/policy-confirmation")}
              disabled={loading}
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
              type="button"
              onClick={handlePayment}
              disabled={loading}
              style={{
                backgroundColor: "#2563eb",
                color: "white",
                border: "none",
                padding: "12px 25px",
                borderRadius: "6px",
                cursor: loading ? "not-allowed" : "pointer"
              }}
            >
              {loading ? "Processing..." : "Pay Now"}
            </button>
          </div>
        </section>
      </div>
    </div>
  );
}

export default Payment;
