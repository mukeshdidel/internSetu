"use client"
import Button from "@/components/ui/Button"
import Card from "@/components/ui/Card"
import Input from "@/components/ui/Input"
import {  updateBranch, updateCourse, updateGraduationYear, updatePrn, updateResumeLink } from "@/lib/features/profile/profileSlice"
import { useAppDispatch } from "@/lib/hooks"
import { Edit, FileText, Save, X } from "lucide-react"
import Link from "next/link"
import { useState } from "react"

const Identity = ({prn, branch, course, graduationYear, resumeLink}: {prn: string, branch: string | null, course: string | null, graduationYear: string | null, resumeLink?: string | null}) => {

    const dispatch = useAppDispatch();
    const [edit, setEdit ] = useState(false);

    const [isSaving, setIsSaving] = useState(false);

    const [error, setError] = useState<string | null>(null);


    const handleSave = async () => {
        if(!prn) {
            return;
        }


    }

  return (
    <Card className="flex flex-col  justify-between gap-4 p-4 md:p-8 border border-neutral-300 dark:border-neutral-600">
        <div className="flex justify-between items-center mb-4">
            <h3 className="text-xs font-extrabold uppercase md:mb-6 ">
                Identity
            </h3> 
            <Button variant="ghost" className="px-4" onClick={() => setEdit(!edit)}>
                {edit ? <X className="size-4" /> : <Edit className="size-4"/>}
            </Button>
        </div>


        <div className="space-y-5">
            <div className="flex items-center gap-4">
                {
                    edit ? <Input type="text" value={prn} label="PRN Number" onChange={(e)=> dispatch(updatePrn(e.target.value))} /> : <>
                        <p className="text-xs text-neutral-400">PRN Number</p>
                        <p className="text-sm font-semibold dark:text-white">
                        {prn}
                        </p>
                    </>
                    
                }
            </div>

            <div className="flex items-center gap-4">
                {
                    edit ? <div>
                        <Input type="text" value={branch || ""} label="Branch" onChange={(e)=> dispatch(updateBranch(e.target.value))} />
                        <Input type="text" value={course || ""} label="Course" onChange={(e)=> dispatch(updateCourse(e.target.value))} />
                        <Input type="text" value={graduationYear || ""} label="Graduation Year" onChange={(e)=> dispatch(updateGraduationYear(e.target.value))} />
                    </div> : <>
                        <p className="text-xs text-neutral-400">Department</p>
                        <p className="text-sm font-semibold dark:text-white">
                            {branch} - {course} - {graduationYear} 
                        </p>
                    </>
                }
            </div>

            {
                edit ? <Input type="text" value={resumeLink || ""} label="Resume Link" onChange={(e)=> dispatch(updateResumeLink(e.target.value))} /> 
                : resumeLink && (
                    
                <Link
                    href={resumeLink}
                    target="_blank"
                    className="flex items-center gap-4 text-sky-600 font-semibold hover:underline"
                >
                    <FileText className="w-5 h-5" />
                    Resume
                </Link>
            )}
        </div>
    </Card>
  )
}

export default Identity