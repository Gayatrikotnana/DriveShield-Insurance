
import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import Login from "./pages/Login.jsx";
import Register from "./pages/Register.jsx";
import NewInsurance from "./pages/NewInsurance.jsx";
import Dashboard from "./pages/Dashboard.jsx";
import VehicleInformation from "./pages/VehicleInformation.jsx";
import DriverInformation from "./pages/DriverInformation.jsx";
import InsuranceHistory from "./pages/InsuranceHistory.jsx";
import PolicyConfirmation from "./pages/PolicyConfirmation.jsx";
import Quote from "./pages/Quote.jsx";
import Payment from "./pages/Payment.jsx";
import PaymentSuccess from "./pages/PaymentSuccess.jsx";
import CancelPolicy from "./pages/CancelPolicy";
import "./App.css";
function App() {
  return (
    <BrowserRouter>
  <Routes>
  <Route path="/" element={<Login />} />
  <Route path="/register" element={<Register />} />
  <Route path="/new-insurance" element={<NewInsurance />} />
  <Route path="/dashboard" element={<Dashboard />} />
  <Route path="/vehicle-information" element={<VehicleInformation />} />
  <Route path="/driver-information" element={<DriverInformation />} />
  <Route path="/insurance-history" element={<InsuranceHistory />} />
  <Route path="/quote" element={<Quote />} />
  <Route path="/policy-confirmation" element={<PolicyConfirmation />} />
  <Route path="/payment" element={<Payment />} />
  <Route path="/payment-success" element={<PaymentSuccess />} />
  <Route path="/cancel-policy" element={<CancelPolicy />} />
  {/* Keep wildcard route last */}
  <Route path="*" element={<Navigate to="/" />} />
</Routes>
    </BrowserRouter>
  );
}

export default App;
