import { ReactNode } from "react"

interface TagProps {
    children: ReactNode;
    className?: string;
    onClick?: () => void;
}

const Tag = ({children, className, onClick}: TagProps) => {



  return (
    <div onClick={onClick} className={`px-4 py-2 rounded-full text-xs bg-neutral-300 dark:bg-neutral-700 hover:scale-105 transition ${className}`}>
      {children}
    </div>
  )
}

export default Tag