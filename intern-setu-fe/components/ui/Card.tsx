import { ReactNode } from "react"

const Card = ({children, className, ref}: {children?: ReactNode, className?: string, ref?: React.Ref<HTMLDivElement | null> }) => {
  return (
    <div 
      ref={ref}
      className={`text-gray-900 dark:text-gray-100 border border-neutral-300 dark:border-neutral-700 bg-neutral-200 dark:bg-neutral-800 overflow-hidden rounded-lg lg:rounded-xl ${className}`}
    >
      {children}
    </div>
  )
}

export default Card