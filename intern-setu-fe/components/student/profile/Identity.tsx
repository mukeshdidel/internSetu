"use client"
import { callBackend } from "@/actions/backend-proxy"
import Button from "@/components/ui/Button"
import Card from "@/components/ui/Card"
import Input from "@/components/ui/Input"
import {  updateAbout, updateBranch, updateCourse, updateDateOfBirth, updateGender, updateGraduationYear, updatePanel, updatePhoneNumber, updatePrn, updateResumeLink } from "@/lib/features/profile/profileSlice"
import { useAppDispatch } from "@/lib/hooks"
import { Edit, FileText, Save, X } from "lucide-react"
import Link from "next/link"
import { useState } from "react"

const Identity = ({prn, branch, course, panel, gender, phoneNumber, dateOfBirth,  graduationYear, resumeLink}: {prn: string, branch: string | null, gender: string | null, phoneNumber: string | null, dateOfBirth: string | null, course: string | null, panel: string | null, graduationYear: string | null, resumeLink?: string | null}) => {

    const dispatch = useAppDispatch();
    const [edit, setEdit ] = useState(false);

    const [isLoading, setIsLoading] = useState(false);
    const [error, setError] = useState<string | null>(null);

    const [form, setForm] = useState({
        prn: prn || "",
        branch: branch || "",
        course: course || "",
        graduationYear: graduationYear || "",
        resumeLink: resumeLink || "",
        panel: panel || "",
        gender: gender || "",
        phoneNumber: phoneNumber || "",
        dateOfBirth: dateOfBirth || ""
    })

    const handleSave = async () => {
        
        if(isLoading) return;
        setIsLoading(true);
        setError(null);

        try {

            if(!prn) {
                return;
            }
            
            const res = await callBackend("student/profile/identity", "PUT", {
                prn: form.prn,
                branch: form.branch,
                course: form.course,
                graduationYear: form.graduationYear,
                resumeLink: form.resumeLink,
                panel: form.panel,
                gender: form.gender,
                phoneNumber: form.phoneNumber,
                dateOfBirth: form.dateOfBirth
            });

            if(!res.success) {
                throw new Error("Failed to save identity");
            }
            
            dispatch(updatePrn(form.prn));
            dispatch(updateResumeLink(form.resumeLink));
            dispatch(updateDateOfBirth(form.dateOfBirth));
            dispatch(updatePhoneNumber(form.phoneNumber));
            dispatch(updateBranch(form.branch));
            dispatch(updateCourse(form.course));
            dispatch(updatePanel(form.panel));
            dispatch(updateGender(form.gender));
            dispatch(updateGraduationYear(form.graduationYear));

        }
        catch (error) {
            setError("Failed to save changes. Please try again.");
            console.error("Error saving identity:", error);
        }
        finally {
            setIsLoading(false);
            setEdit(false);
        }
    }

    const handleCancel = () => {
        setForm({
            prn: prn || "",
            branch: branch || "",
            course: course || "",
            graduationYear: graduationYear || "",
            resumeLink: resumeLink || "",
            panel: panel || "",
            gender: gender || "",
            phoneNumber: phoneNumber || "",
            dateOfBirth: dateOfBirth || ""
        });
        setEdit(false);
        setError(null);
    }

  return (
    <Card className="flex flex-col  justify-between gap-4 p-4 md:p-8 border border-neutral-300 dark:border-neutral-600">
        <div className="flex justify-between items-center mb-4">
            <h3 className="text-xs font-extrabold uppercase md:mb-6 ml-2">
                Identity
            </h3> 
            <Button variant="ghost" className="px-4" onClick={() => {
                if(edit) {
                    handleCancel();
                } else {
                    setEdit(true);
                }
            }}>
                {edit ? <X className="size-4" /> : <Edit className="size-4"/>}
            </Button>
        </div>


        <div className="space-y-5">
            <div className="flex flex-col gap-4 w-full">
                {
                    edit ? <Input size="sm" type="text" value={form.prn} label="PRN Number" onChange={(e)=> setForm({...form, prn: e.target.value})} /> : <>
                        <p className="text-xs text-neutral-400">PRN Number</p>
                        <p className="text-sm font-semibold dark:text-white">
                        {prn}
                        </p>
                    </>
                    
                }
            </div>

            <div className=" w-full">
                {
                    edit ? <div className="flex flex-col gap-4">
                        <Input size="sm" type="text" value={form.gender} label="Gender" onChange={(e)=> setForm({...form, gender: e.target.value})} />
                        <Input size="sm" type="text" value={form.phoneNumber} label="Phone Number" onChange={(e)=> setForm({...form, phoneNumber: e.target.value})} />
                        <Input size="sm" type="date" value={form.dateOfBirth} label="Date of Birth" onChange={(e)=> setForm({...form, dateOfBirth: e.target.value})} />
                    </div> : <>
                        <p className="text-xs text-neutral-400">Additional Info</p>

                        <div className="flex flex-col mt-4">
                            <p className="text-sm">gender: {gender}</p>
                            <p className="text-sm">phone number: {phoneNumber}</p>
                            <p className="text-sm">date of birth: {dateOfBirth}</p>
                        </div>
                    </>
                }
            </div>

            <div className="flex flex-col gap-4 w-full">
                {
                    edit ? <div className="flex flex-col gap-4">
                        <Input size="sm" type="text" value={form.branch} label="Branch" onChange={(e)=> setForm({...form, branch: e.target.value})} />
                        <Input size="sm" type="text" value={form.course} label="Course" onChange={(e)=> setForm({...form, course: e.target.value})} />
                        <Input size="sm" type="text" value={form.graduationYear} label="Graduation Year" onChange={(e)=> setForm({...form, graduationYear: e.target.value})} />
                        <Input size="sm" type="text" value={form.panel} label="Panel" onChange={(e)=> setForm({...form, panel: e.target.value})} />
                    </div> : <>
                        <p className="text-xs text-neutral-400">Department</p>
                        <p className="text-sm font-semibold dark:text-white">
                            {branch} - {course} - {graduationYear} {panel ? `| Panel: ${panel}` : ""}
                        </p>
                    </>
                }
            </div>

            <div className="flex flex-col gap-4 w-full">
                {
                    edit ? <Input size="sm" type="text" value={form.resumeLink} label="Resume Link" onChange={(e)=> setForm({...form, resumeLink: e.target.value})} /> 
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
            { edit && 
                <Button onClick={handleSave} className="px-4 w-full">
                    {isLoading ? "Saving..." : (
                        <>
                            Save
                        </>
                    )}
                </Button>
            }
            {error && <p className="text-red-500 text-sm">{error}</p>}
            
        </div>
    </Card>
  )
}

export default Identity