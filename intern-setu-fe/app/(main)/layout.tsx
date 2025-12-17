import Topbar from "@/components/topbar/Topbar"
import { ReactNode } from "react"

const layout = ({children}: {children: ReactNode}) => {
  return (
    <div className="min-h-screen flex flex-col">
        <div className="z-50 sticky top-0">
            <Topbar />
        </div>
        <div className="flex-1 flex flex-col">
            {children}
        </div>
    </div>
  )
}

export default layout