import './Login.css';
import {useContext, useState} from "react";
import toast from "react-hot-toast";
import {login} from "../../Service/AuthService.js";
import {useNavigate} from "react-router-dom";
import {AppContext} from "../../context/AppContext.jsx";

const Login = () => {
    const {setAuthData} = useContext(AppContext);
    const navigate = useNavigate();
    const [loading, setLoading] = useState(false);
    const [data, setData] = useState({
        email: "",
        password: "",
    });

    const onChangeHandler = (e) => {
        const name = e.target.name;
        const value = e.target.value;
        setData((data) => ({...data, [name]: value}));
    }

    const onSubmitHandler = async (e) => {
        e.preventDefault();

        setLoading(true);
        try {
            const response = await login(data);
            if (response.status === 200) {
                toast.success("Login successfull");
                localStorage.setItem("token", response.data.token);
                localStorage.setItem("role", response.data.role);
                setAuthData(response.data.token, response.data.role);
                navigate("/dashboard");
            }
        } catch (error) {
            console.error(error);
            toast.error("Email/Password Invalid");
        } finally {
            setLoading(false);
        }
    }

    const isDemoMode = import.meta.env.VITE_DEMO_MODE === "true";

    const handleDemoLogin = async (email, password) => {
      setData({ email, password });
      setLoading(true);
      try {
        const response = await login({ email, password });
        if (response.status === 200) {
          toast.success("Login successfull");
          localStorage.setItem("token", response.data.token);
          localStorage.setItem("role", response.data.role);
          setAuthData(response.data.token, response.data.role);
          navigate("/dashboard");
        }
      } catch (error) {
        console.error(error);
        toast.error("Demo login failed");
      } finally {
        setLoading(false);
      }
    };

    return (
        <div className="bg-light d-flex align-items-center justify-content-center vh-100 login-background">
            <div className="card shadow-lg w-100" style={{maxWidth: '480px'}}>
                <div className="card-body">
                    <div className="text-center">
                        <h1 className="card-title">Sign in</h1>
                        <p className="card-text muted-tex">
                            Sign in below to access your account
                        </p>
                    </div>
                    <div className="mt-4">
                        <form onSubmit={onSubmitHandler}>
                            <div className="mb-4">
                                <label htmlFor="email" className="form-label text-muted">Email address</label>
                                <input type="text" name="email" id="email" placeholder="Enter email address" className="form-control" onChange={onChangeHandler} value={data.email} />
                            </div>
                            <div className="mb-4">
                                <div className="mb-4">
                                    <label htmlFor="password" className="form-label text-muted">Password</label>
                                    <input type="password" name="password" id="password" placeholder="*********" className="form-control" onChange={onChangeHandler} value={data.password} />
                                </div>
                                <div className="d-grid">
                                    <button type="submit" className="btn btn-dark btn-lg" disabled={loading}>{loading? "Loading..." : "Sign in"}</button>
                                </div>
                            </div>

                            {isDemoMode && (
                              <div className="mt-4 pt-3 border-top text-center">
                                <p className="text-muted small mb-2">Quick Demo Access</p>
                                <div className="d-flex justify-content-center gap-3">
                                  <button
                                    type="button"
                                    className="btn btn-link p-0 text-decoration-none"
                                    disabled={loading}
                                    onClick={() => handleDemoLogin("admin@example.com", "Admin123")}
                                  >
                                    Demo Admin Login
                                  </button>
                                  <span className="text-muted">|</span>
                                  <button
                                    type="button"
                                    className="btn btn-link p-0 text-decoration-none"
                                    disabled={loading}
                                    onClick={() => handleDemoLogin("user@example.com", "User123")}
                                  >
                                    Demo User Login
                                  </button>
                                </div>
                                <div className="text-muted mt-2" style={{ fontSize: "0.78rem" }}>
                                  Admin: <code>admin@example.com</code> / <code>Admin123</code> • User:{" "}
                                  <code>user@example.com</code> / <code>User123</code>
                                </div>
                              </div>
                            )}

                        </form>
                    </div>
                </div>
            </div>
        </div>
    )
}
export default Login;