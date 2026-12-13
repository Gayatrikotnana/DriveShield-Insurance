
import { useNavigate } from "react-router-dom";
import { useState } from "react";

function InsuranceHistory() {
  const navigate = useNavigate();

  const [previouslyInsured, setPreviouslyInsured] = useState("");

  return (
    <div className="insurance-page">
      <header className="page-header">
        <h1>DriveShield Insurance</h1>
        <p>Vehicle Insurance Application</p>
      </header>

      <form className="insurance-form">
        <section className="form-section">
          <h2>Step 4: Insurance History</h2>

          <div className="form-row">
            <label>Previously Insured?</label>
            <select
              required
              value={previouslyInsured}
              onChange={(e) => setPreviouslyInsured(e.target.value)}
            >
              <option value="">Select</option>
              <option value="YES">Yes</option>
              <option value="NO">No</option>
            </select>
          </div>

          {previouslyInsured === "YES" && (
            <>
              <div className="form-row">
                <label>Previous Insurance Company</label>
                <input
                  type="text"
                  placeholder="Enter insurance company"
                />
              </div>

              <div className="form-row">
                <label>Previous Policy Number</label>
                <input
                  type="text"
                  placeholder="Enter previous policy number"
                />
              </div>

              <div className="form-row">
                <label>Previous Policy Expiry Date</label>
                <input type="date" />
              </div>
            </>
          )}

          <div className="form-row">
            <label>Any Previous Claims?</label>
            <select required>
              <option value="">Select</option>
              <option value="YES">Yes</option>
              <option value="NO">No</option>
            </select>
          </div>
        </section>

        <div
          style={{
            display: "flex",
            justifyContent: "space-between",
            marginTop: "30px",
            width: "100%"
          }}
        >
          <button
            type="button"
            onClick={() => navigate("/driver-information")}
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              border: "none",
              padding: "12px 25px",
              borderRadius: "6px",
              cursor: "pointer",
              minWidth: "120px"
            }}
          >
            Previous
          </button>

          <button
            type="button"
            onClick={() => navigate("/quote")}
            style={{
              backgroundColor: "#2563eb",
              color: "white",
              border: "none",
              padding: "12px 25px",
              borderRadius: "6px",
              cursor: "pointer",
              minWidth: "120px"
            }}
          >
            Next
          </button>
        </div>
      </form>
    </div>
  );
}

export default InsuranceHistory;
