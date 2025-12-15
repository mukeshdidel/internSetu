import { ChangeEvent, HTMLInputTypeAttribute } from "react";

interface InputProps {
    label?: string;
    value: string;
    onChange: (e: ChangeEvent<HTMLInputElement>) => void;
    type?: HTMLInputTypeAttribute
    placeholder?: string;
    className?: string;
    error?: string;
    isError?: boolean;
}


const Input = ({label, value, onChange, type = "text", placeholder, className, error, isError}: InputProps) => {
  return (
    <div className="">
        {label && <p className="text-lg font-semibold px-2">{label}</p>}
        <input 
            type={type} 
            className={`
              border border-gray-300 dark:border-gray-600 rounded-full
              p-2 w-full mt-1
              focus:outline-none focus:border-gray-400 dark:focus:border-gray-500 focus:ring-2 focus:ring-gray-200 dark:focus:ring-gray-700
              ${className}
              ${isError && "border-red-500 dark:border-red-500 placeholder-red-500"}
            `} 
            value={value}
            onChange={onChange}
            placeholder={isError ? error : placeholder}
        />
    </div>
  )
}

export default Input