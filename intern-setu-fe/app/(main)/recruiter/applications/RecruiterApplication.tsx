"use client"

import { FileText, Mail, CalendarDays, User, Download } from "lucide-react";
import { useEffect, useMemo, useState } from "react";
import { callBackend } from "@/actions/backend-proxy";
import Card from "@/components/ui/Card";
import Tag from "@/components/ui/Tag";
import Modal from "@/components/ui/Modal";
import { EmployerInternshipsProps } from "@/lib/features/employer/employerSlice"
import { StudentProfile } from "@/lib/features/profile/types"
import Button from "@/components/ui/Button";

export interface RecruiterInternshipApplication {
    id: number,
    internship: EmployerInternshipsProps,
    student: StudentProfile,
    studentEmail: string,
    appliedAt: string,
    status: "APPLIED" | "SHORTLISTED" | "INTERVIEWING" | "SELECTED" | "REJECTED", 
    coverLetter: string,
    appliedWithResumeUrl: string,
    questionResponses: Record<string, string>,
    reviewNote: string,
    reviewedAt: string
}

const RecruiterApplications = () => {
    const [applications, setApplications] = useState<RecruiterInternshipApplication[]>([]);
    const [statusFilter, setStatusFilter] = useState("ALL");
    const [loading, setLoading] = useState(false);
    const [selectedApplication, setSelectedApplication] = useState<RecruiterInternshipApplication | null>(null);
    const [isModalOpen, setIsModalOpen] = useState(false);

    const filteredApplications = useMemo(
        () => {
            return applications.filter(app => {
                const statusMatch = statusFilter === "ALL" || app.status === statusFilter;
                return statusMatch;
            });
        }, [applications, statusFilter]
    )

    const handleViewDetails = (application: RecruiterInternshipApplication) => {
        setSelectedApplication(application);
        setIsModalOpen(true);
    }

    const handleCloseModal = () => {
        setIsModalOpen(false);
        setSelectedApplication(null);
    }

    const fetchApplications = async () => {
        try {
            setLoading(true);
            const res = await callBackend("/employer/application");
            if (!res.success) throw new Error("Failed to fetch applications");           
            setApplications(res.data || []);
        } catch (error) {
            console.log(error);
        } finally {
            setLoading(false);
        }
    }

    useEffect(() => {
        fetchApplications();
    }, [])

    return (
        <div>
            <div className="flex flex-col md:flex-row md:items-center justify-between mb-6 gap-4">
                <h1 className="text-xl font-bold">Applications</h1>
            </div>

            <div className="flex flex-col gap-4 mb-8">
                <div className="flex gap-2 items-center flex-wrap">
                    <span className="text-sm font-medium text-neutral-600 dark:text-neutral-400">Status:</span>
                    <div className="flex gap-2 overflow-x-auto no-scrollbar">
                        {["ALL", "APPLIED", "SHORTLISTED", "INTERVIEWING", "SELECTED", "REJECTED"].map((f) => (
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
            </div>

            {loading ? (
                <div className="flex items-center justify-center py-12">
                    <p className="text-neutral-500">Loading applications...</p>
                </div>
            ) : filteredApplications.length === 0 ? (
                <div className="flex items-center justify-center py-12">
                    <p className="text-neutral-500">No applications found</p>
                </div>
            ) : (
                <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
                    {filteredApplications.map((application) => (
                        <Card key={application.id} className="flex flex-col group h-full border border-neutral-200 dark:border-neutral-800 hover:border-neutral-400 transition-all">
                            <div className="p-5 flex flex-col h-full">
                                <div className="flex justify-between items-start mb-4">
                                    <div className="space-y-2 flex-1">
                                        <div className="flex items-center gap-2 flex-wrap">
                                            <h2 className="text-lg font-bold flex items-center gap-2">
                                                <User className="w-4 h-4" />
                                                {application.studentEmail}
                                            </h2>
                                        </div>
                                        <p className="text-sm text-neutral-600 dark:text-neutral-400">
                                            {application.internship.title}
                                        </p>
                                    </div>
                                    <Tag>
                                        {application.status}
                                    </Tag>
                                </div>

                                <div className="space-y-2 text-sm text-neutral-700 dark:text-neutral-300">
                                    <div className="flex items-center gap-2">
                                        <Mail className="w-4 h-4 text-neutral-500" />
                                        <span className="text-neutral-600 dark:text-neutral-400 truncate">{application.studentEmail}</span>
                                    </div>
                                    <div className="flex items-center gap-2">
                                        <CalendarDays className="w-4 h-4 text-neutral-500" />
                                        <span className="text-neutral-600 dark:text-neutral-400">Applied: {application.appliedAt}</span>
                                    </div>
                                </div>

                                <div className="pt-3 mt-3 border-t border-neutral-100 dark:border-neutral-900">
                                    {application.coverLetter && (
                                        <p className="text-xs text-neutral-600 dark:text-neutral-400 line-clamp-2 mb-3">
                                            <span className="font-medium">Cover Letter:</span> {application.coverLetter}
                                        </p>
                                    )}
                                    <Button variant="secondary" size="md" onClick={() => handleViewDetails(application)} className="flex items-center gap-2">
                                        <FileText className="w-4 h-4" />
                                        View Details
                                    </Button>
                                </div>
                            </div>
                        </Card>
                    ))}
                </div>
            )}

            {selectedApplication && (
                <Modal isOpen={isModalOpen} onClose={handleCloseModal} title="Application Details">
                    <div className="space-y-6">
                        <div className="space-y-3">
                            <h3 className="text-lg font-semibold">Applicant Information</h3>
                            <div className="grid grid-cols-2 gap-4">
                                <div>
                                    <p className="text-sm text-neutral-600 dark:text-neutral-400">Email</p>
                                    <p className="font-medium">{selectedApplication.studentEmail}</p>
                                </div>
                                <div>
                                    <p className="text-sm text-neutral-600 dark:text-neutral-400">Applied Date</p>
                                    <p className="font-medium">{selectedApplication.appliedAt}</p>
                                </div>
                                <div>
                                    <p className="text-sm text-neutral-600 dark:text-neutral-400">Status</p>
                                    <Tag>{selectedApplication.status}</Tag>
                                </div>
                            </div>
                        </div>

                        <div className="space-y-3 border-t border-neutral-200 dark:border-neutral-800 pt-4">
                            <h3 className="text-lg font-semibold">Internship</h3>
                            <div className="grid grid-cols-2 gap-4">
                                <div>
                                    <p className="text-sm text-neutral-600 dark:text-neutral-400">Title</p>
                                    <p className="font-medium">{selectedApplication.internship.title}</p>
                                </div>
                                <div>
                                    <p className="text-sm text-neutral-600 dark:text-neutral-400">Duration</p>
                                    <p className="font-medium">{selectedApplication.internship.duration || 'N/A'}</p>
                                </div>
                            </div>
                            {selectedApplication.internship.description && (
                                <div>
                                    <p className="text-sm text-neutral-600 dark:text-neutral-400 mb-2">Description</p>
                                    <p className="text-sm font-medium">{selectedApplication.internship.description}</p>
                                </div>
                            )}
                        </div>

                        {selectedApplication.coverLetter && (
                            <div className="space-y-3 border-t border-neutral-200 dark:border-neutral-800 pt-4">
                                <h3 className="text-lg font-semibold">Cover Letter</h3>
                                <p className="text-sm text-neutral-700 dark:text-neutral-300 whitespace-pre-wrap">{selectedApplication.coverLetter}</p>
                            </div>
                        )}

                        {Object.keys(selectedApplication.questionResponses).length > 0 && (
                            <div className="space-y-3 border-t border-neutral-200 dark:border-neutral-800 pt-4">
                                <h3 className="text-lg font-semibold">Question Responses</h3>
                                <div className="space-y-4">
                                    {Object.entries(selectedApplication.questionResponses).map(([question, response], idx) => (
                                        <div key={idx} className="bg-neutral-50 dark:bg-neutral-800 p-3 rounded-lg">
                                            <p className="text-sm font-semibold text-neutral-700 dark:text-neutral-300 mb-2">{question}</p>
                                            <p className="text-sm text-neutral-600 dark:text-neutral-400">{response}</p>
                                        </div>
                                    ))}
                                </div>
                            </div>
                        )}

                        {selectedApplication.appliedWithResumeUrl && (
                            <div className="space-y-3 border-t border-neutral-200 dark:border-neutral-800 pt-4">
                                <h3 className="text-lg font-semibold">Resume</h3>
                                <a
                                    href={selectedApplication.appliedWithResumeUrl}
                                    target="_blank"
                                    rel="noopener noreferrer"
                                    className="inline-flex items-center gap-2 px-4 py-2 bg-blue-600 hover:bg-blue-700 text-white rounded-lg transition-all"
                                >
                                    <Download className="w-4 h-4" />
                                    Download Resume
                                </a>
                            </div>
                        )}

                        {selectedApplication.reviewNote && (
                            <div className="space-y-3 border-t border-neutral-200 dark:border-neutral-800 pt-4">
                                <h3 className="text-lg font-semibold">Review Note</h3>
                                <p className="text-sm text-neutral-700 dark:text-neutral-300 bg-yellow-50 dark:bg-yellow-900/20 p-3 rounded-lg">{selectedApplication.reviewNote}</p>
                                <p className="text-xs text-neutral-500">Reviewed at: {selectedApplication.reviewedAt}</p>
                            </div>
                        )}
                    </div>
                </Modal>
            )}
        </div>
    )
}

export default RecruiterApplications