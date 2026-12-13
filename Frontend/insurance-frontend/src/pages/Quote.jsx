
import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Quote() {
  const navigate = useNavigate();

  const [quote, setQuote] = useState(() => {
    return JSON.parse(localStorage.getItem("quote") || "null");
  });

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleCalculate = async () => {
    setError("");

    const customer = JSON.parse(
      localStorage.getItem("customer") || "null"
    );

    const vehicle = JSON.parse(
      localStorage.getItem("vehicle") || "null"
    );

    const driver = JSON.parse(
      localStorage.getItem("driver") || "null"
    );

    const vehicleValue = Number(
      localStorage.getItem("vehicleValue")
    );

    if (!customer?.id || !vehicle?.id || !driver?.id) {
      setError(
        "Customer, vehicle or driver details are missing. Please complete the previous steps."
      );
      return;
    }

    if (!vehicleValue || vehicleValue <= 0) {
      setError(
        "Vehicle value is missing. Please enter it in Vehicle Information."
      );
      return;
    }

    if (
      driver.experienceYears === null ||
      driver.experienceYears === undefined
    ) {
      setError("Driver experience details are missing.");
      return;
    }

    const quoteRequest = {
      customerId: customer.id,
      vehicleId: vehicle.id,
      driverId: driver.id,
      vehicleValue: vehicleValue,
      driverExperienceYears: Number(driver.experienceYears)
    };

    try {
      setLoading(true);

      const response = await fetch(
        "http://localhost:8091/api/v1/quotes",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(quoteRequest)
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
          result.message || result.error || "Quote calculation failed"
        );
      }

      if (
        result.basePremium === undefined ||
        result.finalPremium === undefined
      ) {
        throw new Error("Invalid quote response from Quote Service.");
      }

      setQuote(result);

      localStorage.setItem("quote", JSON.stringify(result));

    } catch (error) {
      setError(
        error.message || "Unable to connect to Quote Service"
      );
    } finally {
      setLoading(false);
    }
  };

  const gst = quote
    ? Number(quote.finalPremium) * 0.18
    : 0;

  const totalPremium = quote
    ? Number(quote.finalPremium) + gst
    : 0;

  const formatRupees = (amount) =>
    Number(amount).toLocaleString("en-IN", {
      style: "currency",
      currency: "INR",
      minimumFractionDigits: 2
    });

  return (
    <div className="insurance-page">
      <header className="page-header">
        <h1>DriveShield Insurance</h1>
        <p>Vehicle Insurance Application</p>
      </header>

      <form
        className="insurance-form"
        onSubmit={(event) => event.preventDefault()}
      >
        <section className="form-section">
          <h2>Step 5: Insurance Quote</h2>

          <h3>Premium Summary</h3>

          <div className="form-row">
            <label>Base Premium</label>
            <input
              type="text"
              value={
                quote
                  ? formatRupees(quote.basePremium)
                  : "To be calculated"
              }
              readOnly
            />
          </div>

          <div className="form-row">
            <label>Risk Adjustment</label>
            <input
              type="text"
              value={
                quote
                  ? formatRupees(quote.riskAdjustment)
                  : "To be calculated"
              }
              readOnly
            />
          </div>

          <div className="form-row">
            <label>GST (18%)</label>
            <input
              type="text"
              value={
                quote
                  ? formatRupees(gst)
                  : "To be calculated"
              }
              readOnly
            />
          </div>

          <div className="form-row">
            <label>Total Premium</label>
            <input
              type="text"
              value={
                quote
                  ? formatRupees(totalPremium)
                  : "Awaiting calculation"
              }
              readOnly
            />
          </div>

          {error && (
            <p style={{ color: "red" }}>{error}</p>
          )}

          <p>
            Your insurance premium is calculated based on
            vehicle value and driver experience.
          </p>

          <button
            type="button"
            onClick={handleCalculate}
            disabled={loading}
          >
            {loading ? "Calculating..." : "Calculate Premium"}
          </button>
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
            onClick={() => navigate("/insurance-history")}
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
            onClick={() => {
              if (quote) {
                navigate("/policy-confirmation");
              } else {
                setError("Please calculate your premium first.");
              }
            }}
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              border: "none",
              padding: "12px 25px",
              borderRadius: "6px",
              cursor: "pointer"
            }}
          >
            Next
          </button>
        </div>
      </form>
    </div>
  );
}

export default Quote;
