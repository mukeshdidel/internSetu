"use client"
import { useState } from "react";
import Input from "@/components/ui/Input";
import Button from "@/components/ui/Button";
import { loginAction } from "@/actions/auth";

type FormState = {
    email: string;
    password: string;
};


const LoginForm = () => {


    const [loading, setLoading] = useState(false);
    const [errorMessage, setErrorMessage] = useState("");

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
            const res = await loginAction({email: form.email, password: form.password});

            if(res?.error) {
                setErrorMessage(res.error);
                setLoading(false);
                return;
            }

        } catch (error: any) {
            setErrorMessage(error.response?.data?.message)
        }
        finally {
            setLoading(false);
        }
    }

    return (
        <div className="flex flex-col pt-10 gap-3">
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
                {
                    loading ? "Logging in..." : "Login"
                }
            </Button>
        </div>
    )
}

export default LoginForm