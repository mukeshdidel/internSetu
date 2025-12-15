"use client"
import { useState } from "react";
import Input from "./ui/Input"
import Button from "./ui/Button";
import axiosApi from "@/config/axiosConfig";
import { jwtDecode } from "jwt-decode";
import { useRouter } from "next/navigation";

type FormState = {
    email: string;
    password: string;
};


const LoginForm = () => {


    const [loading, setLoading] = useState(false);
    const [errorMessage, setErrorMessage] = useState("");
    
    const router = useRouter();

    const [form, setForm] = useState<FormState>({
        email: "",
        password: "",
    });


    const handleSubmit = async () => {
        if(loading) return; 

        setLoading(true);
        setErrorMessage("");

        if(!form.email) {
            setErrorMessage("*Email is required");
            setLoading(false);
            return;
        }
        if(!form.password) {
            setErrorMessage("*Password is required");
            setLoading(false);
            return;
        }

        try {
            const res = await axiosApi.post("/auth/login", {
                email: form.email,
                password: form.password,

            });

            const token = res.data.token;
            localStorage.setItem("token", token);

            const decodedToken: {
                exp: number;
                iat: number;
                sub: string;
                role: "STUDENT" | "TEACHER" | "TPO" | "SUPER_ADMIN" | "COLLEGE_ADMIN" | "HR" | "RECRUITER";
                userId: number | string;
            } = jwtDecode(token);
            
            router.push(`/${decodedToken.role.toLowerCase()}/dashboard`);
            
        } catch (error: any) {
            setErrorMessage(error.response?.data?.message)
        }
        finally {
            setLoading(false);
        }
    }

    return (
        <div className="w-80 lg:w-96 flex flex-col pt-10 gap-3">
            <Input
                value={form.email}
                onChange={(e) => {
                    setForm({...form, email: e.target.value})
                }} 
                label="Email" 
                type="text" 
                placeholder="Email" 
                className="bg-neutral-300 dark:bg-neutral-700"
            />
            <Input
                value={form.password}
                onChange={(e) => {
                    setForm({...form, password: e.target.value})
                }}
                label="Password" 
                type="password" 
                placeholder="Password" 
                className="bg-neutral-300 dark:bg-neutral-700"
            />
            {errorMessage && <p className="text-red-500 px-2">{errorMessage}</p>}
            <Button
                variant="primary"
                size="md" 
                onClick={handleSubmit}
                className="mt-4"
            >
                Login
            </Button>
        </div>
    )
}

export default LoginForm