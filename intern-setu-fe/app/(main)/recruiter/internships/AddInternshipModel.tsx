"use client"

import { callBackend } from "@/actions/backend-proxy"
import Button from "@/components/ui/Button"
import Card from "@/components/ui/Card"
import Input from "@/components/ui/Input"
import DropDownmenu from "@/components/ui/DropDownmenu"
import { X } from "lucide-react"
import { useEffect, useState } from "react"

const AddInternshipModal = ({ onClose }: { onClose: () => void }) => {
    const [collegeId, setCollegeId] = useState("")
    const [title, setTitle] = useState("")
    const [description, setDescription] = useState("")
    const [salary, setSalary] = useState("")
    const [location, setLocation] = useState<"REMOTE" | "ON_SITE" | "HYBRID">("REMOTE")
    const [duration, setDuration] = useState("")
    const [startDate, setStartDate] = useState("")
    const [deadline, setDeadline] = useState("")

    const [isLoading, setIsLoading] = useState(false)
    const [error, setError] = useState<string | null>(null)

    const [colleges, setColleges] = useState([])


    const fetchColleges = async () => {
        try {
            const res = await callBackend("/employer/college");

            if(!res.success) {
                throw new Error("Failed to fetch colleges");
            }
            console.log(res.data);
            
            setColleges(res.data);
        }
        catch (error) {
            return <div className="flex-1 flex justify-center items-center ">
                        Error fetching data
                </div>
        }
    }

    useEffect(()=> {
        fetchColleges()
    }, [])
    

    const handleSubmit = async () => {
        try {
            if (isLoading) return
            setIsLoading(true)
            setError(null)
            
            if (!collegeId) {
                setError("Please select a college")
                return
            }
            if (!title) {
                setError("Please enter title")
                return
            }

            const res = await callBackend("/employer/internship", "POST", {
                collegeId,
                title,
                description,
                salary,
                location,
                duration,
                startDate,
                deadline
            })

            if (!res.success) {
                throw new Error(res.data || "Failed to submit internship")
            }

            
            onClose()

        } catch (error) {
            setError("Failed to add internship. Please try again.")
            console.error("Error adding internship:", error)
        } finally {
            setIsLoading(false)
        }
    }

    return (
        <div className="fixed inset-0 z-40 flex items-center justify-center bg-black/70">
            <div className="absolute inset-0" onClick={onClose}></div>

            <Card className="relative z-50 max-h-[80vh] overflow-y-auto min-w-80 p-4" onClick={(e) => e.stopPropagation()}>
                <div className="flex items-center justify-between mb-4">
                    <h2 className="text-lg font-medium pl-2">Post Internship</h2>
                    <Button variant="ghost" size="sm" onClick={onClose}>
                        <X />
                    </Button>
                </div>
                <div className="grid md:grid-cols-2 justify-center mt-4 gap-4">
                    <DropDownmenu
                        label="Select College"
                        placeholder="Select college"
                        optoins={colleges.map((college: any) => ({ 
                            label: college.college.name, 
                            value: college.college.id 
                        }))}
                        selectedValue={collegeId}
                        onSelect={(value) => setCollegeId(value ? value.toString() : "")}
                        className="bg-neutral-200 dark:bg-neutral-700"
                        listClassName="bg-neutral-200 dark:bg-neutral-700"
                    />
                    <Input 
                        type="text" 
                        onChange={(e) => setTitle(e.target.value)} 
                        value={title} 
                        label="Title" 
                        placeholder="Title"
                        className="bg-neutral-200 dark:bg-neutral-700"
                    />
                    <Input 
                        type="text" 
                        onChange={(e) => setDescription(e.target.value)} 
                        value={description} 
                        label="Description" 
                        placeholder="Description"
                        className="bg-neutral-200 dark:bg-neutral-700"
                    />
                    <Input 
                        type="number" 
                        onChange={(e) => setSalary(e.target.value)} 
                        value={salary} 
                        label="Salary" 
                        placeholder="Salary"
                        className="bg-neutral-200 dark:bg-neutral-700"
                    />
                    <DropDownmenu
                        label="Location"
                        placeholder="Select location"
                        optoins={[
                            { label: "Remote", value: "REMOTE" },
                            { label: "On Site", value: "ON_SITE" },
                            { label: "Hybrid", value: "HYBRID" },
                        ]}
                        selectedValue={location}
                        onSelect={(value) => setLocation(value as "REMOTE" | "ON_SITE" | "HYBRID")}
                        className="bg-neutral-200 dark:bg-neutral-700"
                        listClassName="bg-neutral-200 dark:bg-neutral-700"
                    />
                    <Input 
                        type="text" 
                        onChange={(e) => setDuration(e.target.value)} 
                        value={duration} 
                        label="Duration" 
                        placeholder="Duration"
                        className="bg-neutral-200 dark:bg-neutral-700"
                    />
                    <Input 
                        type="date" 
                        onChange={(e) => setStartDate(e.target.value)} 
                        value={startDate} 
                        label="Start Date" 
                        placeholder="Start Date"
                        className="bg-neutral-200 dark:bg-neutral-700"
                    />
                    <Input 
                        type="datetime-local" 
                        onChange={(e) => setDeadline(e.target.value)} 
                        value={deadline} 
                        label="Application Deadline" 
                        placeholder="Application Deadline"
                        className="bg-neutral-200 dark:bg-neutral-700"
                    />
                    {error && (
                        <p className="text-sm text-red-600 dark:text-red-400">{error}</p>
                    )}
                    <Button 
                        className="mt-2" 
                        onClick={handleSubmit}
                        disabled={isLoading}
                    >
                        {isLoading ? "Submitting..." : "Submit Request"}
                    </Button>
                </div>
            </Card>
        </div>
    )
}

export default AddInternshipModal
