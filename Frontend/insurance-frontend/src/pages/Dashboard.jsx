
import { useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";

function Dashboard() {
  const navigate = useNavigate();

  const customer = JSON.parse(
    localStorage.getItem("customer") || "null"
  );

  const [myPolicies, setMyPolicies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [showCancelForm, setShowCancelForm] = useState(false);
  const [selectedPolicyId, setSelectedPolicyId] = useState(null);
  const [cancellationReason, setCancellationReason] = useState("");
  const [cancellationRemarks, setCancellationRemarks] = useState("");

  // Fetch all policies from Policy Service
  const fetchPolicies = async () => {
    if (!customer?.id) {
      setLoading(false);
      return;
    }

    try {
      setError("");

      const response = await fetch(
        `http://localhost:8092/api/v1/policies/customer/${customer.id}`
      );

      if (!response.ok) {
        throw new Error("Unable to fetch policies.");
      }

      const policyData = await response.json();

      const savedPolicies = JSON.parse(
        localStorage.getItem("policies") || "[]"
      );

      const updatedPolicies = policyData.map((policy) => {
        const savedPolicy = savedPolicies.find(
          (item) =>
            String(item.policyId) === String(policy.id)
        );

        return {
          ...savedPolicy,
          ...policy,
          policyId: policy.id,
          policyStatus: policy.status,
          customerName:
            savedPolicy?.customerName || customer.fullName
        };
      });

      setMyPolicies(updatedPolicies);

      localStorage.setItem(
        "policies",
        JSON.stringify(updatedPolicies)
      );

    } catch (err) {
      console.error("Policy Fetch Error:", err);
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchPolicies();
  }, []);

  // Open cancellation form
  const handleCancelPolicy = (policyId) => {
    setSelectedPolicyId(policyId);
    setCancellationReason("");
    setCancellationRemarks("");
    setShowCancelForm(true);
  };

  // Confirm cancellation and call backend
  const confirmCancellation = async () => {
    if (!cancellationReason) {
      alert("Please select a cancellation reason.");
      return;
    }

    try {
      const response = await fetch(
        `http://localhost:8092/api/v1/policies/${selectedPolicyId}/cancel`,
        {
          method: "PUT",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            cancellationReason,
            cancellationRemarks
          })
        }
      );

      const data = await response.json();

      if (!response.ok) {
        throw new Error(
          data.message || "Unable to cancel policy."
        );
      }

      alert("Policy cancelled successfully!");

      setShowCancelForm(false);
      setSelectedPolicyId(null);
      setCancellationReason("");
      setCancellationRemarks("");

      await fetchPolicies();

    } catch (err) {
      console.error("Policy Cancellation Error:", err);
      alert(err.message || "Policy cancellation failed.");
    }
  };

  // Get latest policy
  const latestPolicy =
    myPolicies.length > 0
      ? myPolicies[myPolicies.length - 1]
      : null;

  const activePolicies = myPolicies.filter(
    (policy) => policy.status === "ACTIVE"
  );

  return (
    <div className="dashboard">

      <header className="dashboard-header">
        <h1>DriveShield Insurance</h1>
        <p>Welcome to your Insurance Family!</p>
      </header>

      <main className="dashboard-content">

        <h2>Dear {customer?.fullName || "Customer"}, Welcome!</h2>
        <p>Manage your vehicle insurance in one place.</p>

        <div className="dashboard-cards">

          <div className="dashboard-card">
            <h3>My Policies</h3>
            <p>{myPolicies.length} policies found</p>
          </div>

          <div className="dashboard-card">
            <h3>Previous Premium</h3>
            <p>
              {latestPolicy
                ? `₹${Number(
                    latestPolicy.premiumAmount
                  ).toLocaleString("en-IN")}`
                : "No previous premium"}
            </p>
          </div>

          <div className="dashboard-card">
            <h3>Policy Status</h3>
            <p>
              {activePolicies.length > 0
                ? "ACTIVE"
                : latestPolicy
                ? "CANCELLED"
                : "No policies"}
            </p>
          </div>

        </div>

        {/* My Previous Policies */}
        <div className="create-policy">

          <h2>My Previous Policies</h2>

          {loading ? (
            <p>Loading policies...</p>
          ) : error ? (
            <p style={{ color: "red" }}>{error}</p>
          ) : myPolicies.length === 0 ? (
            <p>No previous policies found.</p>
          ) : (
            myPolicies.map((policy) => (
              <div
                key={policy.id}
                className="dashboard-card"
                style={{
                  marginTop: "15px",
                  padding: "20px"
                }}
              >
                <h3>
                  Policy Number: {policy.policyNumber}
                </h3>

                <p>
                  Customer Name: {policy.customerName}
                </p>

                <p>
                  Vehicle Model: {policy.vehicleModel || "Not available"}
                </p>

                <p>
                  Registration Number:{" "}
                  {policy.registrationNumber || "Not available"}
                </p>

                <p>
                  Premium Amount: ₹
                  {Number(
                    policy.premiumAmount
                  ).toLocaleString("en-IN")}
                </p>

                <p>
                  Start Date: {policy.startDate}
                </p>

                <p>
                  End Date: {policy.endDate}
                </p>

                <p>
                  Policy Status:{" "}
                  <strong
                    style={{
                      color:
                        policy.status === "ACTIVE"
                          ? "green"
                          : "red"
                    }}
                  >
                    {policy.status}
                  </strong>
                </p>

                <p>
                  Created On:{" "}
                  {policy.createdAt
                    ? new Date(
                        policy.createdAt
                      ).toLocaleDateString("en-IN")
                    : "Not available"}
                </p>

                {/* Cancellation Details */}
                {policy.status === "CANCELLED" && (
                  <div
                    style={{
                      marginTop: "15px",
                      padding: "15px",
                      backgroundColor: "#fff1f2",
                      borderRadius: "8px"
                    }}
                  >
                    <h3>Cancellation Details</h3>

                    <p>
                      Cancellation Reason:{" "}
                      {policy.cancellationReason || "Not available"}
                    </p>

                    <p>
                      Cancellation Date:{" "}
                      {policy.cancellationDate
                        ? new Date(
                            policy.cancellationDate + "T00:00:00"
                          ).toLocaleDateString("en-IN")
                        : "Not available"}
                    </p>

                    <p>
                      Cancellation Remarks:{" "}
                      {policy.cancellationRemarks || "No remarks"}
                    </p>
                  </div>
                )}

                {/* Cancel Policy Button */}
                {policy.status === "ACTIVE" && (
                  <button
                    type="button"
                    onClick={() =>
  navigate("/cancel-policy", {
    state: { policyId: policy.id }
  })
}
                    style={{
                      backgroundColor: "#dc2626",
                      color: "white",
                      border: "none",
                      padding: "10px 20px",
                      borderRadius: "6px",
                      cursor: "pointer",
                      marginTop: "10px"
                    }}
                  >
                    Cancel Policy
                  </button>
                )}

              </div>
            ))
          )}

        </div>

        {/* Cancellation Form */}
        {showCancelForm && (
          <div
            className="create-policy"
            style={{
              marginTop: "20px",
              padding: "25px",
              border: "1px solid #ddd",
              borderRadius: "10px"
            }}
          >
            <h2>Cancel Insurance Policy</h2>

            <p>
              Please provide the reason for cancelling your policy.
            </p>

            <label>Cancellation Reason *</label>

            <select
              value={cancellationReason}
              onChange={(e) =>
                setCancellationReason(e.target.value)
              }
              required
              style={{
                display: "block",
                width: "100%",
                padding: "12px",
                marginTop: "8px",
                marginBottom: "20px",
                borderRadius: "6px",
                border: "1px solid #ccc"
              }}
            >
              <option value="">Select cancellation reason</option>
              <option value="Sold my vehicle">Sold my vehicle</option>
              <option value="Switching insurance">Switching insurance provider</option>
              <option value="No longer required">No longer required</option>
              <option value="Vehicle no longer in use">Vehicle no longer in use</option>
              <option value="Other">Other</option>
            </select>

            <label>Additional Remarks (Optional)</label>

            <textarea
              value={cancellationRemarks}
              onChange={(e) =>
                setCancellationRemarks(e.target.value)
              }
              placeholder="Enter additional details..."
              rows="4"
              style={{
                display: "block",
                width: "100%",
                padding: "12px",
                marginTop: "8px",
                marginBottom: "20px",
                borderRadius: "6px",
                border: "1px solid #ccc",
                boxSizing: "border-box"
              }}
            />

            <button
              type="button"
              onClick={confirmCancellation}
              style={{
                backgroundColor: "#dc2626",
                color: "white",
                border: "none",
                padding: "12px 20px",
                borderRadius: "6px",
                cursor: "pointer",
                marginRight: "10px"
              }}
            >
              Confirm Cancellation
            </button>

            <button
              type="button"
              onClick={() => setShowCancelForm(false)}
              style={{
                backgroundColor: "#64748b",
                color: "white",
                border: "none",
                padding: "12px 20px",
                borderRadius: "6px",
                cursor: "pointer"
              }}
            >
              Close
            </button>

          </div>
        )}

        <div className="create-policy">
          <h2>Need Vehicle Insurance?</h2>
          <p>
            Protect your vehicle with DriveShield Insurance.
          </p>

          <button
            onClick={() => navigate("/new-insurance")}
          >
            Create Insurance Policy
          </button>
        </div>

      </main>
    </div>
  );
}

export default Dashboard;
