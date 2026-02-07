"use client"

import Button from "@/components/ui/Button";
import { CalendarDays, Clock3, Banknote, User, FileText, CheckCircle, XCircle, Clock } from "lucide-react";
import { useEffect, useMemo, useState } from "react";
import { callBackend } from "@/actions/backend-proxy";
import Card from "@/components/ui/Card";
import Tag from "@/components/ui/Tag";
import { StudentProfile } from "@/lib/features/profile/types";
import { TpoInternshipsProps } from "../../tpo/internships/TpoInternships";

export interface TeacherInternshipApplicationProps {
        id: number | string;
        internship: TpoInternshipsProps;
        student: StudentProfile;
        appliedAt: string | null;
        status: string | null;
        coverLetter: string | null;
        appliedWithResumeUrl: string | null;
        questionResponses: Record<string, string>;
        isApproved: boolean;
        reviewNote: string | null;
        reviewedAt: string | null;
}

const TeacherInternshipApplication = () => {

    const [statusFilter, setStatusFilter] = useState("ALL");
    const [applications, setApplications] = useState<TeacherInternshipApplicationProps[]>([]);

    const filteredApplications = useMemo(
        () => {
            return applications.filter(app => {
                const statusMatch = statusFilter === "ALL" || app.status === statusFilter;
                return statusMatch;
            });
        }, [applications, statusFilter]
    )

    const fetchApplications = async () => {
        try {
            const res = await callBackend("/teacher/internship-applications");
            if(!res.success) throw new Error("Failed to fetch applications");
            setApplications(res.data);
        } catch (error) {
            console.log(error);
        }
    }

    useEffect(()=>{
        fetchApplications();
    }, [])

    const getStatusIcon = (status: string | null) => {
        switch(status) {
            case "ACCEPTED":
                return <CheckCircle className="w-4 h-4 text-green-500" />;
            case "REJECTED":
                return <XCircle className="w-4 h-4 text-red-500" />;
            case "PENDING":
                return <Clock className="w-4 h-4 text-yellow-500" />;
            default:
                return <Clock className="w-4 h-4 text-neutral-500" />;
        }
    }

    const getStatusColor = (status: string | null) => {
        switch(status) {
            case "ACCEPTED":
                return "bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-100";
            case "REJECTED":
                return "bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-100";
            case "PENDING":
                return "bg-yellow-100 text-yellow-800 dark:bg-yellow-900 dark:text-yellow-100";
            default:
                return "bg-neutral-100 text-neutral-800 dark:bg-neutral-800 dark:text-neutral-100";
        }
    }

    
    return (
            <div>

                <div className="flex flex-col md:flex-row md:items-center justify-between mb-6 gap-4">
                    <h1 className="text-xl font-bold">Student Applications</h1>
                </div>

                <div className="flex flex-col gap-4 mb-8">
                    <div className="flex gap-2 items-center flex-wrap">
                        <span className="text-sm font-medium text-neutral-600 dark:text-neutral-400">Status:</span>
                        <div className="flex gap-2 overflow-x-auto no-scrollbar">
                            {["ALL", "PENDING", "ACCEPTED", "REJECTED"].map((f) => (
                                <button
                                    key={f}
                                    onClick={() => setStatusFilter(f)}
                                    className={`px-3 py-1.5 rounded-lg text-sm font-medium transition-all whitespace-nowrap ${
                                        statusFilter === f 
                                        ? "bg-black text-white dark:bg-white dark:text-black" 
                                        : "bg-neutral-100 dark:bg-neutral-800 hover:bg-neutral-200 dark:hover:bg-neutral-700"
                                    }`}
                                >
                                    {f}
                                </button>
                            ))}
                        </div>
                    </div>

                    <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
                        {filteredApplications.map((application) => (
                            <Card key={application.id} className="flex flex-col group h-full border border-neutral-200 dark:border-neutral-800 hover:border-neutral-400 transition-all">
                                <div className="p-5 flex flex-col h-full">
                                    <div className="flex justify-between items-start mb-4">
                                        <div className="space-y-2">
                                            <div className="flex items-center gap-2 flex-wrap">
                                                <h2 className="text-lg font-bold">{application.internship.title}</h2>
                                                <Tag size="sm">
                                                    {application.internship.location.replace("_", " ")}
                                                </Tag>
                                            </div>
                                            <p className="text-sm text-neutral-600 dark:text-neutral-400 flex items-center gap-2">                                                
                                              <User className="w-4 h-4" />
                                            </p>
                                        </div>
                                    
                                    </div>

                                    <div className="space-y-2 text-sm text-neutral-700 dark:text-neutral-300">
                                        <div className="flex items-center gap-2">
                                            <Banknote className="w-4 h-4 text-neutral-500" />
                                            <span className="font-medium">Salary:</span>
                                            <span className="text-neutral-600 dark:text-neutral-400">Rs. {typeof application.internship.salary === "number" ? application.internship.salary.toLocaleString() : application.internship.salary}</span>
                                        </div>
                                        <div className="flex items-center gap-2">
                                            <Clock3 className="w-4 h-4 text-neutral-500" />
                                            <span className="font-medium">Duration:</span>
                                            <span className="text-neutral-600 dark:text-neutral-400">{application.internship.duration}</span>
                                        </div>
                                        <div className="flex items-center gap-2">
                                            {getStatusIcon(application.status)}
                                            <span className="font-medium">Status:</span>
                                            <span className={`px-2 py-0.5 rounded text-xs ${getStatusColor(application.status)}`}>
                                                {application.status || "PENDING"}
                                            </span>
                                        </div>
                                    </div>

                                    <div className=" pt-2 mt-2 border-t border-neutral-100 dark:border-neutral-900 flex flex-wrap gap-3 text-xs text-neutral-600 dark:text-neutral-400">
                                        <span className="flex items-center gap-1">
                                            <CalendarDays className="w-4 h-4" />
                                            Applied: {application.appliedAt ? new Date(application.appliedAt).toLocaleDateString() : "N/A"}
                                        </span>
                                        {application.appliedWithResumeUrl && (
                                            <a 
                                                href={application.appliedWithResumeUrl} 
                                                target="_blank" 
                                                rel="noopener noreferrer"
                                                className="flex items-center gap-1 text-blue-600 dark:text-blue-400 hover:underline"
                                            >
                                                <FileText className="w-4 h-4" />
                                                Resume
                                            </a>
                                        )}
                                    </div>

                                    {application.coverLetter && (
                                        <div className="mt-3 pt-3 border-t border-neutral-100 dark:border-neutral-900">
                                            <p className="text-xs text-neutral-600 dark:text-neutral-400 line-clamp-3">
                                                {application.coverLetter}
                                            </p>
                                        </div>
                                    )}
                                </div>
                            </Card>
                        ))}
                    </div>

                    {filteredApplications.length === 0 && (
                        <div className="text-center py-12 text-neutral-500 dark:text-neutral-400">
                            No applications found
                        </div>
                    )}
                </div>
        </div>
    )
}

export default TeacherInternshipApplication