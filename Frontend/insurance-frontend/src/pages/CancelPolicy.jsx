
import { useNavigate, useLocation } from "react-router-dom";
import { useState } from "react";

function CancelPolicy() {
  const navigate = useNavigate();
  const location = useLocation();

  const policyId = location.state?.policyId;

  const [cancellationReason, setCancellationReason] = useState("");
  const [cancellationRemarks, setCancellationRemarks] = useState("");

  const confirmCancellation = async () => {
    if (!cancellationReason) {
      alert("Please select a cancellation reason.");
      return;
    }

    if (!policyId) {
      alert("Policy ID not found.");
      return;
    }

    try {
      const response = await fetch(
        `http://localhost:8092/api/v1/policies/${policyId}/cancel`,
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
        throw new Error(data.message || "Unable to cancel policy.");
      }

      alert("Policy cancelled successfully!");
      navigate("/dashboard");

    } catch (err) {
      alert(err.message);
    }
  };

  return (
    <div className="cancel-policy-page">

      <header className="cancel-policy-header">
        <h1>DriveShield Insurance</h1>
        <p>Policy Cancellation</p>
      </header>

      <div className="cancel-policy-container">

        <h2>Cancel Your Policy</h2>

        <p className="cancel-policy-description">
          Please provide your cancellation details.
        </p>

        <label>Cancellation Reason *</label>

        <select
          value={cancellationReason}
          onChange={(e) => setCancellationReason(e.target.value)}
          required
        >
          <option value="">Select a reason</option>
          <option value="Sold my vehicle">Sold my vehicle</option>
          <option value="Switching insurance">Switching insurance provider</option>
          <option value="No longer required">No longer required</option>
          <option value="Vehicle no longer in use">
            Vehicle no longer in use
          </option>
          <option value="Other">Other</option>
        </select>

        <label>Additional Remarks (Optional)</label>

        <textarea
          value={cancellationRemarks}
          onChange={(e) => setCancellationRemarks(e.target.value)}
          placeholder="Enter additional details..."
          rows="4"
        />

        <div className="cancel-policy-actions">

          <button
            type="button"
            className="cancel-confirm-btn"
            onClick={confirmCancellation}
          >
            Confirm Cancellation
          </button>

          <button
            type="button"
            className="cancel-back-btn"
            onClick={() => navigate("/dashboard")}
          >
            Back to Dashboard
          </button>

        </div>

      </div>
    </div>
  );
}

export default CancelPolicy;
