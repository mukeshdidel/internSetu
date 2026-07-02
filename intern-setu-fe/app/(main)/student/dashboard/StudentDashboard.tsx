"use client";

import { callBackend } from "@/actions/backend-proxy";
import Card from "@/components/ui/Card";
import Tag from "@/components/ui/Tag";
import { Briefcase, Loader2, UserCheck } from "lucide-react";
import { useEffect, useState } from "react";

type StudentDashboardResponse = {
    availableInternships: number;
    appliedInternships: number;
    shortlistedApplications: number;
    interviewingApplications: number;
    selectedApplications: number;
    rejectedApplications: number;
    upcomingInterviews: number;
};

type StudentApplicationPreview = {
    id: number | string;
    status: string;
    appliedAt: string;
    internship: {
        title: string;
    };
};

const StudentDashboard = () => {
    const [loading, setLoading] = useState(true);
    const [summary, setSummary] = useState<StudentDashboardResponse | null>(null);
    const [recentApplications, setRecentApplications] = useState<StudentApplicationPreview[]>([]);

    useEffect(() => {
        const load = async () => {
            try {
                setLoading(true);
                const [summaryRes, applicationsRes] = await Promise.all([
                    callBackend("/student/dashboard"),
                    callBackend("/student/applications"),
                ]);

                if (summaryRes.success) {
                    setSummary(summaryRes.data);
                }

                if (applicationsRes.success && Array.isArray(applicationsRes.data)) {
                    const sorted = [...applicationsRes.data].sort(
                        (a, b) => new Date(b.appliedAt).getTime() - new Date(a.appliedAt).getTime()
                    );
                    setRecentApplications(sorted.slice(0, 6));
                }
            } finally {
                setLoading(false);
            }
        };

        load();
    }, []);

    if (loading) {
        return (
            <div className="flex items-center gap-2 text-neutral-500">
                <Loader2 className="w-4 h-4 animate-spin" />
                <span>Loading dashboard...</span>
            </div>
        );
    }

    return (
        <div className="space-y-6">
            <h1 className="text-xl font-bold">Student Dashboard</h1>

            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Live Internships</p>
                    <p className="text-2xl font-bold">{summary?.availableInternships ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">My Applications</p>
                    <p className="text-2xl font-bold">{summary?.appliedInternships ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Upcoming Interviews</p>
                    <p className="text-2xl font-bold">{summary?.upcomingInterviews ?? 0}</p>
                </Card>
                <Card className="p-4">
                    <p className="text-sm text-neutral-500">Selected</p>
                    <p className="text-2xl font-bold">{summary?.selectedApplications ?? 0}</p>
                </Card>
            </div>

            <Card className="p-4">
                <div className="flex items-center gap-2 mb-3">
                    <Briefcase className="w-4 h-4" />
                    <h2 className="font-semibold">Application Status</h2>
                </div>
                <div className="flex flex-wrap gap-2 text-sm">
                    <Tag size="sm">Shortlisted: {summary?.shortlistedApplications ?? 0}</Tag>
                    <Tag size="sm">Interviewing: {summary?.interviewingApplications ?? 0}</Tag>
                    <Tag size="sm">Rejected: {summary?.rejectedApplications ?? 0}</Tag>
                </div>
            </Card>

            <Card className="p-4">
                <div className="flex items-center gap-2 mb-3">
                    <UserCheck className="w-4 h-4" />
                    <h2 className="font-semibold">Recent Applications</h2>
                </div>
                <div className="space-y-2">
                    {recentApplications.length === 0 && <p className="text-sm text-neutral-500">No applications found.</p>}
                    {recentApplications.map((item) => (
                        <div key={item.id} className="flex items-center justify-between border-b border-neutral-300 dark:border-neutral-700 pb-2">
                            <div>
                                <p className="font-medium">{item.internship?.title ?? "Internship"}</p>
                                <p className="text-xs text-neutral-500">Applied: {new Date(item.appliedAt).toLocaleDateString()}</p>
                            </div>
                            <Tag size="sm">{item.status}</Tag>
                        </div>
                    ))}
                </div>
            </Card>
        </div>
    );
};

export default StudentDashboard;
