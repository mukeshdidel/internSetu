"use client";

import { CalendarDays, Clock3, Copy, ExternalLink, Link2, Briefcase } from "lucide-react";
import Button from "@/components/ui/Button";
import Modal from "@/components/ui/Modal";
import Tag from "@/components/ui/Tag";
import { StudentInterviewResponse } from "./types";

interface InterviewDetailsModalProps {
    interview: StudentInterviewResponse | null;
    onClose: () => void;
}

const typeLabels: Record<string, string> = {
    TECHNICAL: "Technical",
    HR: "HR",
    MANAGERIAL: "Managerial",
    PRE_PLACEMENT: "Pre Placement",
    ONLINE_TEST: "Online Test",
};

const formatDateTime = (value: string) => {
    const date = new Date(value);
    if (Number.isNaN(date.getTime())) {
        return value;
    }

    return new Intl.DateTimeFormat("en-IN", {
        dateStyle: "medium",
        timeStyle: "short",
    }).format(date);
};

const InterviewDetailsModal = ({ interview, onClose }: InterviewDetailsModalProps) => {
    if (!interview) {
        return null;
    }

    const internshipTitle =
        interview.application.internshipTitle || interview.application.internship?.title || "Internship";

    const handleCopyLink = async () => {
        if (!interview.meetingLink) {
            return;
        }

        try {
            await navigator.clipboard.writeText(interview.meetingLink);
        } catch {
            window.open(interview.meetingLink, "_blank", "noopener,noreferrer");
        }
    };

    return (
        <Modal isOpen={true} onClose={onClose} title="Interview Details" className="max-w-3xl">
            <div className="space-y-6">
                <div className="flex flex-col gap-4 md:flex-row md:items-start md:justify-between">
                    <div className="space-y-2">
                        <h3 className="text-2xl font-bold">{interview.title}</h3>
                        <p className="text-sm text-neutral-600 dark:text-neutral-400 flex items-center gap-2">
                            <Briefcase className="w-4 h-4" />
                            {internshipTitle}
                        </p>
                    </div>
                    <div className="flex gap-2 flex-wrap">
                        <Tag>{typeLabels[interview.interviewType] ?? interview.interviewType}</Tag>
                        <Tag>{interview.scheduleStatus}</Tag>
                    </div>
                </div>

                <div className="grid grid-cols-1 sm:grid-cols-2 gap-4 text-sm">
                    <div className="rounded-xl border border-neutral-200 dark:border-neutral-800 p-4 space-y-1">
                        <p className="text-neutral-500 dark:text-neutral-400">Start Time</p>
                        <p className="font-medium flex items-center gap-2">
                            <CalendarDays className="w-4 h-4" />
                            {formatDateTime(interview.startTime)}
                        </p>
                    </div>
                    <div className="rounded-xl border border-neutral-200 dark:border-neutral-800 p-4 space-y-1">
                        <p className="text-neutral-500 dark:text-neutral-400">End Time</p>
                        <p className="font-medium flex items-center gap-2">
                            <Clock3 className="w-4 h-4" />
                            {formatDateTime(interview.endTime)}
                        </p>
                    </div>
                    <div className="rounded-xl border border-neutral-200 dark:border-neutral-800 p-4 space-y-1">
                        <p className="text-neutral-500 dark:text-neutral-400">Application ID</p>
                        <p className="font-medium">{interview.application.id ?? "N/A"}</p>
                    </div>
                    <div className="rounded-xl border border-neutral-200 dark:border-neutral-800 p-4 space-y-1">
                        <p className="text-neutral-500 dark:text-neutral-400">Created At</p>
                        <p className="font-medium">{formatDateTime(interview.createdAt)}</p>
                    </div>
                </div>

                {interview.meetingNotes && (
                    <div className="rounded-xl border border-neutral-200 dark:border-neutral-800 p-4">
                        <p className="text-sm font-medium mb-2">Meeting Notes</p>
                        <p className="text-sm text-neutral-700 dark:text-neutral-300 whitespace-pre-wrap">
                            {interview.meetingNotes}
                        </p>
                    </div>
                )}

                <div className="rounded-xl border border-neutral-200 dark:border-neutral-800 p-4">
                    <p className="text-sm font-medium mb-2">Meeting Link</p>
                    <p className="text-sm text-neutral-600 dark:text-neutral-400 break-all flex items-center gap-2">
                        <Link2 className="w-4 h-4 shrink-0" />
                        {interview.meetingLink || "No meeting link available"}
                    </p>
                    {interview.meetingLink && (
                        <div className="mt-4 flex flex-wrap gap-2">
                            <Button onClick={handleCopyLink} variant="secondary" size="md" className="flex items-center gap-2">
                                <Copy className="w-4 h-4" />
                                Copy Link
                            </Button>
                            <Button onClick={() => window.open(interview.meetingLink, "_blank", "noopener,noreferrer")} size="md" className="flex items-center gap-2">
                                <ExternalLink className="w-4 h-4" />
                                Open Link
                            </Button>
                        </div>
                    )}
                </div>
            </div>
        </Modal>
    );
};

export default InterviewDetailsModal;